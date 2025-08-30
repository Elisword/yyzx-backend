package com.yyzx.service;

import com.yyzx.pojo.Nursecontent;
import com.baomidou.mybatisplus.extension.service.IService;
import com.yyzx.pojo.vo.PageResult;
import com.yyzx.pojo.vo.Result;

import java.util.List;

/**
* @author DELL
* @description 针对表【nursecontent】的数据库操作Service
* @createDate 2024-12-27 17:36:53
*/
public interface NursecontentService extends IService<Nursecontent> {
    Result<Void> addNursecontent(Nursecontent nursecontent);


    Result<Void> updateNursecontent(Nursecontent nursecontent);

    Result<Void> deleteNursecontent(Integer id);

    Result<Nursecontent> findNursecontentById(Integer id);

    PageResult<List<Nursecontent>> findNursecontent(Integer currentPage, Integer pageSize, String nursingName);

    Result<Void> changeNursecontentStatus(Nursecontent nursecontent, int newStatusNum);
}
