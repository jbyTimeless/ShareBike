package com.xyy.ebike.management.api;

import com.xyy.dto.Result;
import com.xyy.ebike.management.api.clientobject.MenuRoleCO;
import com.xyy.ebike.management.api.clientobject.MenuRoleCmd;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

/**
 * 菜单角色
 *
 * @author wxd
 * @date 2021-12-21 09:33
 */
@FeignClient(name = "ebike-management", contextId = "menuRole")
public interface MenuRoleApi {

    /**
     * 获取菜单角色关联关系列表
     *
     * @param cmd
     * @return
     */
    @PostMapping("menu-role/list")
    public Result<List<MenuRoleCO>> list(@RequestBody MenuRoleCmd cmd);
}
