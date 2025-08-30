package com.yyzx.service;

import com.yyzx.pojo.Bed;
import com.yyzx.pojo.Room;
import com.baomidou.mybatisplus.extension.service.IService;
import com.yyzx.pojo.vo.BedVO;
import com.yyzx.pojo.vo.BedViewVO;
import com.yyzx.pojo.vo.PageResult;
import com.yyzx.pojo.vo.Result;

import java.util.List;

/**
* @author qubo
* @description 针对表【bed】的数据库操作Service
* @createDate 2024-12-20 14:38:26
*/
public interface BedService extends IService<Bed> {

    Result<Void> addBed(Bed bed);

    Result<Void> updateBed(Bed bed);

    Result<Void> deleteBed(Integer id);

    Result<Bed> findBedById(Integer id);

    PageResult<List<BedVO>> findBed(Integer currentPage, Integer pageSize, String roomNo, Integer bedStatus);

    Result<BedViewVO> findBedByFloor(String floor);

    Result<List<Bed>> findBedByRoomNo(String roomNo);

    // 测试方法：获取所有床位数据
    Result<List<Bed>> getAllBeds();

    // 测试方法：获取所有房间数据
    Result<List<Room>> getAllRooms();
}
