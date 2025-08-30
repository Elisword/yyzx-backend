package com.yyzx.service;

import com.yyzx.pojo.Nurselevel;
import com.baomidou.mybatisplus.extension.service.IService;
import com.yyzx.pojo.Nursecontent;
import com.yyzx.pojo.vo.PageResult;
import com.yyzx.pojo.vo.Result;

import java.util.List;

/**
* @author DELL
* @description 针对表【nurselevel】的数据库操作Service
* @createDate 2024-12-27 08:48:04
*/
public interface NurselevelService extends IService<Nurselevel> {


    Result<Void> addNurselevel(Nurselevel nurselevel);

    Result<Void> updateNurselevel(Nurselevel nurselevel);

    Result<Void> deleteNurselevel(Integer id);

    Result<Nurselevel> findNurselevelById(Integer id);

    PageResult<List<Nurselevel>> findNurselevel(Integer currentPage, Integer pageSize, String customerName);

    Result<Void> changeNurselevelStatus(Nurselevel nurselevel, int newStatusNum);

    Result<Nursecontent> findById(Integer id);
}
