package com.yyzx.controller;

import com.yyzx.mapper.NurserecordMapper;
import com.yyzx.pojo.Nursecontent;
import com.yyzx.pojo.Nurserecord;
import com.yyzx.pojo.vo.PageResult;
import com.yyzx.pojo.vo.Result;
import com.yyzx.service.NurserecordService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

//护理记录*****

@RestController
@RequestMapping("/nurse")
public class NurserecordController {

    @Autowired
    private NurserecordService nurserecordService;

    @PostMapping("/record")
    public Result<Void> addNurserecord(@RequestBody Nurserecord nurserecord) {
        return nurserecordService.addNurserecord(nurserecord);
    }

    @PutMapping("/record")
    public Result<Void> updateNurserecord(@RequestBody Nurserecord nurserecord) {
        return nurserecordService.updateNurserecord(nurserecord);
    }

    @DeleteMapping("/record/{id}")
    public Result<Void> deletetNurserecord(@PathVariable Integer id) {
        return nurserecordService.deleteNurserecord(id);
    }

    @GetMapping("/record/{id}")
    public Result<Nurserecord> findNurserecordById(@PathVariable Integer id) {
        return nurserecordService.findNurserecordById(id);

    }

    @GetMapping("/record")
    public PageResult<List<Nurserecord>> findNurserecord(
            @RequestParam(name="currentPage" ,defaultValue = "1")Integer currentPage,
            @RequestParam(name="pageSize" ,defaultValue = "10")Integer pageSize,
            @RequestParam(name="nurseContent" ,defaultValue = "")String nurseRecordContent) {
        System.out.println(nurserecordService.findNurserecord(currentPage,pageSize,nurseRecordContent));
        return nurserecordService.findNurserecord(currentPage,pageSize,nurseRecordContent);
    }
}
