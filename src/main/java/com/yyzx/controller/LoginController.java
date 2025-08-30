package com.yyzx.controller;

import com.yyzx.pojo.vo.Result;
import com.yyzx.service.LoginService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

/**
 * 登录管理控制器
 * 
 * 功能说明：
 * 处理用户登录相关的HTTP请求
 * 提供登录验证接口
 * 
 * 注解说明：
 * @Tag - Swagger文档注解，用于API文档分组
 * @RestController - Spring注解，标识这是一个REST控制器
 * @RequestMapping - 指定控制器的基础URL路径
 * @CrossOrigin - 允许跨域请求
 * 
 * API接口：
 * POST /login/user - 用户登录接口
 */
@Tag(name = "登录管理", description = "登录相关接口")
@RestController
@RequestMapping("/login")
@CrossOrigin
public class LoginController {
    
    /** 注入登录业务逻辑层 */
    @Autowired
    private LoginService loginService;
    
    /**
     * 用户登录接口
     * 
     * 功能：
     * 1. 接收前端发送的用户名和密码
     * 2. 调用业务逻辑层验证用户身份
     * 3. 返回登录结果
     * 
     * HTTP方法：POST
     * URL：/login/user
     * 请求参数：
     * - username: 用户名
     * - password: 密码
     * 
     * 响应格式：
     * {
     *   "code": 1000,           // 状态码：1000-成功，1002-失败
     *   "message": "登录成功",   // 响应消息
     *   "data": {               // 用户数据（登录成功时）
     *     "id": "1",
     *     "username": "admin"
     *   }
     * }
     * 
     * @param username 用户名
     * @param password 密码
     * @return 登录结果
     */
    @Operation(summary = "用户登录")
    @PostMapping("/user")
    public Result login(@RequestParam String username, @RequestParam String password) {
        // 记录登录请求日志
        System.out.println("收到登录请求 - 用户名: " + username + ", 密码: " + password);
        
        // 调用业务逻辑层处理登录
        Result result = loginService.login(username, password);
        
        // 记录登录结果日志
        System.out.println("登录结果: " + result);
        
        // 返回登录结果
        return result;
    }
} 