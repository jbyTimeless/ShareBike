package com.xyy.ebike.management.api;

import com.xyy.dto.Result;
import com.xyy.ebike.management.api.clientobject.MenuCO;
import com.xyy.ebike.management.api.dto.IdCmd;
import com.xyy.ebike.management.api.dto.MenuCmd;
import com.xyy.ebike.management.api.dto.UserCmd;
import com.xyy.ebike.management.api.query.MenuQuery;
import com.xyy.ebike.management.api.validation.CreateGroup;
import com.xyy.ebike.management.api.validation.DeleteGroup;
import com.xyy.ebike.management.api.validation.UpdateGroup;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

/**
 * @author liu'li'yi
 * @description
 * @date 2021/11/3 19:36
 */
@FeignClient(name = "ebike-management", contextId = "menu")
public interface MenuApi {

    @PostMapping("menu/add")
    Result<Integer> create(@RequestBody @Validated(CreateGroup.class) MenuCmd cmd);

    @PostMapping("menu/update")
    Result<Integer> update(@RequestBody @Validated(UpdateGroup.class) MenuCmd cmd);

    @PostMapping("menu/del")
    Result<Integer> delete(@RequestBody @Validated(DeleteGroup.class) MenuCmd cmd);

    @PostMapping("menu/getMenuTree")
    Result<List<MenuCO>> getMenuTree(@RequestBody MenuQuery query);

    @PostMapping("menu/getMenuTreeByRoleId")
    Result<List<MenuCO>> getMenuTreeByRoleId(@RequestBody IdCmd cmd);

    @PostMapping("menu/list")
    Result<List<MenuCO>> list(@RequestBody MenuCmd cmd);

    @PostMapping("menu/all")
    Result<List<MenuCO>> all(@RequestBody MenuCmd cmd);

    @PostMapping("menu/getMenuByPin")
    Result<List<MenuCO>> getMenuByPin(@RequestBody UserCmd cmd);
}
