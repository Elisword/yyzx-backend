package com.yyzx.pojo;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import java.io.Serializable;
import java.util.Date;
import lombok.Data;

/**
 * 
 * @TableName dietary_calendar
 */
@TableName(value ="dietary_calendar")
@Data
public class DietaryCalendar implements Serializable {
    /**
     * 膳食日历ID
     */
    @TableId
    private Integer id;

    /**
     * 膳食编号
     */
    private Integer dietaryId;

    /**
     * 早餐中餐晚餐
     */
    private String dietaryType;

    /**
     * 星期
     */
    private String weekDay;

    /**
     * 口味（多糖、多盐、少糖、少盐）
     */
    private String taste;

    /**
     * 创建时间
     */
    private Date createOn;

    @TableField(exist = false)
    private static final long serialVersionUID = 1L;
}