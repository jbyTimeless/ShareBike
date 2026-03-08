package com.xyy.ebike.management.api.dto;

import com.xyy.dto.Command;
import com.xyy.ebike.management.api.validation.UpdateGroup;
import lombok.Data;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;


/**
 * @Description 编辑电池编号请求参数
 * @Author 余孛
 * @Date 2022/4/27 19:21
 */
@Data
public class StorageComponentEditDto extends Command {

    /**
     * 配件信息主键id
     */
    @NotNull(groups = {UpdateGroup.class})
    private Long id;


    /**
     * 配件编码
     */
    @NotBlank(groups = {UpdateGroup.class})
    private String componentNo;

    /**
     * 旧的配件编号,只有rfid才会上传
     */
    private String oldComponentNo;

    /**
     * 电压方案ID
     */
    private Long voltagePlanId;

    /**
     * 是否BMS
     */
    private Integer izBms;
}
