package com.xyy.ebike.management.api.dto;

import com.xyy.dto.Command;
import com.xyy.ebike.management.api.validation.CreateGroup;
import lombok.Data;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;

/**
 * @Description 库存配件配置信息请求参数
 * @Author 余孛
 * @Date 2022/4/27 11:29
 */
@Data
public class StorageComponentConfigurationDto extends Command {

    /**
     * id用于编辑时候传递参数
     */
    private Long id;

    /**
     * 配件名称
     */
    @NotBlank(groups = {CreateGroup.class})
    private String componentName;

    /**
     * 配件类型 1-电池 2-其他 3-RFID
     */
    @NotNull(message="配件类型不能为空")
    private Integer componentClassify;

    /**
     * 品牌
     */
    @NotBlank(groups = {CreateGroup.class})
    private String brand;

    /**
     * 有无编码 0-无 1-有
     */
    private Integer existCode;

    /**
     * 建议维修阈值
     */
    private Integer repairMaximum;

    /**
     * 建议报废阈值
     */
    private Integer abandonMaximum;


    /**
     * 启用禁用状态 0-禁用 1-启用
     */
    private Integer isEnable;

    /**
     * 电压方案ID
     */
    private Long voltagePlanId;

    /**
     * 是否BMS
     */
    private Integer izBms;
}
