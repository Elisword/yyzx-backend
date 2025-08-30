package com.yyzx.pojo;

import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

@Data
@TableName("admin_user")
public class LoginUser {
    private String id;
    private String username;
    private String password;
} 