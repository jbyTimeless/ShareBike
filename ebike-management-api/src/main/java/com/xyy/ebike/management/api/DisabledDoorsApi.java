package com.xyy.ebike.management.api;

import com.xyy.dto.Result;
import com.xyy.ebike.management.api.co.CabinetDisabledCmd;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;


/**
 * @author JIA BOYAN
 * @date 2025/8/22
 */
@FeignClient(name = "ebike-management-app",contextId = "DisabledDoorsApi")
public interface DisabledDoorsApi {


    /**
     * 控制是否禁用门
     * @param cabinetDisabledCmd
     * @return
     */
    @PostMapping("/mgt/disabledDoors/save")
    Result<String> saveDisabled(@RequestBody CabinetDisabledCmd cabinetDisabledCmd);


}
