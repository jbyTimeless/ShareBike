package com.xyy.ebike.management.api;

import com.xyy.dto.Result;
import com.xyy.ebike.management.api.clientobject.ServiceRoleCO;
import com.xyy.ebike.management.api.dto.IdsCmd;
import com.xyy.ebike.management.api.dto.ServiceRoleCmd;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

/**
 * @author liu'li'yi
 * @description
 * @date 2023/04/18 14:15
 */
@FeignClient(name = "ebike-management", contextId = "serviceRole")
public interface ServiceRoleApi {

    @PostMapping("serviceRole/batchSave")
    Result<Boolean> batchSave(@RequestBody @Validated ServiceRoleCmd cmd);


    @PostMapping("serviceRole/getServiceIdsByRole")
    Result<ServiceRoleCO> getServiceIdsByRole(@RequestBody @Validated IdsCmd cmd);

}
