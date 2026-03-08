package com.xyy.ebike.management.domain.entity;

import lombok.Data;

/**
 * 登录入参
 *
 * @author wxd
 * @date 2021-11-09 20:28
 */
@Data
public class LoginEntity {

    /**
     * 系统型号
     */
    private String code;

    /**
     * 系统名称
     */
    private String name;

    /**
     * 系统类型 OperatorTypeEnum.java
     */
    private Integer type;
}
