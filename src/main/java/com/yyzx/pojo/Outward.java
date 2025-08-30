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
 * @TableName outward
 */
@TableName(value ="outward")
@Data
public class Outward implements Serializable {
    /**
     * 主键
     */
    @TableId(type = IdType.AUTO)
    private Integer id;

    /**
     * 备注
     */
    private String remarks;

    private String customerName;
    /**
     * 逻辑删除标记（0：显示；1：隐藏）
     */
    private Integer isDeleted;

    /**
     * 客户ID
     */
    private Integer customerId;

    /**
     * 外出事由
     */
    private String outgoingreason;

    /**
     * 外出时间
     */
    private Date outgoingtime;

    /**
     * 预计回院时间
     */
    private Date expectedreturntime;

    /**
     * 实际回院时间
     */
    private Date actualreturntime;

    /**
     * 陪同人
     */
    private String escorted;

    /**
     * 与老人关系
     */
    private String relation;

    /**
     * 陪同人电话
     */
    private String escortedtel;

    /**
     * 审批状态  0-已提交 1-同意  2-拒绝
     */
    private Integer auditstatus;

    /**
     * 审批人
     */
    private String auditperson;

    /**
     * 审批时间
     */
    private Date audittime;




    @TableField(exist = false)
    private static final long serialVersionUID = 1L;
}