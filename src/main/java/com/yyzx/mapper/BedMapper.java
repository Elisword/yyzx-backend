package com.yyzx.mapper;

import com.yyzx.pojo.Bed;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Select;

import java.util.List;

/**
* @author qubo
* @description 针对表【bed】的数据库操作Mapper
* @createDate 2024-12-20 14:38:26
* @Entity com.yyzx.pojo.Bed
*/
public interface BedMapper extends BaseMapper<Bed> {

    @Select("select COUNT(id) from bed;")
    int getBedCount();

    @Select("select COUNT(id) from bed where bed_status = 1;")
    int getBedEmptyCount();

    @Select("select COUNT(id) from bed where bed_status = 2;")
    int getBedUsedCount();

    @Select("select COUNT(id) from bed where bed_status = 3;")
    int getBedOutCount();

    @Select("select id,room_no,bed_no from bed;")
    List<Bed> getBeds();
}




