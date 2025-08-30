package com.yyzx.controller;

import com.yyzx.pojo.Room;
import com.yyzx.pojo.vo.PageResult;
import com.yyzx.pojo.vo.Result;
import com.yyzx.service.RoomService;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/room")
public class RoomController {
    @Resource
    private RoomService roomService;

    /**
     * 查询所有房间信息
     * @return
     */
    @GetMapping("/all")
    public Result<List<Room>> getAllRooms(){
        return this.roomService.getAllRooms();
    }
    /**
     * 分页与条件查询房间信息
     */
    @GetMapping
    public PageResult<List<Room>> findRoom(
            @RequestParam(name="currentPage" ,defaultValue = "1")Integer currentPage,
            @RequestParam(name="pageSize" ,defaultValue = "10")Integer pageSize,
            @RequestParam(name="roomFloor" ,required = false)String roomFloor,
            @RequestParam(name="roomNo" ,required = false)Integer roomNo){
        return this.roomService.findRoom(currentPage,pageSize,roomFloor,roomNo);
    }
    /**
     * 添加房间数据
     */
    @PostMapping
    public Result<Void> addRoom(@RequestBody Room room){
        return this.roomService.addRoom(room);
    }
    /**
     * 修改房间数据
     */
    @PutMapping
    public Result<Void> updateRoom(@RequestBody Room room){
        return this.roomService.updateRoom(room);
    }
    /**
     * 删除房间数据
     */
    @DeleteMapping("/{id}")
    public Result<Void> deleteRoom(@PathVariable Integer id){
        return this.roomService.deleteRoom(id);
    }
}
