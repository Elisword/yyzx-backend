package com.yyzx.controller;

import com.yyzx.pojo.Dietary;
import com.yyzx.pojo.Nursecontent;
import com.yyzx.pojo.vo.PageResult;
import com.yyzx.pojo.vo.Result;
import com.yyzx.service.DietaryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

//膳食清单

@RestController
@RequestMapping("/health")
public class DietaryController {

    @Autowired
    private DietaryService dietaryService;

    @PostMapping("/dietary")
    public Result<Void> addDietary(@RequestBody Dietary dietary) {
        return dietaryService.addDietary(dietary);
    }

    @PutMapping("/dietary")
    public Result<Void> updateDietary(@RequestBody Dietary dietary) {
        return dietaryService.updateDietary(dietary);
    }

    @DeleteMapping("/dietary/{id}")
    public Result<Void> deletetDietary(@PathVariable Integer id) {
        return dietaryService.deleteDietary(id);
    }

    @GetMapping("/dietary/{id}")
    public Result<Dietary> findDietaryById(@PathVariable Integer id) {
        return dietaryService.findDietaryById(id);

    }

    @GetMapping("/dietary")
    public PageResult<List<Dietary>> findDietary(
            @RequestParam(name="currentPage" ,defaultValue = "1")Integer currentPage,
            @RequestParam(name="pageSize" ,defaultValue = "10")Integer pageSize,
            @RequestParam(name="name" ,defaultValue = "")String name){
        return dietaryService.findDietary(currentPage,pageSize,name);
    }
}
