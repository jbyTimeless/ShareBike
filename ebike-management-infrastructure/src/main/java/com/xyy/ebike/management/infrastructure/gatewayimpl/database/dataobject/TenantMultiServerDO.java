package com.xyy.ebike.management.infrastructure.gatewayimpl.database.dataobject;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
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
@TableName("t_tenant_multi_server")
public class TenantMultiServerDO extends BaseDO{

    private static final long serialVersionUID = 1L;

    /**
     * 自增ID
     */
    @TableId(value = "id", type = IdType.AUTO)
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
