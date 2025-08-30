package com.yyzx.mapper;

import com.yyzx.pojo.User;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;

/**
 * 用户数据访问层接口
 * 
 * 功能说明：
 * 继承MyBatis Plus的BaseMapper，提供基础的CRUD操作
 * 对应数据库中的user表
 * 
 * 继承说明：
 * BaseMapper<User> - MyBatis Plus提供的基础Mapper接口
 * 自动提供以下方法：
 * - insert(T entity) - 插入数据
 * - deleteById(Serializable id) - 根据ID删除
 * - updateById(T entity) - 根据ID更新
 * - selectById(Serializable id) - 根据ID查询
 * - selectList(Wrapper<T> queryWrapper) - 条件查询
 * - selectPage(Page<T> page, Wrapper<T> queryWrapper) - 分页查询
 * 
 * 注解说明：
 * @author DELL - 作者信息
 * @description - 接口描述
 * @createDate - 创建日期
 * @Entity - 对应的实体类
 * 
 * @author DELL
 * @description 针对表【user】的数据库操作Mapper
 * @createDate 2024-12-31 16:20:49
 * @Entity com.yyzx.pojo.User
 */
public interface UserMapper extends BaseMapper<User> {
    // 继承BaseMapper后，无需编写基础的CRUD方法
    // 如需自定义复杂查询，可在此添加自定义方法
    // 例如：
    // List<User> selectByRoleId(Integer roleId);
    // User selectByUsername(String username);
} 