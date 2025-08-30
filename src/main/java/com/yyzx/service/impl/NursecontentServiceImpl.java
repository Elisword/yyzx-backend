package com.yyzx.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.StringUtils;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.yyzx.pojo.Nursecontent;
import com.yyzx.pojo.Nurselevel;
import com.yyzx.pojo.vo.PageResult;
import com.yyzx.pojo.vo.Result;
import com.yyzx.service.NursecontentService;
import com.yyzx.mapper.NursecontentMapper;
import com.yyzx.utils.BizCode;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;

import java.util.List;

/**
* @author DELL
* @description 针对表【nursecontent】的数据库操作Service实现
* @createDate 2024-12-27 17:36:53
*/
@Service
public class NursecontentServiceImpl extends ServiceImpl<NursecontentMapper, Nursecontent>
    implements NursecontentService{
    @Resource
    private NursecontentMapper nursecontentMapper;

    @Override
    public Result<Void> addNursecontent(Nursecontent nursecontent) {
        return this.save(nursecontent)?Result.success(BizCode.ADD_SUCCESS):Result.fail(BizCode.ADD_FILE);
    }

    @Override
    public Result<Void> updateNursecontent(Nursecontent nursecontent) {
        return this.updateById(nursecontent)?Result.success(BizCode.UPDATE_SUCCESS):Result.fail(BizCode.UPDATE_FILE);
    }

    @Override
    public Result<Void> deleteNursecontent(Integer id) {
        return this.removeById(id)? Result.success(BizCode.DELETE_SUCCESS) : Result.fail(BizCode.DELETE_FILE);
    }

    @Override
    public Result<Nursecontent> findNursecontentById(Integer id) {
        Nursecontent nursecontent = this.getById(id);
        if(nursecontent != null) {
            return Result.success(BizCode.GET_SUCCESS,nursecontent);
        }
        return Result.fail(BizCode.NO_DATA);
    }

    @Override
    public PageResult<List<Nursecontent>> findNursecontent(Integer currentPage, Integer pageSize, String nursingName) {
        Page<Nursecontent> page = new Page<>(currentPage, pageSize);
        LambdaQueryWrapper<Nursecontent> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.like(StringUtils.isNotBlank("nursing_name"), Nursecontent::getNursingName, nursingName);
        this.nursecontentMapper.selectPage(page, queryWrapper);
        if(page.getRecords().size() > 0) {
            return new PageResult<>(page.getTotal(), page.getRecords());
        }
        return new PageResult<>(0L,null);
    }

    @Override
    public Result<Void> changeNursecontentStatus(Nursecontent nursecontent, int newStatusNum) {
        nursecontent.setStatus(newStatusNum);
        return this.updateById(nursecontent)?Result.success(BizCode.UPDATE_SUCCESS):Result.fail(BizCode.UPDATE_FILE);
    }
}



