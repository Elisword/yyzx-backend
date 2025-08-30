package com.yyzx.pojo.vo;

import com.yyzx.pojo.Bed;
import lombok.Data;

import java.util.Date;

@Data
public class BedVO extends Bed {
    private Date startDate;
    private Date endDate;
    private String bedDetails;
    private String customerName;
    private Integer customerSex;
}
