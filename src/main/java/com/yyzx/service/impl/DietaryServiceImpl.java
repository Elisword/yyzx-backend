package com.yyzx.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.StringUtils;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.yyzx.pojo.Dietary;
import com.yyzx.pojo.Nursecontent;
import com.yyzx.pojo.Nurserecord;
import com.yyzx.pojo.vo.PageResult;
import com.yyzx.pojo.vo.Result;
import com.yyzx.service.DietaryService;
import com.yyzx.mapper.DietaryMapper;
import com.yyzx.utils.BizCode;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;

import java.util.List;

/**
* @author DELL
* @description 针对表【dietary(膳食表)】的数据库操作Service实现
* @createDate 2024-12-28 15:20:12
*/
@Service
public class DietaryServiceImpl extends ServiceImpl<DietaryMapper, Dietary>
    implements DietaryService{

    @Resource
    private DietaryMapper dietaryMapper;
    @Override
    public Result<Void> addDietary(Dietary dietary) {
        return this.save(dietary)? Result.success(BizCode.ADD_SUCCESS):Result.fail(BizCode.ADD_FILE);
    }

    @Override
    public Result<Void> updateDietary(Dietary dietary) {
        return this.updateById(dietary)? Result.success(BizCode.UPDATE_SUCCESS):Result.fail(BizCode.UPDATE_FILE);
    }

    @Override
    public Result<Void> deleteDietary(Integer id) {
        return this.removeById(id)? Result.success(BizCode.DELETE_SUCCESS):Result.fail(BizCode.DELETE_FILE);
    }

    @Override
    public Result<Dietary> findDietaryById(Integer id) {
        Dietary dietary = this.getById(id);
        if(dietary != null) {
            return Result.success(BizCode.GET_SUCCESS,dietary);
        }
        return Result.fail(BizCode.NO_DATA);
    }

    @Override
    public PageResult<List<Dietary>> findDietary(Integer currentPage, Integer pageSize, String name) {
        Page<Dietary> page = new Page<>(currentPage, pageSize);
        LambdaQueryWrapper<Dietary> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.like(StringUtils.isNotBlank("name"), Dietary::getName, name);
        this.dietaryMapper.selectPage(page, queryWrapper);
        if(page.getRecords().size() > 0) {
            return new PageResult<>(page.getTotal(), page.getRecords());
        }
        return new PageResult<>(0L,null);

    }
}




