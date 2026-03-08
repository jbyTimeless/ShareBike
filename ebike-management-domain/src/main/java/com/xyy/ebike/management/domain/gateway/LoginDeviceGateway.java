package com.xyy.ebike.management.domain.gateway;

import java.util.List;

/**
 * 登陆信息
 *
 * @author wxd
 * @date 2022-08-10 09:54
 */
public interface LoginDeviceGateway {

    public void clean(String pin);

    public void clean(Long userId);

    public void cleanByRoleId(Long roleId);

    public void cleanBatch(List<String> pins);
}
