package com.yyzx.controller;

import com.yyzx.pojo.User;
import com.yyzx.pojo.vo.PageResult;
import com.yyzx.pojo.vo.Result;
import com.yyzx.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 用户管理控制器
 * 
 * 功能说明：
 * 提供用户相关的RESTful API接口
 * 处理前端发来的HTTP请求，调用业务逻辑层处理数据
 * 
 * 注解说明：
 * @RestController - Spring注解，标识这是一个REST控制器，返回JSON数据
 * @RequestMapping - 指定控制器的基础URL路径
 * 
 * API设计：
 * 遵循RESTful设计原则，使用HTTP方法表示操作类型：
 * - POST: 创建资源
 * - PUT: 更新资源
 * - DELETE: 删除资源
 * - GET: 查询资源
 */
@RestController
@RequestMapping("/user")
public class UserController {

    /** 注入用户业务逻辑层 */
    @Autowired
    private UserService userService;

    /**
     * 添加用户
     * 
     * HTTP方法：POST
     * URL：/user/user
     * 请求体：User对象（JSON格式）
     * 
     * @param user 用户信息
     * @return 操作结果
     */
    @PostMapping("/user")
    public Result<Void> addRetreatUser(@RequestBody User user) {
        return userService.addUser(user);
    }

    /**
     * 更新用户信息
     * 
     * HTTP方法：PUT
     * URL：/user/user
     * 请求体：User对象（JSON格式）
     * 
     * @param user 用户信息
     * @return 操作结果
     */
    @PutMapping("/user")
    public Result<Void> updateRetreatUser(@RequestBody User user) {
        return userService.updateUser(user);
    }

    /**
     * 删除用户
     * 
     * HTTP方法：DELETE
     * URL：/user/user/{id}
     * 路径参数：用户ID
     * 
     * @param id 用户ID
     * @return 操作结果
     */
    @DeleteMapping("/user/{id}")
    public Result<Void> deleteretreatUser(@PathVariable Integer id) {
        return userService.deleteUser(id);
    }

    /**
     * 根据ID查询用户
     * 
     * HTTP方法：GET
     * URL：/user/user/{id}
     * 路径参数：用户ID
     * 
     * @param id 用户ID
     * @return 用户信息和操作结果
     */
    @GetMapping("/user/{id}")
    public Result<User> findRetreatUserById(@PathVariable Integer id) {
        return userService.findUserById(id);
    }

    /**
     * 分页查询用户列表
     * 
     * HTTP方法：GET
     * URL：/user/user?currentPage=1&pageSize=10&nickname=张三
     * 查询参数：
     * - currentPage: 当前页码（默认1）
     * - pageSize: 每页大小（默认10）
     * - nickname: 用户姓名（模糊查询，可选）
     * 
     * @param currentPage 当前页码
     * @param pageSize 每页大小
     * @param nickname 用户姓名
     * @return 分页结果
     */
    @GetMapping("/user")
    public PageResult<List<User>> findRetreatUser(
            @RequestParam(name="currentPage" ,defaultValue = "1")Integer currentPage,
            @RequestParam(name="pageSize" ,defaultValue = "10")Integer pageSize,
            @RequestParam(name="nickname" ,defaultValue = "")String nickname){
        return userService.findUser(currentPage,pageSize,nickname);
    }
}
