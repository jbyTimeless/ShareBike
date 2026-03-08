package com.xyy.ebike.management.api;

import com.xyy.dto.Result;
import com.xyy.ebike.management.api.dto.GaodeMapCmd;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

/**
 * @author chenll
 * @version 1.0.0
 * @ClassName GaodeMapApi.java
 * @Description
 * @createTime 2021年12月30日 13:54:00
 */
@FeignClient(name = "ebike-management", contextId = "gaodeMap")
public interface GaodeMapApi {

    @PostMapping("/gaode/map/getAddressByLocation")
    Result<GaodeMapCmd> getAddressByLocation(@RequestBody GaodeMapCmd cmd);

    @PostMapping("/gaode/map/getLocationByAddress")
    Result<GaodeMapCmd> getLocationByAddress(@RequestBody GaodeMapCmd cmd);
}
