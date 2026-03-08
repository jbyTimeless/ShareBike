package com.xyy.ebike.management.api.authorization;

import lombok.Data;

import java.util.Collection;
import java.util.Set;

/**
 * @Description 权限用户
 * @Author HU WEI
 * Date 2021/10/28 2:08 下午
 */
@Data
public class EbikeUserDetails {

    private String username;
    private String password;
    private String phone;
    private String grantType;
    /**
     * 权限列表
     */
    private Set<String> permissions;

    /**
     * 角色列表
     */
    Collection<String> authorities;

}
