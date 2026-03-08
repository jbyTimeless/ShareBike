package com.xyy.ebike.management.domain.entity;

import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

import java.time.LocalDateTime;

/**
 * @author chenll
 * @description
 * @createTime 2021/11/2 11:43
 */
@EqualsAndHashCode(callSuper = true)
@Data
@Accessors(chain = true)
public class UserEntity extends BaseEntity {

    private static final long serialVersionUID = 1L;

    /**
     * 用户ID
     */
    private Long id;

    /**
     * 用户名称
     */
    private String name;

    /**
     * 用户手机号
     */
    private String email;

    /**
     * 用户手机号
     */
    private String phone;

    /**
     * 职业
     */
    private String profession;

    /**
     * 密码
     */
    private String password;

    /**
     * 密码盐
     */
    private String salt;

    /**
     * 角色状态（1正常 0停用）
     */
    private Boolean status;

    /**
     * 设备授权（0否 1是）
     */
    private Boolean izDevice;

    /**
     * 用户标识
     */
    private String pin;

    /**
     * 备注
     */
    private String remark;

    /**
     * 角色
     */
    private Long[] roleIds;

    private Long roleId;


    /**
     * 角色名称
     */
    private String roleName;

    /**
     * 代理商名称
     */
    private String tenantName;

    private Long serviceId;

    /**
     * 是否管理员
     */
    private Boolean izRoot;

    private LocalDateTime lastLogin;

    private String subTenantId;

}
