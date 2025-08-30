package com.yyzx.pojo;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import java.io.Serializable;
import lombok.Data;

/**
 * 
 * @TableName bed
 */
@TableName(value ="bed")
@Data
public class Bed implements Serializable {
    /**
     * 主键
     */
    @TableId(type = IdType.AUTO)
    private Integer id;

    /**
     * 房间编号
     */
    private Integer roomNo;

    /**
     * 房间状态 1：空闲  2：有人  3：外出
     */
    private Integer bedStatus;

    /**
     * 备注
     */
    private String remarks;

    /**
     * 床位编号
     */
    private String bedNo;

    @TableField(exist = false)
    private static final long serialVersionUID = 1L;
}