package com.yyzx.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.StringUtils;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.yyzx.mapper.BeddetailsMapper;
import com.yyzx.mapper.CustomerMapper;
import com.yyzx.mapper.RoomMapper;
import com.yyzx.pojo.Bed;
import com.yyzx.pojo.Beddetails;
import com.yyzx.pojo.Customer;
import com.yyzx.pojo.Room;
import com.yyzx.pojo.vo.*;
import com.yyzx.service.BedService;
import com.yyzx.mapper.BedMapper;
import com.yyzx.utils.BizCode;
import jakarta.annotation.Resource;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.stream.Collectors;

/**
 * @author qubo
 * @description 针对表【bed】的数据库操作Service实现
 * @createDate 2024-12-20 14:38:26
 */
@Service
public class BedServiceImpl extends ServiceImpl<BedMapper, Bed>
        implements BedService {
    @Resource
    private BedMapper bedMapper;
    @Resource
    private CustomerMapper customerMapper;
    @Resource
    private BeddetailsMapper beddetailsMapper;
    @Resource
    private RoomMapper roomMapper;

    @Override
    public Result<Void> addBed(Bed bed) {
        boolean save = this.save(bed);
        if (save) {
            return Result.success(BizCode.ADD_SUCCESS);
        }
        return Result.fail(BizCode.ADD_FILE);
    }

    @Override
    public Result<Void> updateBed(Bed bed) {
        if (this.updateById(bed)) {
            return Result.success(BizCode.UPDATE_SUCCESS);
        }
        return Result.fail(BizCode.UPDATE_FILE);
    }

    @Override
    public Result<Void> deleteBed(Integer id) {
        return this.removeById(id) ? Result.success(BizCode.DELETE_SUCCESS) : Result.fail(BizCode.DELETE_FILE);
    }

    @Override
    public Result<Bed> findBedById(Integer id) {
        Bed bed = this.getById(id);
        if (bed != null) {
            return Result.success(BizCode.GET_SUCCESS, bed);
        }
        return Result.fail(BizCode.NO_DATA);
    }

    @Override
    public PageResult<List<BedVO>> findBed(Integer currentPage, Integer pageSize, String roomNo, Integer bedStatus) {
        // 设置分页的参数
        Page<Bed> page = new Page<>(currentPage, pageSize);
        // 设置条件查询的参数
        LambdaQueryWrapper<Bed> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.like(StringUtils.isNotBlank(roomNo), Bed::getRoomNo, roomNo)
                .like(bedStatus != null, Bed::getBedStatus, bedStatus);
        // 查询
        this.bedMapper.selectPage(page, queryWrapper);
        // 处理数据
        if (page.getRecords().size() > 0) {
            // 查询每张床对应的详情数据和所入住的客户姓名信息
            List<BedVO> list = new ArrayList<>();
            // 遍历床的信息
            page.getRecords().forEach(item -> {
                BedVO vo = new BedVO();
                BeanUtils.copyProperties(item, vo);
                // 查询床对应的明细数据
                Beddetails beddetails = this.beddetailsMapper.selectOne(new LambdaQueryWrapper<Beddetails>().eq(Beddetails::getBedId, item.getId()));
                if (beddetails != null) {
                    vo.setBedDetails(beddetails.getBedDetails());
                    vo.setEndDate(beddetails.getEndDate());
                    vo.setStartDate(beddetails.getStartDate());
                    // 查询入住的客户的信息
                    Customer customer = this.customerMapper.selectById(beddetails.getCustomerId());
                    if (Objects.nonNull(customer)) {
                        vo.setCustomerName(customer.getCustomerName());
                        vo.setCustomerSex(customer.getCustomerSex());
                    }
                }
                list.add(vo);
            });
            return new PageResult<>(page.getTotal(),list);
        }
        return new PageResult<>(0L, null);
    }

    @Override
    public Result<BedViewVO> findBedByFloor(String floor) {

        // 首先尝试直接从床位表中查询该楼层的床位
        // 根据楼层号提取数字部分，然后查询对应的房间号范围
        String floorNumber = floor.replaceAll("[^0-9]", "");
        if (!floorNumber.isEmpty()) {
            int floorNum = Integer.parseInt(floorNumber);
            int startRoomNo = floorNum * 100 + 1;
            int endRoomNo = floorNum * 100 + 99;
            
            // 查询该楼层范围内的所有床位
            List<Bed> bedsInFloor = this.bedMapper.selectList(
                new LambdaQueryWrapper<Bed>()
                    .ge(Bed::getRoomNo, startRoomNo)
                    .le(Bed::getRoomNo, endRoomNo)
            );
            
            if (!bedsInFloor.isEmpty()) {
                BedViewVO bedViewVO = new BedViewVO();
                
                // 统计床位数量
                bedViewVO.setBedTotal((long) bedsInFloor.size());
                bedViewVO.setBedUsed(bedsInFloor.stream().filter(bed -> bed.getBedStatus() == 2).count());
                bedViewVO.setBedEmpty(bedsInFloor.stream().filter(bed -> bed.getBedStatus() == 1).count());
                bedViewVO.setBedOut(bedsInFloor.stream().filter(bed -> bed.getBedStatus() == 3).count());
                
                // 按房间分组
                Map<Integer, List<Bed>> bedsByRoom = bedsInFloor.stream()
                    .collect(Collectors.groupingBy(Bed::getRoomNo));
                
                List<RoomVO> roomVOList = new ArrayList<>();
                bedsByRoom.forEach((roomNo, beds) -> {
                    RoomVO roomVO = new RoomVO();
                    roomVO.setRoomNo(roomNo);
                    roomVO.setRoomFloor(floor);
                    roomVO.setBeds(beds);
                    roomVOList.add(roomVO);
                });
                
                bedViewVO.setRooms(roomVOList);
                return Result.success(BizCode.GET_SUCCESS, bedViewVO);
            }
        }
        
        // 如果床位表中没有数据，再尝试从房间表中查询
        List<Room> rooms = this.roomMapper.selectList(new LambdaQueryWrapper<Room>().eq(Room::getRoomFloor, floor));
        if(rooms.size() > 0){
            BedViewVO bedViewVO = new BedViewVO();
            
            // 获取当前楼层所有房间的房间号
            List<Integer> roomNos = rooms.stream().map(Room::getRoomNo).toList();
            
            // 查询当前楼层床位总数
            bedViewVO.setBedTotal(bedMapper.selectCount(new LambdaQueryWrapper<Bed>().in(Bed::getRoomNo, roomNos)));
            // 已使用床的数量（状态为2：有人）
            bedViewVO.setBedUsed(bedMapper.selectCount(new LambdaQueryWrapper<Bed>().in(Bed::getRoomNo, roomNos).eq(Bed::getBedStatus, 2)));
            // 空闲床的数量（状态为1：空闲）
            bedViewVO.setBedEmpty(bedMapper.selectCount(new LambdaQueryWrapper<Bed>().in(Bed::getRoomNo, roomNos).eq(Bed::getBedStatus, 1)));
            // 外出床的数量（状态为3：外出）
            bedViewVO.setBedOut(bedMapper.selectCount(new LambdaQueryWrapper<Bed>().in(Bed::getRoomNo, roomNos).eq(Bed::getBedStatus, 3)));
            
            List<RoomVO> roomVOList = new ArrayList<>();
            // 遍历房间，查询房间对应的所有床位
            rooms.forEach(item->{
                RoomVO roomVO = new RoomVO();
                BeanUtils.copyProperties(item,roomVO);
                List<Bed> beds = this.bedMapper.selectList(new LambdaQueryWrapper<Bed>().eq(Bed::getRoomNo, item.getRoomNo()));
                roomVO.setBeds(beds);
                roomVOList.add(roomVO);
            });
            bedViewVO.setRooms(roomVOList);
            return Result.success(BizCode.GET_SUCCESS , bedViewVO);
        }
        
        return Result.fail(BizCode.NO_DATA);
    }

    @Override
    public Result<List<Bed>> findBedByRoomNo(String roomNo) {
        List<Bed> list = this.bedMapper.selectList(new LambdaQueryWrapper<Bed>().eq(Bed::getRoomNo, roomNo).eq(Bed::getBedStatus, 1));
        if(list.size() > 0){
            return Result.success(BizCode.GET_SUCCESS , list);
        }
        return Result.fail(BizCode.NO_DATA);
    }

    @Override
    public Result<List<Bed>> getAllBeds() {
        List<Bed> list = this.bedMapper.selectList(null);
        return Result.success(BizCode.GET_SUCCESS, list);
    }

    @Override
    public Result<List<Room>> getAllRooms() {
        List<Room> list = this.roomMapper.selectList(null);
        return Result.success(BizCode.GET_SUCCESS, list);
    }

}




