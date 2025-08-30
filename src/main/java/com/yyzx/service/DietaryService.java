package com.yyzx.service;

import com.yyzx.pojo.Dietary;
import com.baomidou.mybatisplus.extension.service.IService;
import com.yyzx.pojo.Nursecontent;
import com.yyzx.pojo.vo.PageResult;
import com.yyzx.pojo.vo.Result;

import java.util.List;

/**
* @author DELL
* @description 针对表【dietary(膳食表)】的数据库操作Service
* @createDate 2024-12-28 15:20:12
*/
public interface DietaryService extends IService<Dietary> {

    Result<Void> addDietary(Dietary dietary);

    Result<Void> updateDietary(Dietary dietary);

    Result<Void> deleteDietary(Integer id);

    Result<Dietary> findDietaryById(Integer id);

    PageResult<List<Dietary>> findDietary(Integer currentPage, Integer pageSize, String name);
}
