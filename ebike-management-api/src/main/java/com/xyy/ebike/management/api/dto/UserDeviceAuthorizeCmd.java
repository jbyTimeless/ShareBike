package com.xyy.ebike.management.api.dto;

import com.xyy.dto.Command;


import lombok.Data;

import javax.validation.constraints.NotNull;

/**
 * @author chenll
 * @version 1.0.0
 * @ClassName UserDeviceAuthorizeCmd.java
 * @Description
 * @createTime 2021年11月05日 10:00:00
 */
@Data
public class UserDeviceAuthorizeCmd extends Command {

    /**
     * 登录记录ID
     */
    @NotNull
    private Long id;
}
