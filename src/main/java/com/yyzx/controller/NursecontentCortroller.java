package com.yyzx.controller;

import com.yyzx.pojo.Nursecontent;
import com.yyzx.pojo.Nurselevel;
import com.yyzx.pojo.vo.PageResult;
import com.yyzx.pojo.vo.Result;
import com.yyzx.service.NursecontentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

//护理项目

@RestController
@RequestMapping("/nurse")
public class NursecontentCortroller {
    @Autowired
    private NursecontentService nursecontentService;

    @PostMapping("/content")
    public Result<Void> addNursecontent(@RequestBody Nursecontent nursecontent) {
        return nursecontentService.addNursecontent(nursecontent);
    }

    @PutMapping("/content")
    public Result<Void> updateNursecontent(@RequestBody Nursecontent nursecontent) {
        return nursecontentService.updateNursecontent(nursecontent);
    }

    @DeleteMapping("/content/{id}")
    public Result<Void> deletetNursecontent(@PathVariable Integer id) {
        return nursecontentService.deleteNursecontent(id);
    }

    @GetMapping("/content/{id}")
    public Result<Nursecontent> findNursecontentById(@PathVariable Integer id) {
        return nursecontentService.findNursecontentById(id);
    }

    @GetMapping("/content")
    public PageResult<List<Nursecontent>> findNursecontent(
            @RequestParam(name="currentPage" ,defaultValue = "1")Integer currentPage,
            @RequestParam(name="pageSize" ,defaultValue = "10")Integer pageSize,
            @RequestParam(name="nursingName" ,defaultValue = "")String nursingName){
        return nursecontentService.findNursecontent(currentPage,pageSize,nursingName);
    }

    @PostMapping("/changecontent")
    public Result<Void> changeNursecontentStatus(@RequestParam(name = "nursecontent") Nursecontent nursecontent,
                                               @RequestParam(name = "newStatusNum") int newStatusNum) {
        return nursecontentService.changeNursecontentStatus(nursecontent, newStatusNum);
    }
}
