package com.yyzx.service;

import com.yyzx.pojo.Backdown;
import com.baomidou.mybatisplus.extension.service.IService;
import com.yyzx.pojo.vo.PageResult;
import com.yyzx.pojo.vo.Result;

import java.util.List;

/**
* @author DELL
* @description 针对表【backdown】的数据库操作Service
* @createDate 2024-12-23 17:21:41
*/
public interface BackdownService extends IService<Backdown> {


    Result<Void> updateRetreatBackdown(Backdown backdown);

    Result<Void> deleteretreatBackdown(Integer id);

    Result<Backdown> findRetreatBackdownById(Integer id);

    PageResult<List<Backdown>> findRetreatBackdown(Integer currentPage, Integer pageSize, String backdownName);

    Result<Void> addRetreatBackdown(Backdown backdown);

    Result<Void> changeBackdownAuditStatus(Backdown backdown, int auditStatus);
}
