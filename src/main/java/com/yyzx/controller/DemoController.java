package com.yyzx.controller;

import com.yyzx.pojo.Demo;
import com.yyzx.pojo.vo.PageResult;
import com.yyzx.pojo.vo.Result;
import com.yyzx.service.DemoService;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 这是一个演示处理请求和响应的类
 */
@RestController
@RequestMapping("/demo")
// 用于生成文档接口时的注解（可以不写）
@Tag(name = "DemoController",description = "演示处理请求和响应")
public class DemoController {
    @Autowired
    private DemoService demoService;
    // 添加数据
    @PostMapping
    public Result<Void> addDemo(@RequestBody Demo demo){
        return this.demoService.addDemo(demo);
    }
    // 删除数据
    @DeleteMapping("/{id}")
    public Result<Void> deleteDemo(@PathVariable("id") Integer id){
        return this.demoService.deleteDemo(id);
    }
    // 修改数据
    @PutMapping
    public Result<Void> updateDemo(@RequestBody Demo demo){
        return this.demoService.updateDemo(demo);
    }
    // 通过id查询数据
    @GetMapping("/{id}")
    public Result<Demo> findDemoById(@PathVariable("id") Integer id){
        return this.demoService.findDemoById(id);
    }
    // 分页和条件查询
    @GetMapping
    public PageResult<List<Demo>> findDemo(
            @RequestParam(value = "pageNum" , defaultValue = "1") Integer pageNum,
            @RequestParam(value = "pageSize" , defaultValue = "10") Integer pageSize,
            @RequestParam(value = "name" , required = false) String name ){
        return this.demoService.findDemo(pageNum,pageSize,name);
    }

}
