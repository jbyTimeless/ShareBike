package com.xyy.ebike.management.domain.gateway;

import com.xyy.ebike.management.domain.entity.UserMenuEntity;

import java.util.List;

/**
 * 便捷菜单
 *
 * @author wxd
 * @date 2022-02-21 10:17
 */
public interface UserMenuGateway {
    Boolean save(Long userId, String[] perms,Integer type);

    String[] navigation(Long userId);

    List<UserMenuEntity> userNav(Long userId);
}
