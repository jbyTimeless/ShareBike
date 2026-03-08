package com.xyy.ebike.management.infrastructure.gatewayimpl.database.mapper;

import com.baomidou.dynamic.datasource.annotation.DS;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.xyy.ebike.management.infrastructure.gatewayimpl.database.dataobject.AccountDO;

/**
 * @author wxd
 * @date 2022-07-22 11:16
 */
@DS("wealth_pay")
public interface AccountMapper extends BaseMapper<AccountDO> {
}