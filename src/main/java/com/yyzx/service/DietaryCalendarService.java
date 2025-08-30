package com.yyzx.service;

import com.yyzx.pojo.DietaryCalendar;
import com.baomidou.mybatisplus.extension.service.IService;
import com.yyzx.pojo.vo.PageResult;
import com.yyzx.pojo.vo.Result;

import java.util.List;

/**
* @author DELL
* @description 针对表【dietary_calendar】的数据库操作Service
* @createDate 2024-12-28 16:31:26
*/
public interface DietaryCalendarService extends IService<DietaryCalendar> {

    Result<Void> addDietaryCalendar(DietaryCalendar calendar);

    Result<Void> updateDietaryCalendar(DietaryCalendar calendar);

    Result<Void> deleteDietaryCalendar(Integer id);

    Result<DietaryCalendar> findDietaryCalendarById(Integer id);

    PageResult<List<DietaryCalendar>> findDietaryCalendar(Integer currentPage, Integer pageSize, String dietaryType);
}
