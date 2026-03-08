package com.xyy.ebike.management.api.clientobject;

import cn.afterturn.easypoi.excel.annotation.Excel;
import lombok.Data;

/**
 * @author liu'li'yi
 * @description
 * @date 2021/12/8 20:03
 */
@Data
public class DeviceVersionImeiCo {

    @Excel(name = "excel.DeviceVersionImeiCo.imei")
    private String imei;
}
