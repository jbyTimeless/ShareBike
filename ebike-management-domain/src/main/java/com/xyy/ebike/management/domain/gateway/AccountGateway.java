package com.xyy.ebike.management.domain.gateway;

import com.xyy.ebike.management.domain.entity.AccountEntity;

import java.util.List;

/**
 * @author wxd
 * @date 2022-07-22 17:40
 */
public interface AccountGateway {
    AccountEntity info(AccountEntity accountEntity);

    AccountEntity getMasterAccount(String phone);

    AccountEntity getAccountByPhone(String phone);

    List<AccountEntity> list(AccountEntity entity);

    List<AccountEntity> all();

}
