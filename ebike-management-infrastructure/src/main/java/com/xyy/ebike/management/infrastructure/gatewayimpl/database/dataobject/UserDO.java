package com.xyy.ebike.management.infrastructure.gatewayimpl.database.dataobject;

import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.time.LocalDateTime;

/**
 * <p>
 * 用户信息表
 * </p>
 *
 * @author liu'li'yi
 * @since 2021-11-01
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("t_management_user")
public class UserDO extends BaseDO2 {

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
    private String phone;

    /**
     * 用户手机号
     */
    private String email;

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

    private LocalDateTime lastLogin;

    private Long roleId;

    private String tenantId;

}
