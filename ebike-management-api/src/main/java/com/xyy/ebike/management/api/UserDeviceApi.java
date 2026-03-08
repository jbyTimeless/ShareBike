package com.xyy.ebike.management.api;

import com.xyy.dto.Result;
import com.xyy.ebike.management.api.clientobject.UserDeviceCO;
import com.xyy.ebike.management.api.dto.UserDeviceAuthorizeCmd;
import com.xyy.ebike.management.api.dto.UserDeviceCmd;
import com.xyy.ebike.management.api.validation.DeleteGroup;
import com.xyy.ebike.management.api.validation.QueryGroup;
import com.xyy.ebike.management.api.validation.UpdateGroup;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

/**
 * @author chenll
 * @version 1.0.0
 * @ClassName UserDeviceApi.java
 * @Description
 * @createTime 2021年11月05日 09:28:00
 */
@FeignClient(name = "ebike-management", contextId = "userDevice")
public interface UserDeviceApi {

    /**
     * 根据用户ID查询绑定设备
     *
     * @param cmd 用户ID
     * @return 设备信息
     */
    @PostMapping("user-device/getByUserId")
    Result<List<UserDeviceCO>> getByUserId(@RequestBody @Validated(QueryGroup.class) UserDeviceCmd cmd);

    /**
     * 授权登录设备
     *
     * @param cmd
     * @return
     */
    @PostMapping("user-device/authorize")
    Result<Integer> authorize(@RequestBody @Validated UserDeviceAuthorizeCmd cmd);

    /**
     * 更新信息
     *
     * @param cmd
     * @return
     */
    @PostMapping("user-device/update")
    Result<Integer> update(@RequestBody @Validated(UpdateGroup.class) UserDeviceCmd cmd);

    /**
     * 删除授权设备
     *
     * @param cmd
     * @return
     */
    @PostMapping("user-device/del")
    Result<Boolean> delete(@RequestBody @Validated(DeleteGroup.class) UserDeviceCmd cmd);

}
