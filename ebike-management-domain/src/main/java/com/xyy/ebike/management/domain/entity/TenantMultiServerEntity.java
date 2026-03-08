package com.xyy.ebike.management.domain.entity;

import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

/**
 * <p>
 * 租户中台服务绑定关系
 * </p>
 *
 * @author liu'li'yi
 * @since 2022-03-15
 */
@Data
@EqualsAndHashCode(callSuper = true)
@Accessors(chain = true)
public class TenantMultiServerEntity extends BaseEntity {

    private static final long serialVersionUID = 1L;

    /**
     * 自增ID
     */
    private Long id;

    /**
     * 中台id
     */
    private String customerId;

    /**
     * 中台 appSecret
     */
    private String multiServerApiSecret;

    /**
     * 中台 appKey
     */
    private String multiServerApiKey;


}
