package com.xyy.ebike.management.api.clientobject;


import lombok.Data;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * 输出对象公共字段
 *
 * @author wxd
 * @date 2021年10月28日10:04:43
 */
@Data
public class BaseCo implements Serializable {

    /**
     * 租户ID
     */
    private String tenantId;

    /**
     * 创建用户PIN
     */
    private String createdPin;
    /**
     * 创建时间
     */
    private LocalDateTime createdAt;

    /**
     * 更新用户PIN
     */
    private String updatedPin;

    /**
     * 更新时间
     */
    private LocalDateTime updatedAt;

    /**
     * 版本号
     */
    private Integer version;

    /**
     * 删除标记
     */
    private Boolean izDel;
}
