package com.xyy.ebike.management.domain.gateway;

import com.xyy.ebike.management.domain.entity.RepairConfigEntity;
import com.xyy.ebike.management.domain.entity.RepairListEntity;

import java.util.List;

/**
 * @author liu'li'yi
 * @description
 * @date 2021/10/28 14:18
 */
public interface RepairConfigGateway {

    /**
     * 新增保修项
     * @param entity
     * @return
     */
    Integer create(RepairConfigEntity entity);

    /**
     * 更新保修项
     * @param entity
     * @return
     */
    Integer update(RepairConfigEntity entity);

    /**
     * 删除保修项
     * @param id
     * @return
     */
    Integer delete(Long id);

    /**
     * 获取指定 车型 的报修项列表 (不含 中控自动报修项)
     * @return
     */
    List<RepairConfigEntity> getRepairsByModel(String carModel);

    /**
     * 获取租户拥有的每个车型的报修项列表 (不含 中控自动报修项)
     * @return
     */
    List<RepairListEntity> getOwnPerModelRepairs();

    /**
     * 获取租户拥有的每个车型的报修项列表 (含 中控自动报修项)
     * @return
     */
    List<RepairConfigEntity> getAllRepairConfig();
}
