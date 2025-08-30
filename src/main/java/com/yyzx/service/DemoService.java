package com.yyzx.service;

import com.yyzx.pojo.Demo;
import com.yyzx.pojo.vo.PageResult;
import com.yyzx.pojo.vo.Result;

import java.util.List;

public interface DemoService {

    Result<Void> addDemo(Demo demo);

    Result<Void> deleteDemo(Integer id);

    Result<Void> updateDemo(Demo demo);

    Result<Demo> findDemoById(Integer id);

    PageResult<List<Demo>> findDemo(Integer pageNum, Integer pageSize, String name);

}
