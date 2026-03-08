package com.xyy.ebike.management.app.impl;

import com.xyy.common.utils.ConvertorHelper;
import com.xyy.ebike.management.api.clientobject.HomePageRoleCO;
import com.xyy.ebike.management.api.dto.HomePageRoleCmd;
import com.xyy.ebike.management.api.dto.IdCmd;
import com.xyy.ebike.management.app.HomePageRoleService;
import com.xyy.ebike.management.domain.entity.HomePageRoleEntity;
import com.xyy.ebike.management.domain.gateway.HomePageRoleGateway;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;

/**
 * @author chenll
 * @version 1.0.0
 * @ClassName HomePageRoleServiceImpl.java
 * @Description
 * @createTime 2022年01月13日 18:03:00
 */
@Service
public class HomePageRoleServiceImpl implements HomePageRoleService {
    @Resource
    private HomePageRoleGateway homePageRoleGateway;
    @Override
    public HomePageRoleCO getByRoleId(IdCmd cmd) {
        return ConvertorHelper.copyProperties(homePageRoleGateway.getByRoleId(cmd.getId()), HomePageRoleCO.class);
    }

    @Override
    public void addOrUpdate(HomePageRoleCmd cmd) {
        homePageRoleGateway.addOrUpdate(ConvertorHelper.copyProperties(cmd, HomePageRoleEntity.class));
    }
}
