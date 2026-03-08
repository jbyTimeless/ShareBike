package com.xyy.ebike.management.infrastructure.gatewayimpl.database.dataobject;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * @author liu'jia'qing
 * @description
 * @date 2022/8/30 17:16
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("t_tenant_battery_server")
public class TenantBatteryServerDO extends BaseDO{

    private static final long serialVersionUID = 1L;

    /**
     * 自增ID
     */
    @TableId(type = IdType.AUTO)
    private Integer id;


    /**
     * 中天appId
     */
    private String appId;

    /**
     * 中天key
     */
    private String key;

}
