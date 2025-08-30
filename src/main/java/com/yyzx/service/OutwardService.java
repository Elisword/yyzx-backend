package com.yyzx.service;

import com.yyzx.pojo.Outward;
import com.baomidou.mybatisplus.extension.service.IService;
import com.yyzx.pojo.vo.PageResult;
import com.yyzx.pojo.vo.Result;

import java.util.List;

/**
* @author DELL
* @description 针对表【outward】的数据库操作Service
* @createDate 2024-12-23 20:59:44
*/
public interface OutwardService extends IService<Outward> {

    Result<Void> addOutward(Outward outward);

    Result<Void> updateOutward(Outward outward);

    Result<Void> deleteOutward(Integer id);

    Result<Outward> findOutwardById(Integer id);

    PageResult<List<Outward>> findOutward(Integer currentPage, Integer pageSize, String custormerName);
}
