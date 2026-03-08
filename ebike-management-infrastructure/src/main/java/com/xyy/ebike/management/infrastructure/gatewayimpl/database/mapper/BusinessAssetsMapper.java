package com.xyy.ebike.management.infrastructure.gatewayimpl.database.mapper;

import com.baomidou.dynamic.datasource.annotation.DS;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.xyy.ebike.management.infrastructure.gatewayimpl.database.dataobject.BusinessAssetsDO;

/**
 * @author wxd
 * @date 2022-07-22 11:16
 */
@DS("wealth_business")
public interface BusinessAssetsMapper extends BaseMapper<BusinessAssetsDO> {
}