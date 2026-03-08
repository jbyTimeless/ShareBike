package com.xyy.ebike.management.domain.gateway;

import com.xyy.dto.PageDTO;

import com.xyy.ebike.management.api.dto.BatteryQueryParams;
import com.xyy.ebike.management.api.dataobject.DeviceBatteryDO;
import com.xyy.ebike.management.domain.entity.StorageBatteryEntity;
import com.xyy.ebike.management.domain.entity.TenantBatteryServerEntity;
import com.xyy.ebike.management.domain.entity.ZtBatteryInfoDataEntity;

import java.util.List;

/**
 * @author liu'jia'qing
 * @description TODO
 * @date 2022/8/30 17:14
 */
public interface BatteryGateway {

    List<TenantBatteryServerEntity> getAllConfig();

    void ztBatterySubscribe(List<TenantBatteryServerEntity> listConfig);

    void setZtBatteryInfoAll(List<ZtBatteryInfoDataEntity> list);

    ZtBatteryInfoDataEntity getZtBatteryInfoBySn(String sn);

    StorageBatteryEntity getInfoBySn(String sn);

    PageDTO<DeviceBatteryDO> queryBatteryList(BatteryQueryParams queryParams);


}
