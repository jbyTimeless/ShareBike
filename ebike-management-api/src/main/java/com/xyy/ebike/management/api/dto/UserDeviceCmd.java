package com.xyy.ebike.management.api.dto;

import com.xyy.dto.Command;
import com.xyy.ebike.management.api.validation.DeleteGroup;
import com.xyy.ebike.management.api.validation.UpdateGroup;


import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

import javax.validation.constraints.NotNull;

/**
 * <p>
 * 用户设备授权表
 * </p>
 *
 * @author chenll
 * @since 2021-11-05
 */
@Data
@EqualsAndHashCode(callSuper = true)
@Accessors(chain = true)
public class UserDeviceCmd extends Command {

    private static final long serialVersionUID = 1L;

    /**
     * 设备ID
     */
    @NotNull(groups = {UpdateGroup.class, DeleteGroup.class})
    private Long id;

    /**
     * 设备码
     */
    @NotNull(groups = {UpdateGroup.class, DeleteGroup.class})
    private String code;

    /**
     * 设备名称
     */
    private String name;

    /**
     * 设备类型
     */
    private Integer type;

    /**
     * 用户ID
     */
    private Long userId;

    /**
     * 授权状态（1已授权 0未授权）
     */
    private Boolean status;

}
