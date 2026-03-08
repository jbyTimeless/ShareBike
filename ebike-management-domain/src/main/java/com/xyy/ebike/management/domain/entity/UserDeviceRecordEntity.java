package com.xyy.ebike.management.domain.entity;

import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

/**
 * <p>
 * 用户登录设备记录
 * </p>
 *
 * @author chenll
 * @since 2021-11-05
 */
@Data
@EqualsAndHashCode(callSuper = true)
@Accessors(chain = true)
public class UserDeviceRecordEntity extends BaseEntity {

    private static final long serialVersionUID = 1L;

    /**
     * 记录ID
     */
    private Long id;

    /**
     * 用户手机号
     */
    private String phone;

    /**
     * 用户ID
     */
    private Long userId;

    /**
     * 设备码
     */
    private String code;

    /**
     * 设备名称
     */
    private String name;

    /**
     * 设备类型
     */
    private Integer type;

    /**
     * 登录结果(0成功；1失败)
     */
    private Integer loginResult;

    /**
     * 登录地址
     */
    private String loginAddress;

}
