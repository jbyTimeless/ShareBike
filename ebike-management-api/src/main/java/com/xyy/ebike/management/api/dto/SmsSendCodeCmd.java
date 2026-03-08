package com.xyy.ebike.management.api.dto;

import com.xyy.dto.Command;


import lombok.Data;
import lombok.EqualsAndHashCode;

import javax.validation.constraints.NotBlank;

/**
 * @author chenll
 * @version 1.0.0
 * @ClassName SmsSendCodeCmd.java
 * @Description
 * @createTime 2021年11月03日 14:24:00
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class SmsSendCodeCmd extends Command {

    /**
     * 手机号
     */
    @NotBlank
    private String phone;

    /**
     * 场景（1：登录；2：注册；3|其他）
     */
    @NotBlank
    private String scene;

}
