package com.xyy.ebike.management.controller;

import com.xyy.common.utils.ResultHelper;
import com.xyy.dto.Result;
import com.xyy.ebike.management.api.ManagementApi;
import com.xyy.ebike.management.api.dto.HelloCmd;
import com.xyy.profile.annotation.JProfiler;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.cloud.context.config.annotation.RefreshScope;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.RestController;

/**
 * @Description TODO
 * @Author HU WEI
 * Date 2021/10/20 1:50 下午
 */
@RefreshScope
@RestController
public class ManagementController implements ManagementApi {

    @Value("${server.port}")
    private Integer port;


    @Value("${ebike.management.dynamicVal:-1}")
    private Integer dynamicVal;

    @JProfiler
    @Override
    public Result<String> hello(@Validated HelloCmd helloCmd) {

        StringBuilder str = new StringBuilder();
        str.append("name=").append(helloCmd.getName()).append(" ");
        str.append("port=").append(port).append(" ");
        str.append("dynamicVal=").append(dynamicVal).append(" ");

        return ResultHelper.success(str.toString());
    }
}
