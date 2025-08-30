package com.yyzx.pojo.vo;

import lombok.Data;

import java.util.List;

/**
 * 封装床位示意图页面需要的数据实体对象
 */
@Data
public class BedViewVO {
    // 床的总数量
    private Long bedTotal;
    // 已使用床的数量
    private Long bedUsed;
    // 空床的数量
    private Long bedEmpty;
    // 外出床的数量
    private Long bedOut;
    // 房间列表
    private List<RoomVO> rooms;
}
