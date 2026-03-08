package com.xyy.ebike.management.infrastructure.gatewayimpl.database.dataobject;

import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

/**
 * @Description TODO
 * @Author HU WEI
 * Date 2021/12/4 22:30
 */
@Data
@TableName("t_tenant_car_package")
public class TenantCarPackageDO extends BaseDO {

    private static final long serialVersionUID = 1L;

    private Long id;

    /**
     * 车辆套餐ID
     */
    private Long carPackageId;

}
