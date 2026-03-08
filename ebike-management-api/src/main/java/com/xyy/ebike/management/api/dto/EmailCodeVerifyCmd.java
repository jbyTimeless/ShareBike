package com.xyy.ebike.management.api.dto;

import com.xyy.dto.Command;
import lombok.Data;
import lombok.EqualsAndHashCode;

import javax.validation.constraints.NotBlank;

/**
 * 验证码验证
 *
 * @author wxd
 * @date 2021-11-11 10:39:17
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class EmailCodeVerifyCmd extends Command {

    /**
     * 邮箱
     */
    @NotBlank
    private String email;

    /**
     * 验证码
     */
    @NotBlank
    private String code;

    /**
     * 场景
     */
    @NotBlank
    private String scene;

    /**
     * 是否清除缓存
     */
    private Boolean cleanCache = true;

}
