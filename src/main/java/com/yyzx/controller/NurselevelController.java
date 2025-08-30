package com.yyzx.controller;

import com.yyzx.pojo.Nurselevel;
import com.yyzx.pojo.Nursecontent;
import com.yyzx.pojo.vo.PageResult;
import com.yyzx.pojo.vo.Result;
import com.yyzx.service.NurselevelService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

//护理级别*****

@RestController
@RequestMapping("/nurse")
public class NurselevelController {

    @Autowired
    private NurselevelService nurselevelService;

    @PostMapping("/level")
    public Result<Void> addNurselevel(@RequestBody Nurselevel nurselevel) {
        return nurselevelService.addNurselevel(nurselevel);
    }

    // 修改客户信息
    @PutMapping("/level")
    public Result<Void> updateNurselevel(@RequestBody Nurselevel nurselevel) {
        return nurselevelService.updateNurselevel(nurselevel);
    }

    // 删除客户信息
    @DeleteMapping("/level/{id}")
    public Result<Void> deletetNurselevel(@PathVariable Integer id) {
        return nurselevelService.deleteNurselevel(id);
    }

    // 查询客户信息
    @GetMapping("/level/{id}")
    public Result<Nurselevel> findNurselevelById(@PathVariable Integer id) {
        return nurselevelService.findNurselevelById(id);

    }
    @GetMapping("/level")
    public PageResult<List<Nurselevel>> findNurselevel(
            @RequestParam(name="currentPage" ,defaultValue = "1")Integer currentPage,
            @RequestParam(name="pageSize" ,defaultValue = "10")Integer pageSize,
            @RequestParam(name="levelName" ,defaultValue = "")String levelName){
        System.out.println(nurselevelService.findNurselevel(currentPage,pageSize,levelName));
        return nurselevelService.findNurselevel(currentPage,pageSize,levelName);
    }

    @PostMapping("/changelevel")
    public Result<Void> changeNurselevelStatus(@RequestParam(name = "nurselevel") Nurselevel nurselevel,
                                           @RequestParam(name = "newStatusNum") int newStatusNum) {
            return nurselevelService.changeNurselevelStatus(nurselevel, newStatusNum);
    }

    @GetMapping("/nursingname")
    public Result<Nursecontent> findById(@RequestParam(name = "id" ,defaultValue = "1" ) Integer id){
            return nurselevelService.findById(id);
    }
}
