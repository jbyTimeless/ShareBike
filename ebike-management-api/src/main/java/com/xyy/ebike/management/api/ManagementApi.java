package com.xyy.ebike.management.api;

import com.xyy.dto.Result;
import com.xyy.ebike.management.api.dto.HelloCmd;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

/**
 * @Description
 * @Author HU WEI
 * Date 2021/10/20 1:19 下午
 */
public interface ManagementApi {

    @PostMapping("/ebike/management/hello")
    Result<String> hello(@RequestBody HelloCmd helloCmd);
}



