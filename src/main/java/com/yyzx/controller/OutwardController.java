package com.yyzx.controller;

import com.yyzx.pojo.Outward;
import com.yyzx.pojo.vo.PageResult;
import com.yyzx.pojo.vo.Result;
import com.yyzx.service.OutwardService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/customer")
public class OutwardController {
    @Autowired
    private OutwardService outwardService;
    @PostMapping("/out")
    public Result<Void> addOutward(@RequestBody Outward outward) {
        return outwardService.addOutward(outward);
    }
    // 修改客户信息
    @PutMapping("/out")
    public Result<Void> updateOutward(@RequestBody Outward outward) {
        return outwardService.updateOutward(outward);
    }
    // 删除客户信息
    @DeleteMapping("/out/{id}")
    public Result<Void> deleteOutward(@PathVariable Integer id) {
        return outwardService.deleteOutward(id);
    }
    // 查询客户信息
    @GetMapping("/out/{id}")
    public Result<Outward> findOutwardById(@PathVariable Integer id) {
        return outwardService.findOutwardById(id);

    }
    @GetMapping("/out")
    public PageResult<List<Outward>> findOutward(
            @RequestParam(name="currentPage" ,defaultValue = "1")Integer currentPage,
            @RequestParam(name="pageSize" ,defaultValue = "10")Integer pageSize,
            @RequestParam(name="customerName" ,defaultValue = "")String customerName){
        return outwardService.findOutward(currentPage,pageSize,customerName);
    }

}
