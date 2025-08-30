package com.yyzx.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.StringUtils;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.yyzx.pojo.Customer;
import com.yyzx.pojo.vo.PageResult;
import com.yyzx.pojo.vo.Result;
import com.yyzx.service.CustomerService;
import com.yyzx.mapper.CustomerMapper;
import com.yyzx.utils.BizCode;
import jakarta.annotation.Resource;
import org.apache.commons.lang3.ObjectUtils;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.OptionalLong;

/**
* @author DELL
* @description 针对表【customer】的数据库操作Service实现
* @createDate 2024-12-21 16:34:35
*/
@Service
public class CustomerServiceImpl extends ServiceImpl<CustomerMapper, Customer>
    implements CustomerService{

    @Resource
    private CustomerMapper customerMapper;

    @Override
    public Result<Void> addCustomer(Customer customer) {
        boolean save = this.save(customer);
        if(save) {
            return Result.success(BizCode.ADD_SUCCESS);
        }
        return Result.fail(BizCode.ADD_FILE);
    }

    @Override
    public Result<Void> updateCustomer(Customer customer) {
        System.out.println(customer);
        if (this.updateById(customer)) {
            return Result.success(BizCode.UPDATE_SUCCESS);
        }
        return Result.fail(BizCode.UPDATE_FILE);
    }

    @Override
    public Result<Void> deleteCustomer(Integer id) {

        return this.removeById(id)? Result.success(BizCode.DELETE_SUCCESS) : Result.fail(BizCode.DELETE_FILE);
    }

    @Override
    public Result<Customer> findCustomerByid(Integer id) {
        Customer customer = this.getById(id);
        if(customer != null) {
            return Result.success(BizCode.GET_SUCCESS,customer);
        }
        return Result.fail(BizCode.NO_DATA);
    }

    @Override
    public PageResult<List<Customer>> findCustomer(Integer currentPage, Integer pageSize, String customerName) {
        Page<Customer> page = new Page<>(currentPage, pageSize);
        LambdaQueryWrapper<Customer> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.like(StringUtils.isNotBlank("customer_name"), Customer::getCustomerName, customerName);
        this.customerMapper.selectPage(page, queryWrapper);
        if(page.getRecords().size() > 0) {
        return new PageResult<>(page.getTotal(), page.getRecords());
        }
        return new PageResult<>(0L,null);
    }
}




