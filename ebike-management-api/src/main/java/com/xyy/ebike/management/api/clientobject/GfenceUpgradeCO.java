package com.xyy.ebike.management.api.clientobject;

import lombok.Data;

/**
 * @author liu'li'yi
 * @description
 * @date 2021/12/17 10:57
 */
@Data
public class GfenceUpgradeCO {

    /**
     * 围栏使能 false:禁止 true:使能 默认:不使能
     */
    private Boolean izFenceEnable;

    /**
     * 使能定时 false：未定时 true：定时
     */
    private Boolean izTimerEnable;
}
