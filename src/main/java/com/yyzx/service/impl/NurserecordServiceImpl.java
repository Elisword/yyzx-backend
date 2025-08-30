package com.yyzx.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.StringUtils;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.yyzx.pojo.Nurselevel;
import com.yyzx.pojo.Nurserecord;
import com.yyzx.pojo.vo.PageResult;
import com.yyzx.pojo.vo.Result;
import com.yyzx.service.NurserecordService;
import com.yyzx.mapper.NurserecordMapper;
import com.yyzx.utils.BizCode;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;

import java.util.List;

/**
* @author DELL
* @description 针对表【nurserecord】的数据库操作Service实现
* @createDate 2024-12-27 15:29:45
*/
@Service
public class NurserecordServiceImpl extends ServiceImpl<NurserecordMapper, Nurserecord>
    implements NurserecordService{

    @Resource
    private NurserecordMapper nurserecordMapper;

    @Override
    public Result<Void> addNurserecord(Nurserecord nurserecord) {
        return this.save(nurserecord)? Result.success(BizCode.ADD_SUCCESS):Result.fail(BizCode.ADD_FILE);
    }

    @Override
    public Result<Void> updateNurserecord(Nurserecord nurserecord) {
        return this.updateById(nurserecord)? Result.success(BizCode.UPDATE_SUCCESS):Result.fail(BizCode.UPDATE_FILE);
    }

    @Override
    public Result<Void> deleteNurserecord(Integer id) {
        return this.removeById(id)? Result.success(BizCode.DELETE_SUCCESS):Result.fail(BizCode.DELETE_FILE);
    }

    @Override
    public Result<Nurserecord> findNurserecordById(Integer id) {
        Nurserecord nurserecord = this.getById(id);
        if(nurserecord != null) {
            return Result.success(BizCode.GET_SUCCESS,nurserecord);
        }
        return Result.fail(BizCode.NO_DATA);
    }

    @Override
    public PageResult<List<Nurserecord>> findNurserecord(Integer currentPage, Integer pageSize, String nurseRecordContent) {
        Page<Nurserecord> page = new Page<>(currentPage, pageSize);
        LambdaQueryWrapper<Nurserecord> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.like(StringUtils.isNotBlank(""), Nurserecord::getNursingContent, nurseRecordContent);
        this.nurserecordMapper.selectPage(page, queryWrapper);
        if(page.getRecords().size() > 0) {
            return new PageResult<>(page.getTotal(), page.getRecords());
        }
        return new PageResult<>(0L,null);
    }
}