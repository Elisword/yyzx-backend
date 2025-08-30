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
 * @TableName customer
 */
@TableName(value ="customer")
@Data
public class Customer implements Serializable {
    /**
     * 主键
     */
    @TableId(type = IdType.AUTO)
    private Integer id;

    /**
     * 逻辑删除标记（0：显示；1：隐藏）
     */
    private Integer isDeleted;

    /**
     * 客户姓名
     */
    private String customerName;

    /**
     * 年龄
     */
    private Integer customerAge;

    /**
     * 性别  0：男  1：女
     */
    private Integer customerSex;

    /**
     * 身份证号
     */
    private String idcard;

    /**
     * 房间号
     */
    private String roomNo;

    /**
     * 所属楼房
     */
    private String buildingNo;

    /**
     * 入住时间
     */
    private Date checkinDate;

    /**
     * 合同到期时间
     */
    private Date expirationDate;

    /**
     * 联系电话
     */
    private String contactTel;

    /**
     * 床号
     */
    private Integer bedId;

    /**
     * 身心状况
     */
    private String psychosomaticState;

    /**
     * 注意事项
     */
    private String attention;

    /**
     * 出生日期
     */
    private Date birthday;

    /**
     * 身高
     */
    private String height;

    /**
     * 体重
     */
    private String weight;

    /**
     * 血型
     */
    private String bloodType;

    /**
     * 头像路径
     */
    private String filepath;

    /**
     * 关联系统健康管家(护工)  无管家设置  -1
     */
    private Integer userId;

    /**
     * 护理等级
     */
    private Integer levelId;

    /**
     * 家属
     */
    private String familyMember;

    @TableField(exist = false)
    private static final long serialVersionUID = 1L;
}