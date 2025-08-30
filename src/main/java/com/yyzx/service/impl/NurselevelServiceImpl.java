package com.yyzx.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.StringUtils;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.yyzx.mapper.NursecontentMapper;
import com.yyzx.mapper.NursecontentMapper;
import com.yyzx.pojo.*;
import com.yyzx.pojo.Nurselevel;
import com.yyzx.pojo.vo.PageResult;
import com.yyzx.pojo.vo.Result;
import com.yyzx.service.NurselevelService;
import com.yyzx.mapper.NurselevelMapper;
import com.yyzx.utils.BizCode;
import jakarta.annotation.Resource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
* @author DELL
* @description 针对表【nurselevel】的数据库操作Service实现
* @createDate 2024-12-27 08:48:04
*/
@Service
public class NurselevelServiceImpl extends ServiceImpl<NurselevelMapper, Nurselevel>
    implements NurselevelService{

    @Resource
    private NurselevelMapper nurselevelMapper;
    @Resource
    private NursecontentMapper nursecontentMapper;


    @Override
    public Result<Void> addNurselevel(Nurselevel nurselevel) {
        return this.save(nurselevel)?Result.success(BizCode.ADD_SUCCESS):Result.fail(BizCode.ADD_FILE);
    }

    @Override
    public Result<Void> updateNurselevel(Nurselevel nurselevel) {
        return this.updateById(nurselevel)?Result.success(BizCode.UPDATE_SUCCESS):Result.fail(BizCode.UPDATE_FILE);
    }

    @Override
    public Result<Void> deleteNurselevel(Integer id) {
        return this.removeById(id)? Result.success(BizCode.DELETE_SUCCESS) : Result.fail(BizCode.DELETE_FILE);
    }

    @Override
    public Result<Nurselevel> findNurselevelById(Integer id) {
        Nurselevel nurselevel = this.getById(id);
        if(nurselevel != null) {
            return Result.success(BizCode.GET_SUCCESS,nurselevel);
        }
        return Result.fail(BizCode.NO_DATA);
    }
    @Override
    public PageResult<List<Nurselevel>> findNurselevel(Integer currentPage, Integer pageSize, String levelName) {
        Page<Nurselevel> page = new Page<>(currentPage, pageSize);
        LambdaQueryWrapper<Nurselevel> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.like(StringUtils.isNotBlank("level_name"), Nurselevel::getLevelName, levelName);
        this.nurselevelMapper.selectPage(page, queryWrapper);
        if(page.getRecords().size() > 0) {
            return new PageResult<>(page.getTotal(), page.getRecords());
        }
        return new PageResult<>(0L,null);
    }

    @Override
    public Result<Void> changeNurselevelStatus(Nurselevel nurselevel, int newStatusNum) {
        nurselevel.setLevelStatus(newStatusNum);
        return this.updateById(nurselevel)?Result.success(BizCode.UPDATE_SUCCESS):Result.fail(BizCode.UPDATE_FILE);
    }

    @Override
    public Result<Nursecontent> findById(Integer id) {
        Nursecontent nursecontent = nursecontentMapper.selectById(id);
        if(nursecontent != null) {
            return Result.success(BizCode.GET_SUCCESS,nursecontent);
        }
        return Result.fail(BizCode.NO_DATA);
    }
}








