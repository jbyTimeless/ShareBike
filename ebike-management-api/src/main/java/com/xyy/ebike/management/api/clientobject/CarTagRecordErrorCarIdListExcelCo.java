package com.xyy.ebike.management.api.clientobject;

import cn.afterturn.easypoi.excel.annotation.Excel;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @author liu'jia'qing
 * @description TODO
 * @date 2022/7/14 14:36
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class CarTagRecordErrorCarIdListExcelCo {

    @Excel(name = "车辆编号")
    private String carId;

}
