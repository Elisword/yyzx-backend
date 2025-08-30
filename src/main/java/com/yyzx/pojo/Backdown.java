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
 * @TableName backdown
 */
@TableName(value ="backdown")
@Data
public class Backdown implements Serializable {
    /**
     * 主键
     */
    @TableId(type = IdType.AUTO)
    private Integer id;

    /**
     * 备注
     */
    private String remarks;

    /**
     * 逻辑删除标记（0：显示；1：隐藏）
     */
    private Integer isDeleted;

    /**
     * 客户ID
     */
    private Integer customerId;

    /**
     * 客户姓名
     */
//    @TableField(exist = false)
    private String customerName;

    /**
     * 退住时间
     */
    private Date retreattime;

    /**
     * 退住类型 0-正常退住  1-死亡退住 2-保留床位
     */
    private Integer retreattype;

    /**
     * 退住原因
     */
    private String retreatreason;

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