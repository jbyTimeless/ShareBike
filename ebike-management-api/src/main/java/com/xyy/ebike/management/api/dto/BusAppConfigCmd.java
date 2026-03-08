package com.xyy.ebike.management.api.dto;

import com.xyy.dto.Command;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

import javax.validation.constraints.NotNull;

/**
 * 商家端APP视图数据权限
 *
 * @author wxd
 * @date 2021-11-22 10:30
 */
@EqualsAndHashCode(callSuper = true)
@Data
@Accessors(chain = true)
public class BusAppConfigCmd extends Command {

    /**
     * 角色ID
     */
    @NotNull
    private Long roleId;

    /**
     * 换电视图
     */
    private ChangeBatteryConfigCmd batteryConfigCmd;

    /**
     * 挪车视图
     */
    private MoveCarConfigCmd carConfigCmd;
}
