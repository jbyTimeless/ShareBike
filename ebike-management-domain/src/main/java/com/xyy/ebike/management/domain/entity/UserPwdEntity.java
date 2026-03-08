package com.xyy.ebike.management.domain.entity;

import lombok.Data;

import java.io.Serializable;

/**
 * @author wxd
 * @date 2022-12-22 14:09
 */
@Data
public class UserPwdEntity implements Serializable {

    /**
     * 手机号
     */
    private String phone;

    /**
     * 验证码
     */
    private String validCode;

    /**
     * 旧密码
     */
    private String oldPwd;

    /**
     * 新密码
     */
    private String newPwd;

    private String pin;
}
