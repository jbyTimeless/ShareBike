package com.xyy.ebike.management.infrastructure.gatewayimpl.database.dataobject;

import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * <p>
 * 报修配置表
 * </p>
 *
 * @author liu'li'yi
 * @since 2021-10-28
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("t_management_client_user_repair")
public class ClientUserRepairDO extends BaseDO {

    private static final long serialVersionUID = 1L;

    /**
     * 报修配置ID
     */
    private Long id;

    /**
     * 车辆型号
     */
    private String carModel;

    /**
     * 故障内容
     */
    private String repairIds;

}
