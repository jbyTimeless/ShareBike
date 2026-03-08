package com.xyy.ebike.management.api.clientobject;

import lombok.Data;

import java.util.Set;

/**
 * @author wxd
 * @date 2021-11-22 15:23
 */
@Data
public class PermissionCo {

    /**
     * 权限code
     */
    private Set<String> codes;

    /**
     * 挪车参数
     */
    private MoveCarConfigCo moveCarConfigCo;

    /**
     * 换电视图
     */
    private ChangeBatteryConfigCo changeBatteryConfigCo;

    /**
     * 服务区ID数组
     */
    private Long[] serviceIds;
}
