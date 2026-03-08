package com.xyy.ebike.management.api.dto;

import com.xyy.dto.Command;
import lombok.Data;

import javax.validation.constraints.NotNull;

/**
 * @author liu'jia'qing
 * @description TODO
 * @date 2022/6/30 9:18
 */
@Data
public class CarTagTaskCloseCmd extends Command {

    @NotNull
    private Long taskId;

    /**
     *     ALARM = 1  # 巡检任务
     *     MOVE = 2  # 挪车任务
     *     CHANGE_BATTERY = 3  # 换电任务
     *     FIX = 4  # 维修任务
     */
    @NotNull
    private Integer type;
}
