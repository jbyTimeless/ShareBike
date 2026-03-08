package com.xyy.ebike.management.api;

import com.xyy.dto.Result;
import com.xyy.ebike.management.api.clientobject.BusinessAssetsCO;
import com.xyy.ebike.management.api.dto.BaseCmd;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

/**
 * @author wxd
 * @date 2022-07-22 16:26
 */
@FeignClient(name = "ebike-management", contextId = "business-assets")
public interface BusinessAssetsApi {

    @PostMapping("business-assets/info")
    Result<BusinessAssetsCO> info(@RequestBody BaseCmd baseCmd);
}
