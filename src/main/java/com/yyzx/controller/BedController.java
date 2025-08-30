package com.yyzx.controller;

import com.yyzx.pojo.Bed;
import com.yyzx.pojo.Room;
import com.yyzx.pojo.vo.BedVO;
import com.yyzx.pojo.vo.BedViewVO;
import com.yyzx.pojo.vo.PageResult;
import com.yyzx.pojo.vo.Result;
import com.yyzx.service.BedService;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/bed")
public class BedController {
    // 注入床位的service
    @Resource
    private BedService bedService;

    // 添加床位信息
    @PostMapping
    public Result<Void> addBed(@RequestBody Bed bed){
        return bedService.addBed(bed);
    }

    // 修改床位信息
    @PutMapping
    public Result<Void> updateBed(@RequestBody Bed bed){
        return bedService.updateBed(bed);
    }

    // 删除床位信息
    @DeleteMapping("/{id}")
    public Result<Void> deleteBed(@PathVariable("id") Integer id){
        return bedService.deleteBed(id);
    }

    // 根据id查询床位信息
    @GetMapping("/{id}")
    public Result<Bed> findBedById(@PathVariable("id") Integer id){
        return bedService.findBedById(id);
    }

    // 分页和条件查询床位信息
    @GetMapping
    public PageResult<List<BedVO>> findBed(
            @RequestParam(value = "currentPage" , defaultValue = "1") Integer currentPage,
            @RequestParam(value = "pageSize" , defaultValue = "10") Integer pageSize,
            @RequestParam(value = "roomNo" , required = false) String roomNo,
            @RequestParam(value = "bedStatus" , required = false) Integer bedStatus){
        return bedService.findBed(currentPage,pageSize,roomNo,bedStatus);
    }

    // 根据楼层查询当前楼层下的所有床位数据
    @GetMapping("/floor")
    public Result<BedViewVO> findBedByFloor(@RequestParam(name = "floor",defaultValue = "1F") String floor){
        return this.bedService.findBedByFloor(floor);
    }

    // 根据房间号查询该房间下的所有床位数据
    @GetMapping("/room")
    public Result<List<Bed>> findBedByRoomNo(@RequestParam(name = "roomNo") String roomNo){
        return this.bedService.findBedByRoomNo(roomNo);
    }

    // 测试接口：查看所有床位数据
    @GetMapping("/test/all")
    public Result<List<Bed>> getAllBeds(){
        return this.bedService.getAllBeds();
    }

    // 测试接口：查看所有房间数据
    @GetMapping("/test/rooms")
    public Result<List<Room>> getAllRooms(){
        return this.bedService.getAllRooms();
    }
}
