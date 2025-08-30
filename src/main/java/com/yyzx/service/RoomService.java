package com.yyzx.service;

import com.yyzx.pojo.Room;
import com.baomidou.mybatisplus.extension.service.IService;
import com.yyzx.pojo.vo.PageResult;
import com.yyzx.pojo.vo.Result;

import java.util.List;

/**
* @author qubo
* @description 针对表【room】的数据库操作Service
* @createDate 2024-12-20 16:18:52
*/
public interface RoomService extends IService<Room> {

    Result<List<Room>> getAllRooms();

    PageResult<List<Room>> findRoom(Integer currentPage, Integer pageSize, String roomFloor, Integer roomNo);

    Result<Void> addRoom(Room room);

    Result<Void> updateRoom(Room room);

    Result<Void> deleteRoom(Integer id);
}
