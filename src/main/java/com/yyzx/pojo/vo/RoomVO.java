package com.yyzx.pojo.vo;

import com.yyzx.pojo.Bed;
import lombok.Data;

import java.io.Serializable;
import java.util.List;

@Data
public class RoomVO implements Serializable {
    // 房间编号
    private Integer roomNo;
    // 房间楼层
    private String roomFloor;
    // 床位列表
    private List<Bed> beds;
}
