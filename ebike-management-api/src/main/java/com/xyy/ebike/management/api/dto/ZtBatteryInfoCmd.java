package com.xyy.ebike.management.api.dto;

import com.xyy.dto.Command;
import lombok.Data;

import java.util.List;

/**
 * @author liu'jia'qing
 * @description 中天电池回调
 * @date 2022/8/30 15:31
 */
@Data
public class ZtBatteryInfoCmd extends Command {

    private String appid;

    private List<ZtBatteryInfoDataCmd> data;
}
