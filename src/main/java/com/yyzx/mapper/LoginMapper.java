package com.yyzx.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.yyzx.pojo.LoginUser;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

@Mapper
public interface LoginMapper extends BaseMapper<LoginUser> {
    
    LoginUser login(@Param("username") String username, @Param("password") String password);
} 