package com.yyzx.pojo;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import java.io.Serializable;
import java.util.Date;
import lombok.Data;

/**
 * 用户实体类
 * 
 * 功能说明：
 * 对应数据库中的user表，用于存储系统用户信息
 * 
 * 注解说明：
 * @TableName - MyBatis Plus注解，指定对应的数据库表名
 * @Data - Lombok注解，自动生成getter、setter、toString等方法
 * @TableId - 标识主键字段
 * @TableField - 标识数据库字段映射
 * 
 * 数据库表：user
 */
@TableName(value ="user")
@Data
public class User implements Serializable {
    /**
     * 主键ID
     * 使用自增策略，数据库自动生成
     */
    @TableId(type = IdType.AUTO)
    private Integer id;

    /**
     * 创建时间
     * 记录数据创建的时间戳
     */
    private Date createTime;

    /**
     * 创建者ID
     * 记录创建此数据的用户ID
     */
    private Integer createBy;

    /**
     * 更新时间
     * 记录数据最后修改的时间戳
     */
    private Date updateTime;

    /**
     * 更新者ID
     * 记录最后修改此数据的用户ID
     */
    private Integer updateBy;

    /**
     * 逻辑删除标记
     * 0：显示（正常数据）
     * 1：隐藏（已删除数据）
     * 用于软删除功能
     */
    private Integer isDeleted;

    /**
     * 真实姓名
     * 用户的真实姓名，用于显示
     */
    private String nickname;

    /**
     * 系统账号
     * 用户登录时使用的用户名
     */
    private String username;

    /**
     * 密码
     * 用户登录密码（建议加密存储）
     */
    private String password;

    /**
     * 性别
     * 0：女
     * 1：男
     */
    private Integer sex;

    /**
     * 邮箱地址
     * 用户的电子邮箱
     */
    private String email;

    /**
     * 电话号码
     * 用户的联系电话
     */
    private String phoneNumber;

    /**
     * 系统角色编号
     * 1：管理员
     * 2：健康管家
     * 用于权限控制
     */
    private Integer roleId;

    /**
     * 序列化版本号
     * 标记为不映射到数据库字段
     */
    @TableField(exist = false)
    private static final long serialVersionUID = 1L;
}