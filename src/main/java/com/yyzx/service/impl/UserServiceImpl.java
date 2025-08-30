package com.yyzx.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.StringUtils;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.yyzx.pojo.Dietary;
import com.yyzx.pojo.User;
import com.yyzx.pojo.vo.PageResult;
import com.yyzx.pojo.vo.Result;
import com.yyzx.service.UserService;
import com.yyzx.mapper.UserMapper;
import com.yyzx.utils.BizCode;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 用户业务逻辑层实现类
 * 
 * 功能说明：
 * 实现UserService接口中定义的业务逻辑方法
 * 继承ServiceImpl，获得MyBatis Plus提供的基础CRUD功能
 * 
 * 继承说明：
 * ServiceImpl<UserMapper, User> - MyBatis Plus提供的服务实现基类
 * 自动提供基础的CRUD操作实现
 * 
 * 注解说明：
 * @Service - Spring注解，标识这是一个服务类，会被Spring容器管理
 * 
 * @author DELL
 * @description 针对表【user】的数据库操作Service实现
 * @createDate 2024-12-31 16:20:49
 */
@Service
public class UserServiceImpl extends ServiceImpl<UserMapper, User>
    implements UserService{

    /** 注入用户数据访问层 */
    @Autowired
    private UserMapper userMapper;
    
    /**
     * 添加用户
     * 
     * 实现逻辑：
     * 1. 调用MyBatis Plus的save方法保存用户
     * 2. 根据保存结果返回成功或失败状态
     * 
     * @param user 用户信息
     * @return 操作结果
     */
    @Override
    public Result<Void> addUser(User user) {
        // 使用MyBatis Plus的save方法保存用户
        // 返回true表示保存成功，false表示保存失败
        return this.save(user)? Result.success(BizCode.ADD_SUCCESS) : Result.fail(BizCode.ADD_FILE);
    }

    /**
     * 更新用户信息
     * 
     * 实现逻辑：
     * 1. 调用MyBatis Plus的updateById方法更新用户
     * 2. 根据更新结果返回成功或失败状态
     * 
     * @param user 用户信息
     * @return 操作结果
     */
    @Override
    public Result<Void> updateUser(User user) {
        // 使用MyBatis Plus的updateById方法更新用户
        // 返回true表示更新成功，false表示更新失败
        return this.updateById(user)? Result.success(BizCode.UPDATE_SUCCESS) : Result.fail(BizCode.UPDATE_FILE);
    }

    /**
     * 删除用户
     * 
     * 实现逻辑：
     * 1. 调用MyBatis Plus的removeById方法删除用户
     * 2. 根据删除结果返回成功或失败状态
     * 
     * @param id 用户ID
     * @return 操作结果
     */
    @Override
    public Result<Void> deleteUser(Integer id) {
        // 使用MyBatis Plus的removeById方法删除用户
        // 返回true表示删除成功，false表示删除失败
        return this.removeById(id)? Result.success(BizCode.DELETE_SUCCESS) : Result.fail(BizCode.DELETE_FILE);
    }

    /**
     * 根据ID查询用户
     * 
     * 实现逻辑：
     * 1. 调用MyBatis Plus的getById方法查询用户
     * 2. 如果查询到用户则返回成功结果，否则返回无数据结果
     * 
     * @param id 用户ID
     * @return 用户信息和操作结果
     */
    @Override
    public Result<User> findUserById(Integer id) {
        // 使用MyBatis Plus的getById方法查询用户
        User user = this.getById(id);
        if(user != null) {
            // 查询到用户，返回成功结果
            return Result.success(BizCode.GET_SUCCESS,user);
        }
        // 未查询到用户，返回无数据结果
        return Result.fail(BizCode.NO_DATA);
    }

    /**
     * 分页查询用户列表
     * 
     * 实现逻辑：
     * 1. 创建分页对象和查询条件
     * 2. 根据姓名进行模糊查询
     * 3. 执行分页查询并返回结果
     * 
     * @param currentPage 当前页码
     * @param pageSize 每页大小
     * @param nickname 用户姓名（模糊查询）
     * @return 分页结果
     */
    @Override
    public PageResult<List<User>> findUser(Integer currentPage, Integer pageSize, String nickname) {
        // 创建分页对象
        Page<User> page = new Page<>(currentPage, pageSize);
        
        // 创建查询条件构建器
        LambdaQueryWrapper<User> queryWrapper = new LambdaQueryWrapper<>();
        
        // 如果姓名不为空，添加模糊查询条件
        // StringUtils.isNotBlank检查字符串是否不为空且不只包含空白字符
        queryWrapper.like(StringUtils.isNotBlank(nickname), User::getNickname, nickname);
        
        // 执行分页查询
        this.userMapper.selectPage(page, queryWrapper);
        
        // 检查查询结果
        if(page.getRecords().size() > 0) {
            // 有数据，返回分页结果
            return new PageResult<>(page.getTotal(), page.getRecords());
        }
        // 无数据，返回空结果
        return new PageResult<>(0L,null);
    }
}




