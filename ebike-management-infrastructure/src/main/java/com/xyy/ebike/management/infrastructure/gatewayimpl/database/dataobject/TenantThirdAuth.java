package com.xyy.ebike.management.infrastructure.gatewayimpl.database.dataobject;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

/**
 * @Description TODO
 * @Author HU WEI
 * Date 2021/12/4 22:30
 */
@Data
@TableName("t_tenant_third_auth")
public class TenantThirdAuth extends BaseDO{

    private static final long serialVersionUID = 1L;

    @TableId(value = "id", type = IdType.ASSIGN_ID)
    private Long id;

    private String appId;

    private String appSecret;

    private Integer thirdType;
}
