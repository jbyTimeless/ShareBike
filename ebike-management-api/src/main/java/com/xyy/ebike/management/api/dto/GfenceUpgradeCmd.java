package com.xyy.ebike.management.api.dto;

import com.xyy.dto.Command;
import lombok.Data;

import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;
import java.util.List;

/**
 * @author liu'li'yi
 * @description
 * @date 2021/12/14 11:05
 */
@Data
public class GfenceUpgradeCmd extends Command {

    /**
     * 服务区id
     */
    @NotEmpty
    private List<Long> serviceId;

    /**
     * 围栏使能 false:禁止 true:使能 默认:不使能
     */
    @NotNull
    private Boolean izFenceEnable;

    /**
     * 使能定时 false：未定时 true：定时
     */
    @NotNull
    private Boolean izTimerEnable;

    /**
     * 立即更新
     */
    @NotNull
    private Boolean updateNow;
}
