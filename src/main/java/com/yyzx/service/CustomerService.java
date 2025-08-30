package com.yyzx.service;

import com.yyzx.pojo.Customer;
import com.baomidou.mybatisplus.extension.service.IService;
import com.yyzx.pojo.vo.PageResult;
import com.yyzx.pojo.vo.Result;

import java.util.List;

/**
* @author DELL
* @description 针对表【customer】的数据库操作Service
* @createDate 2024-12-21 16:34:35
*/
public interface CustomerService extends IService<Customer> {

    Result<Void> addCustomer(Customer customer);

    Result<Void> updateCustomer(Customer customer);

    Result<Void> deleteCustomer(Integer id);

    Result<Customer> findCustomerByid(Integer id);

    PageResult<List<Customer>> findCustomer(Integer currentPage, Integer pageSize, String customerName);
}
