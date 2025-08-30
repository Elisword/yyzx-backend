package com.yyzx.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.StringUtils;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.yyzx.pojo.Outward;
import com.yyzx.pojo.Outward;
import com.yyzx.pojo.Outward;
import com.yyzx.pojo.vo.PageResult;
import com.yyzx.pojo.vo.Result;
import com.yyzx.service.OutwardService;
import com.yyzx.mapper.OutwardMapper;
import com.yyzx.utils.BizCode;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;

import java.util.List;

/**
* @author DELL
* @description 针对表【outward】的数据库操作Service实现
* @createDate 2024-12-23 20:59:44
*/
@Service
public class OutwardServiceImpl extends ServiceImpl<OutwardMapper, Outward>
    implements OutwardService{

    @Resource
    private OutwardMapper outwardMapper;
    @Override
    public Result<Void> addOutward(Outward outward) {
        boolean save = this.save(outward);
        if(save){
            return Result.success(BizCode.ADD_SUCCESS);
        }
        return Result.fail(BizCode.ADD_FILE);
    }

    @Override
    public Result<Void> updateOutward(Outward outward) {
        if(this.updateById(outward)){
            return Result.success(BizCode.UPDATE_SUCCESS);
        }
        return Result.fail(BizCode.UPDATE_FILE);
    }

    @Override
    public Result<Void> deleteOutward(Integer id) {
        return this.removeById(id)? Result.success(BizCode.DELETE_SUCCESS) : Result.fail(BizCode.DELETE_FILE);
    }

    @Override
    public Result<Outward> findOutwardById(Integer id) {
        Outward outward = this.getById(id);
        if (outward != null) {
            return Result.success(BizCode.GET_SUCCESS, outward);
        }
        return Result.fail(BizCode.NO_DATA);
    }

    @Override
    public PageResult<List<Outward>> findOutward(Integer currentPage, Integer pageSize, String customerName) {
        Page<Outward> page = new Page<>(currentPage, pageSize);
        LambdaQueryWrapper<Outward> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.like(StringUtils.isNotBlank("customer_name"), Outward::getCustomerName, customerName);
        this.outwardMapper.selectPage(page, queryWrapper);
        if(page.getRecords().size() > 0) {
            return new PageResult<>(page.getTotal(), page.getRecords());
        }
        return new PageResult<>(0L,null);
    }


}


