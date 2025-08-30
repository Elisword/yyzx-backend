package com.yyzx.service.impl;

import com.yyzx.mapper.LoginMapper;
import com.yyzx.pojo.LoginUser;
import com.yyzx.pojo.vo.Result;
import com.yyzx.service.LoginService;
import com.yyzx.utils.BizCode;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class LoginServiceImpl implements LoginService {
    
    @Autowired
    private LoginMapper loginMapper;
    
    @Override
    public Result login(String username, String password) {
        LoginUser user = loginMapper.login(username, password);
        if (user != null) {
            return Result.success(BizCode.USER_LOGIN_SUCCESS, user);
        } else {
            return Result.fail(BizCode.USER_PASSWORD_ERROR);
        }
    }
} 