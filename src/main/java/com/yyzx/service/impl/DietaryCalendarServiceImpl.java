package com.yyzx.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.StringUtils;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.yyzx.pojo.DietaryCalendar;
import com.yyzx.pojo.Nurserecord;
import com.yyzx.pojo.vo.PageResult;
import com.yyzx.pojo.vo.Result;
import com.yyzx.service.DietaryCalendarService;
import com.yyzx.mapper.DietaryCalendarMapper;
import com.yyzx.utils.BizCode;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;

import java.util.List;

/**
* @author DELL
* @description 针对表【dietary_calendar】的数据库操作Service实现
* @createDate 2024-12-28 16:31:26
*/
@Service
public class DietaryCalendarServiceImpl extends ServiceImpl<DietaryCalendarMapper, DietaryCalendar>
    implements DietaryCalendarService{

    @Resource
    private DietaryCalendarMapper dietaryCalendarMapper;
    @Override
    public Result<Void> addDietaryCalendar(DietaryCalendar calendar) {
        return this.save(calendar)? Result.success(BizCode.ADD_SUCCESS):Result.fail(BizCode.ADD_FILE);
    }

    @Override
    public Result<Void> updateDietaryCalendar(DietaryCalendar calendar) {
        return this.updateById(calendar)? Result.success(BizCode.UPDATE_SUCCESS):Result.fail(BizCode.UPDATE_FILE);
    }

    @Override
    public Result<Void> deleteDietaryCalendar(Integer id) {
        return this.removeById(id)? Result.success(BizCode.DELETE_SUCCESS):Result.fail(BizCode.DELETE_FILE);
    }

    @Override
    public Result<DietaryCalendar> findDietaryCalendarById(Integer id) {
        DietaryCalendar calendar = this.getById(id);
        if(calendar != null) {
            return Result.success(BizCode.GET_SUCCESS,calendar);
        }
        return Result.fail(BizCode.NO_DATA);
    }

    @Override
    public PageResult<List<DietaryCalendar>> findDietaryCalendar(Integer currentPage, Integer pageSize, String dietaryType) {
        Page<DietaryCalendar> page = new Page<>(currentPage, pageSize);
        LambdaQueryWrapper<DietaryCalendar> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.like(StringUtils.isNotBlank("dietary_type"), DietaryCalendar::getDietaryId, dietaryType);
        this.dietaryCalendarMapper.selectPage(page, queryWrapper);
        if(page.getRecords().size() > 0) {
            return new PageResult<>(page.getTotal(), page.getRecords());
        }
        return new PageResult<>(0L,null);
    }
}




