package com.yyzx.controller;

import com.yyzx.pojo.Customer;
import com.yyzx.pojo.vo.PageResult;
import com.yyzx.pojo.vo.Result;
import com.yyzx.service.CustomerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/customer")
public class CustomerController {

    @Autowired
    private CustomerService customerService;

    // 入住登记（添加客户信息）
    @PostMapping("/regist")
    public Result<Void>  addCustomer(@RequestBody Customer customer) {
        return customerService.addCustomer(customer);
    }

    // 修改客户信息
    @PutMapping("/regist")
    public Result<Void> updateCustomer(@RequestBody Customer customer) {
        return customerService.updateCustomer(customer);
    }

    // 删除客户信息
    @DeleteMapping("/regist/{id}")
    public Result<Void> deleteCustomer(@PathVariable Integer id) {
        return customerService.deleteCustomer(id);
    }

    // 查询客户信息
    @GetMapping("/regist/{id}")
    public Result<Customer> findCustomerById(@PathVariable Integer id) {
        return customerService.findCustomerByid(id);
    }

    @GetMapping("/regist")
    public PageResult<List<Customer>> findCustomer(
            @RequestParam(name="currentPage" ,defaultValue = "1")Integer currentPage,
            @RequestParam(name="pageSize" ,defaultValue = "10")Integer pageSize,
            @RequestParam(name="customerName" ,defaultValue = "")String customerName){
        return customerService.findCustomer(currentPage,pageSize,customerName);
    }
}
