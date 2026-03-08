package com.xyy.ebike.management.api.dto;

import com.xyy.dto.Command;


import lombok.Data;
import lombok.EqualsAndHashCode;

import javax.validation.constraints.NotBlank;

/**
 * 邮件发送验证码
 *
 * @author wxd
 * @date 2021年11月29日11:06:28
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class EmailSendCodeCmd extends Command {

    /**
     * 邮箱
     */
    @NotBlank
    private String email;

    /**
     * 场景（1：登录；2：注册；3|其他）
     */
    @NotBlank
    private String scene;

}
