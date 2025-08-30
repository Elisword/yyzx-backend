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
 * @TableName beddetails
 */
@TableName(value ="beddetails")
@Data
public class Beddetails implements Serializable {
    /**
     * 主键
     */
    @TableId(type = IdType.AUTO)
    private Integer id;

    /**
     * 床位起始日期
     */
    private Date startDate;

    /**
     * 床位结束日期
     */
    private Date endDate;

    /**
     * 床位详情信息
     */
    private String bedDetails;

    /**
     * 顾客ID
     */
    private Integer customerId;

    /**
     * 床位ID
     */
    private Integer bedId;

    /**
     * 逻辑删除标记（0：显示；1：隐藏）
     */
    private Integer isDeleted;

    @TableField(exist = false)
    private static final long serialVersionUID = 1L;
}