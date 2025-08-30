package com.yyzx.service;

import com.yyzx.pojo.User;
import com.baomidou.mybatisplus.extension.service.IService;
import com.yyzx.pojo.vo.PageResult;
import com.yyzx.pojo.vo.Result;

import java.util.List;

/**
 * 用户业务逻辑层接口
 * 
 * 功能说明：
 * 定义用户相关的业务逻辑方法，是控制器层和数据访问层之间的桥梁
 * 继承MyBatis Plus的IService，提供基础的CRUD服务
 * 
 * 继承说明：
 * IService<User> - MyBatis Plus提供的服务接口
 * 自动提供以下方法：
 * - save(T entity) - 保存实体
 * - removeById(Serializable id) - 根据ID删除
 * - updateById(T entity) - 根据ID更新
 * - getById(Serializable id) - 根据ID查询
 * - list(Wrapper<T> queryWrapper) - 条件查询列表
 * - page(Page<T> page, Wrapper<T> queryWrapper) - 分页查询
 * 
 * 业务方法说明：
 * 所有方法都返回Result对象，统一处理成功/失败状态
 * 
 * @author DELL
 * @description 针对表【user】的数据库操作Service
 * @createDate 2024-12-31 16:20:49
 */
public interface UserService extends IService<User> {

    /**
     * 添加用户
     * 
     * @param user 用户信息
     * @return 操作结果
     */
    Result<Void> addUser(User user);

    /**
     * 更新用户信息
     * 
     * @param user 用户信息
     * @return 操作结果
     */
    Result<Void> updateUser(User user);

    /**
     * 删除用户
     * 
     * @param id 用户ID
     * @return 操作结果
     */
    Result<Void> deleteUser(Integer id);

    /**
     * 根据ID查询用户
     * 
     * @param id 用户ID
     * @return 用户信息和操作结果
     */
    Result<User> findUserById(Integer id);

    /**
     * 分页查询用户列表
     * 
     * @param currentPage 当前页码
     * @param pageSize 每页大小
     * @param nickname 用户姓名（模糊查询）
     * @return 分页结果
     */
    PageResult<List<User>> findUser(Integer currentPage, Integer pageSize, String nickname);
}
