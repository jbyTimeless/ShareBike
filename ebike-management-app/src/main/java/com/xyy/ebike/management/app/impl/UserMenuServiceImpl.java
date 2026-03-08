package com.xyy.ebike.management.app.impl;

import com.xyy.common.utils.CommandContextHolder;
import com.xyy.ebike.management.api.dto.UserMenuCmd;
import com.xyy.ebike.management.app.UserMenuService;
import com.xyy.ebike.management.common.constant.ManagementMsgCode;
import com.xyy.ebike.management.domain.entity.UserEntity;
import com.xyy.ebike.management.domain.gateway.UserGateway;
import com.xyy.ebike.management.domain.gateway.UserMenuGateway;
import com.xyy.exception.BizException;
import com.xyy.profile.annotation.JProfiler;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;

/**
 * @author wxd
 * @date 2022-02-21 10:16
 */
@Service
public class UserMenuServiceImpl implements UserMenuService {

    @Resource
    private UserMenuGateway userMenuGateway;

    @Resource
    private UserGateway userGateway;

    @Override
    @JProfiler
    public Boolean save(UserMenuCmd cmd) {
        UserEntity user = userGateway.getUserByPin(CommandContextHolder.getPin());
        if (user != null) {
            return userMenuGateway.save(user.getId(), cmd.getPerms(), cmd.getType());
        }
        throw new BizException(ManagementMsgCode.USER_NOT_FOUND);
    }

}
