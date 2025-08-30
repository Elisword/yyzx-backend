package com.yyzx.service.impl;

import com.yyzx.pojo.Demo;
import com.yyzx.pojo.vo.PageResult;
import com.yyzx.pojo.vo.Result;
import com.yyzx.service.DemoService;
import com.yyzx.utils.BizCode;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class DemoServiceImpl implements DemoService {
    @Override
    public Result<Void> addDemo(Demo demo) {
        System.out.println("添加数据" + demo);
        return Result.success(BizCode.SUCCESS);
    }

    @Override
    public Result<Void> deleteDemo(Integer id) {
        System.out.println("删除数据" + id);
        return Result.success(BizCode.SUCCESS);
    }

    @Override
    public Result<Void> updateDemo(Demo demo) {
        System.out.println("修改数据" + demo);
        return Result.success(BizCode.SUCCESS);
    }

    @Override
    public Result<Demo> findDemoById(Integer id) {
        Demo demo = new Demo();
        demo.setId(id);
        demo.setAge(20);
        demo.setName("lisi");
        demo.setSex("男");
        return Result.success(BizCode.SUCCESS,demo);
    }

    @Override
    public PageResult<List<Demo>> findDemo(Integer pageNum, Integer pageSize, String name) {
        List<Demo> list = new ArrayList<>();
        for(int i = 0 ; i < 10 ; i++){
            Demo demo = new Demo();
            demo.setId(i);
            demo.setAge(20+i);
            demo.setName("张三"+i);
            demo.setSex(i%2==0?"男":"女");
            list.add(demo);
        }
        PageResult<List<Demo>> pageResult = new PageResult<>();
        pageResult.setData(list);
        pageResult.setTotal(Long.parseLong(list.size()+""));
        return pageResult ;
    }
}
