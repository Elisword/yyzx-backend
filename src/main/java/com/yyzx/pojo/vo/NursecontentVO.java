package com.yyzx.pojo.vo;

import lombok.Data;
import lombok.Getter;
import lombok.Setter;

import java.util.Date;

@Data
@Getter
@Setter
public class NursecontentVO {
    private Integer id;
    private String serial_number;
    private String nursing_name;
    private String service_price;
    private String message;
    private Integer status;
    private String execution_cycle;
    private String execution_times;
    private Integer is_deleted;
}
