package com.xyy.ebike.management.domain.gateway;

import com.xyy.ebike.management.domain.entity.ClientUserEntity;

import java.util.List;

/**
 * C端用户
 *
 * @author wxd
 * @date 2021-12-22 14:01
 */
public interface ClientUserGateway {

    List<ClientUserEntity> getByPins(List<String> pins);

    ClientUserEntity getByPhone(String phone);
}
