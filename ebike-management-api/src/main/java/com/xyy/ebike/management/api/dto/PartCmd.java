package com.xyy.ebike.management.api.dto;

import com.xyy.dto.Command;
import com.xyy.ebike.management.api.validation.CreateGroup;
import lombok.Data;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;

/**
 * @Description
 * @Date 2021/12/21
 * @Created HTZ
 */
@Data
public class PartCmd extends Command {

    /**
     * 配件类型 0：头盔
     */
    @NotNull(groups = CreateGroup.class)
    private Integer type;

    /**
     * 头盔 MAC 地址
     */
    @NotBlank
    private String helmet;

    /**
     * 加盟商ID
     */
    private Long applyId;
}
