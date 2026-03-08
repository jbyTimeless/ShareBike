package com.xyy.ebike.management.domain.gateway;

import com.xyy.ebike.management.domain.entity.PersonalizeConfigEntity;
import com.xyy.ebike.management.domain.entity.UserShortcutEntity;

import java.util.List;

/**
 * Created with IntelliJ IDEA.
 *
 * @Author: Tian Yu
 * @Date: 2022/09/19/11:21
 * @Description: des
 */
public interface UserShortcutGateway {

    void addOrUpdate(Long serviceId, Long userId, List<String> codesList,Integer type);

    UserShortcutEntity getOne(Long serviceId, Long userId, Integer type);

    void addOrUpdate(Long serviceId, Long userId, String codes,Integer type);

    PersonalizeConfigEntity getOnePersonalizeConfig(Long serviceId, Long userId, Integer type);
}
