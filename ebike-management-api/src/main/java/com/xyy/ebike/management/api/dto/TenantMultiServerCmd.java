package com.xyy.ebike.management.api.dto;

import com.xyy.dto.Command;
import lombok.Data;
import lombok.EqualsAndHashCode;

import javax.validation.constraints.NotBlank;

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
public class TenantMultiServerCmd extends Command {

    /**
     * 租户ID
     */
    @NotBlank
    private String tenantId;

    /**
     * 中台id
     */
    @NotBlank
    private String customerId;

    /**
     * 中台 appSecret
     */
    @NotBlank
    private String multiServerApiSecret;

    /**
     * 中台 appKey
     */
    @NotBlank
    private String multiServerApiKey;


}
