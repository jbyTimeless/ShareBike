package com.xyy.ebike.management.app;

import com.xyy.ebike.management.api.clientobject.RepairConfigCO;
import com.xyy.ebike.management.api.clientobject.RepairListCO;
import com.xyy.ebike.management.api.dto.ClientUserRepairCmd;
import com.xyy.ebike.management.api.dto.RepairConfigCmd;
import com.xyy.ebike.management.api.query.RepairConfigQuery;

import java.util.List;

/**
 * <p>
 * 报修配置表 服务类
 * </p>
 *
 * @author liu'li'yi
 * @since 2021-10-28
 */
public interface RepairConfigService {

    /**
     * 新增报修项
     * @param cmd
     * @return
     */
    Integer create(RepairConfigCmd cmd);

    /**
     * 更新报修项
     * @param cmd
     * @return
     */
    Integer update(RepairConfigCmd cmd);

    /**
     * 删除报修项
     * @param id
     * @return
     */
    Integer delete(Long id);

    /**
     * 获取报修项列表
     * @return
     */
    List<RepairConfigCO> getRepairsByModel(RepairConfigQuery query);


    List<RepairListCO> getOwnPerModelRepairs();

    List<RepairConfigCO> getAllRepairConfig() ;

    Boolean saveOrUpdateClientUserRepair(ClientUserRepairCmd cmd);
}
