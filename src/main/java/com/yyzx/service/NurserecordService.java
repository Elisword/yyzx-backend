package com.yyzx.service;

import com.yyzx.pojo.Nurserecord;
import com.baomidou.mybatisplus.extension.service.IService;
import com.yyzx.pojo.vo.PageResult;
import com.yyzx.pojo.vo.Result;

import java.util.List;

/**
* @author DELL
* @description 针对表【nurserecord】的数据库操作Service
* @createDate 2024-12-27 15:29:45
*/
public interface NurserecordService extends IService<Nurserecord> {

    Result<Void> addNurserecord(Nurserecord nurserecord);

    Result<Void> updateNurserecord(Nurserecord nurserecord);

    Result<Void> deleteNurserecord(Integer id);

    Result<Nurserecord> findNurserecordById(Integer id);

    PageResult<List<Nurserecord>> findNurserecord(Integer currentPage, Integer pageSize, String nurseRecordContent);
}
