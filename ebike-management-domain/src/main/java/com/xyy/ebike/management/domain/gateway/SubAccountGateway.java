package com.xyy.ebike.management.domain.gateway;

import com.xyy.ebike.management.domain.entity.SubAccountEntity;

import java.util.List;

/**
 * @author wxd
 * @date 2022-07-22 17:40
 */
public interface SubAccountGateway {

    List<SubAccountEntity> list(String phone);

    void add(SubAccountEntity subAccountEntity);

    SubAccountEntity info(String loginNo);

    List<SubAccountEntity> all();
}
