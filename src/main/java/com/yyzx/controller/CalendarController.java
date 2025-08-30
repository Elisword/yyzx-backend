package com.yyzx.controller;

import com.yyzx.pojo.DietaryCalendar;
import com.yyzx.pojo.vo.PageResult;
import com.yyzx.pojo.vo.Result;
import com.yyzx.service.DietaryCalendarService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

//膳食管理

@RestController
@RequestMapping("/health")
public class CalendarController {
    
    @Autowired
    private DietaryCalendarService calendarService;

    @PostMapping("/calendar")
    public Result<Void> addDietaryDietaryCalendar(@RequestBody DietaryCalendar calendar) {
            return calendarService.addDietaryCalendar(calendar);
    }

    @PutMapping("/calendar")
    public Result<Void> updateDietaryDietaryCalendar(@RequestBody DietaryCalendar calendar) {
            return calendarService.updateDietaryCalendar(calendar);
    }

    @DeleteMapping("/calendar/{id}")
    public Result<Void> deletetDietaryDietaryCalendar(@PathVariable Integer id) {
            return calendarService.deleteDietaryCalendar(id);
    }

    @GetMapping("/calendar/{id}")
    public Result<DietaryCalendar> findDietaryDietaryCalendarById(@PathVariable Integer id) {
            return calendarService.findDietaryCalendarById(id);

    }
    
    @GetMapping("/calendar")
    public PageResult<List<DietaryCalendar>> findDietaryCalendar(
                @RequestParam(name="currentPage" ,defaultValue = "1")Integer currentPage,
                @RequestParam(name="pageSize" ,defaultValue = "10")Integer pageSize,
                @RequestParam(name="dietary_type" ,defaultValue = "")String dietaryType){
            return calendarService.findDietaryCalendar(currentPage,pageSize,dietaryType);
    }
}
