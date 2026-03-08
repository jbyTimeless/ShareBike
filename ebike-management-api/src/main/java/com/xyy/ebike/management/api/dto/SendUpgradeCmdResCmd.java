package com.xyy.ebike.management.api.dto;

import com.xyy.dto.Command;
import lombok.Data;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;

/**
 * @author liu'jia'qing
 * @description 发送升级指令 返回结果
 * @date 2021/12/8 17:07
 */
@Data
public class SendUpgradeCmdResCmd extends Command {

    @NotBlank
    private String jobId;

    @NotNull
    private Integer cmdType;

    @NotBlank
    private String code;

}
