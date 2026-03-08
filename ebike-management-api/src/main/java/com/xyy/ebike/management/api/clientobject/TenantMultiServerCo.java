package com.xyy.ebike.management.api.clientobject;

import lombok.Data;
import lombok.EqualsAndHashCode;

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
public class TenantMultiServerCo extends BaseCo {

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
