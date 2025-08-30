package com.yyzx.controller;

import com.yyzx.pojo.Backdown;
import com.yyzx.pojo.vo.PageResult;
import com.yyzx.pojo.vo.Result;
import com.yyzx.service.BackdownService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import javax.naming.Name;
import java.util.List;

@RestController
@RequestMapping("/customer")
public class BackdownController {
    @Autowired
    private BackdownService backdownService;

    @PostMapping("/retreat")
    public Result<Void> addRetreatBackdown(@RequestBody Backdown backdown) {
        return backdownService.addRetreatBackdown(backdown);
    }

    // 修改客户信息
    @PutMapping("/retreat")
    public Result<Void> updateRetreatBackdown(@RequestBody Backdown backdown) {
        return backdownService.updateRetreatBackdown(backdown);
    }

    // 删除客户信息
    @DeleteMapping("/retreat/{id}")
    public Result<Void> deleteretreatBackdown(@PathVariable Integer id) {
        return backdownService.deleteretreatBackdown(id);
    }

    // 查询客户信息
    @GetMapping("/retreat/{id}")
    public Result<Backdown> findRetreatBackdownById(@PathVariable Integer id) {
        return backdownService.findRetreatBackdownById(id);
    }

    @GetMapping("/retreat")
    public PageResult<List<Backdown>> findRetreatBackdown(
            @RequestParam(name="currentPage" ,defaultValue = "1")Integer currentPage,
            @RequestParam(name="pageSize" ,defaultValue = "10")Integer pageSize,
            @RequestParam(name="customerName" ,defaultValue = "")String customerName){
        return backdownService.findRetreatBackdown(currentPage,pageSize,customerName);
    }
//    @PostMapping("/retreat")
//    public Result<Void> changeBackdownAuditStatus(@RequestParam(name = "backdown") Backdown backdown,
//                                                  @RequestParam(name = "auditStatus") int auditStatus) {
//        return backdownService.changeBackdownAuditStatus(backdown, auditStatus);
//    }
}
