package com.yyzx.pojo;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;
import lombok.Data;

/**
 * 膳食表
 * @TableName dietary
 */
@TableName(value ="dietary")
@Data
public class Dietary implements Serializable {
    /**
     * 膳食ID
     */
    @TableId(type = IdType.AUTO)
    private Integer id;

    /**
     * 删除标志
     */
    private Integer isDeleted;

    /**
     * 膳食类型
     */
    private String type;

    /**
     * 膳食名称
     */
    private String name;

    /**
     * 价格
     */
    private BigDecimal price;

    /**
     * 清真
     */
    private String islamic;

    /**
     * 图片
     */
    private String picture;

    /**
     * 创建时间
     */
    private Date createOn;

    @TableField(exist = false)
    private static final long serialVersionUID = 1L;
}