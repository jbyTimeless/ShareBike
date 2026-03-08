package com.xyy.ebike.management.api.dto;

import com.xyy.dto.Command;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

/**
 * @author liu'jia'qing
 * @description 绑定电池sn
 * @date 2022/8/31 18:38
 */
@EqualsAndHashCode(callSuper = true)
@Data
@Accessors(chain = true)
public class BindBatteryCmd extends Command {

    private String carId;

    private String imei;

    private String batterySn;
}
