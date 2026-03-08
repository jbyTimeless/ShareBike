package com.xyy.ebike.management.domain.entity;

import lombok.Data;

import java.time.LocalDateTime;

/**
 * C端用户
 *
 * @author wxd
 * @date 2021-12-22 14:07
 */
@Data
public class ClientUserEntity {

    private String pin;
    private String authNo;
    private String authName;
    private String email;
    private String phone;
    private Boolean izAuth;
    private Boolean izRiding;
    private Boolean izCareer;
    private Integer ridingState;
    private LocalDateTime createdAt;
}
