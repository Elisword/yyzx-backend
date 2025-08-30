package com.yyzx.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.StringUtils;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.yyzx.pojo.Room;
import com.yyzx.pojo.vo.PageResult;
import com.yyzx.pojo.vo.Result;
import com.yyzx.service.RoomService;
import com.yyzx.mapper.RoomMapper;
import com.yyzx.utils.BizCode;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;

import java.util.List;

/**
* @author qubo
* @description 针对表【room】的数据库操作Service实现
* @createDate 2024-12-20 16:18:52
*/
@Service
public class RoomServiceImpl extends ServiceImpl<RoomMapper, Room>
    implements RoomService{
    @Resource
    private RoomMapper roomMapper;

    @Override
    public Result<List<Room>> getAllRooms() {
        List<Room> list = this.list();
        if(list != null && list.size() > 0){
            return Result.success(BizCode.GET_SUCCESS,list);
        }
        return Result.fail(BizCode.NO_DATA);
    }

    @Override
    public PageResult<List<Room>> findRoom(Integer currentPage, Integer pageSize, String roomFloor, Integer roomNo) {
        // 设置分页参数
        Page<Room> page = new Page<>(currentPage, pageSize);
        // 设置条件
        LambdaQueryWrapper<Room> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(StringUtils.isNotBlank(roomFloor), Room::getRoomFloor, roomFloor)
                .eq(roomNo != null, Room::getRoomNo, roomNo);
        this.roomMapper.selectPage(page, queryWrapper);
        if (page.getRecords().size() > 0) {
            return new PageResult<>( page.getTotal(),page.getRecords());
        }
        return new PageResult<>( page.getTotal(),null);
    }

    @Override
    public Result<Void> addRoom(Room room) {
        if(this.save(room)){
            return Result.success(BizCode.ADD_SUCCESS);
        }
        return Result.fail(BizCode.ADD_FILE);
    }

    @Override
    public Result<Void> updateRoom(Room room) {
        return this.updateById(room)?Result.success(BizCode.UPDATE_SUCCESS):Result.fail(BizCode.UPDATE_FILE);
    }

    @Override
    public Result<Void> deleteRoom(Integer id) {
        return this.removeById(id)?Result.success(BizCode.DELETE_SUCCESS):Result.fail(BizCode.DELETE_FILE);
    }
}




