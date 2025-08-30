package com.yyzx.service;

import com.yyzx.pojo.LoginUser;
import com.yyzx.pojo.vo.Result;

public interface LoginService {
    Result login(String username, String password);
} 