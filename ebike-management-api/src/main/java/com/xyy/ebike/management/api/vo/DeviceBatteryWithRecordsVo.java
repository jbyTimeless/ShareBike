package com.xyy.ebike.management.api.vo;

import com.xyy.ebike.management.api.co.EsPageResult;
import com.xyy.ebike.management.api.dataobject.DeviceBatteryDO;
import lombok.Data;

@Data
public class DeviceBatteryWithRecordsVo {
    private DeviceBatteryDO batteryDetail;
    private EsPageResult<Object> batteryEsRecords;
    private String totalDistance;
}
