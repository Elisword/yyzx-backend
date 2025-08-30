package com.yyzx.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.StringUtils;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.yyzx.pojo.Backdown;
import com.yyzx.pojo.vo.PageResult;
import com.yyzx.pojo.vo.Result;
import com.yyzx.service.BackdownService;
import com.yyzx.mapper.BackdownMapper;
import com.yyzx.utils.BizCode;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;

import java.util.List;

/**
* @author DELL
* @description 针对表【backdown】的数据库操作Service实现
* @createDate 2024-12-23 17:21:41
*/
@Service
public class BackdownServiceImpl extends ServiceImpl<BackdownMapper, Backdown>
    implements BackdownService{
    @Resource
    private BackdownMapper backdownMapper;
    @Override
    public Result<Void> addRetreatBackdown(Backdown backdown) {
        boolean save = this.save(backdown);
        if(save){
            return Result.success(BizCode.ADD_SUCCESS);
        }
        return Result.fail(BizCode.ADD_FILE);
    }

    @Override
    public Result<Void> changeBackdownAuditStatus(Backdown backdown, int auditStatus) {
        backdown.setAuditstatus(auditStatus);
        return this.updateById(backdown)?Result.success(BizCode.UPDATE_SUCCESS):Result.fail(BizCode.UPDATE_FILE);
    }

    @Override
    public Result<Void> updateRetreatBackdown(Backdown backdown) {
        if(this.updateById(backdown)){
            return Result.success(BizCode.UPDATE_SUCCESS);
        }
        return Result.fail(BizCode.UPDATE_FILE);
    }

    @Override
    public Result<Void> deleteretreatBackdown(Integer id) {
        return this.removeById(id)? Result.success(BizCode.DELETE_SUCCESS) : Result.fail(BizCode.DELETE_FILE);
    }

    @Override
    public Result<Backdown> findRetreatBackdownById(Integer id) {
        Backdown backdown = this.getById(id);
        if (backdown != null) {
            return Result.success(BizCode.GET_SUCCESS, backdown);
        }
        return Result.fail(BizCode.NO_DATA); 
    }

    @Override
    public PageResult<List<Backdown>> findRetreatBackdown(Integer currentPage, Integer pageSize, String customerName) {
        Page<Backdown> page = new Page<>(currentPage, pageSize);
        LambdaQueryWrapper<Backdown> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.like(StringUtils.isNotBlank("customer_name"), Backdown::getCustomerName, customerName);
        this.backdownMapper.selectPage(page, queryWrapper);
        if(page.getRecords().size() > 0) {
            return new PageResult<>(page.getTotal(), page.getRecords());
        }
        return new PageResult<>(0L,null);
    }


}




