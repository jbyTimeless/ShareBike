package com.xyy.ebike.management.infrastructure.gatewayimpl;

import com.xyy.common.utils.JsonUtils;
import com.xyy.ebike.management.common.constant.ManagementRedisKey;
import com.xyy.ebike.management.common.enums.PlatformEnum;
import com.xyy.ebike.management.common.utils.StringUtils;
import com.xyy.ebike.management.domain.entity.UserEntity;
import com.xyy.ebike.management.domain.gateway.LoginDeviceGateway;
import com.xyy.ebike.management.domain.gateway.UserGateway;
import com.xyy.redis.RedisMapper;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.TimeUnit;

/**
 * @author wxd
 * @date 2022-08-10 09:54
 */
@Service
@Slf4j
public class LoginDeviceGatewayImpl implements LoginDeviceGateway {

    @Resource
    private RedisMapper redisMapper;

    @Resource
    private UserGateway userGateway;

    @Override
    public void clean(String pin) {
        try {
            log.info("变更权限踢用户下线 pin={}", pin);
            PlatformEnum[] values = PlatformEnum.values();
            for (PlatformEnum value : values) {
                String key = ManagementRedisKey.LOGIN_DEVICE.format(value.name(), pin);
                this.roleChange(key);
            }
        } catch (Throwable a) {
            log.error("clean login device error {}", pin, a);
        }
    }

    @Override
    public void clean(Long userId) {
        UserEntity user = userGateway.getUserById(userId);
        if (user != null) {
            clean(user.getPin());
        }
    }

    @Override
    public void cleanByRoleId(Long roleId) {
        List<UserEntity> userList = userGateway.listByRoleIds(Arrays.asList(roleId));
        if (!userList.isEmpty()) {
            userList.forEach(user -> {
                clean(user.getId());
            });
        }
    }

    @Override
    public void cleanBatch(List<String> pins) {
        if (pins == null || pins.isEmpty()) {
            return;
        }
        log.info("变更权限踢用户下线 pins={}", JsonUtils.toJson(pins));
        List<String> keys = new ArrayList<>();
        pins.forEach(pin -> {
            PlatformEnum[] values = PlatformEnum.values();
            for (PlatformEnum value : values) {
                keys.add((ManagementRedisKey.LOGIN_DEVICE.format(value.name(), pin)));
            }
        });
        String[] keyString = keys.toArray(new String[0]);
        try {
            for (String key : keyString) {
                this.roleChange(key);
            }
        } catch (Throwable throwable) {
            log.error("clean login device error {}", Arrays.toString(keyString), throwable);
        }
    }

    private void roleChange(String key) {
        if (StringUtils.isEmpty(key)) {
            return;
        }
        try {
            Boolean exists = Optional.ofNullable(redisMapper.exists(key)).orElse(false);
            if (exists) {
                redisMapper.set(key, "role-change", 30L, TimeUnit.DAYS);
                log.info("roleChange key={}", key);
            }
        } catch (Exception e) {
            log.error("roleChange 异常 msg=" + e.getMessage());
        }
    }
}
