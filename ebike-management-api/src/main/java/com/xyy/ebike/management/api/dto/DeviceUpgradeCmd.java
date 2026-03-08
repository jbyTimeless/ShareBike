package com.xyy.ebike.management.api.dto;

import com.xyy.dto.Command;
import lombok.Data;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import java.util.List;

/**
 * @author liu'li'yi
 * @description
 * @date 2021/12/7 14:01
 */
@Data
public class DeviceUpgradeCmd extends Command {

    /**
     * 需升级设备版本号
     */
    @NotBlank
    private String originalVersion;

    /**
     * 需升至的目标版本号
     */
    @NotBlank
    private String targetVersion;

    /**
     * 升级包crc校验值，为空则不校验
     */
    @NotNull
    private Integer crc;

    /**
     * 升级配置地址
     */
    @NotBlank
    private String url;

    /**
     * 升级方式 0: 路径升级 1：指定imei升级
     */
    @NotNull
    private Integer mode;

    /**
     * 设备列表，逗号分割
     */
    private String imei;

    /**
     * 设备列表，逗号分割
     */
    private List<Long> serviceIds;

}
