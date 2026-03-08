package com.xyy.ebike.management.controller;

import com.xyy.common.utils.ApplicationContextHelper;
import com.xyy.common.utils.ResultHelper;
import com.xyy.dto.Result;
import com.xyy.ebike.management.api.dto.EnvCmd;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

/**
 * @Description TODO
 * @Author HU WEI
 * Date 2022/1/26 23:08
 */
@RestController
public class EnvController {

    @PostMapping("/env")
    public Result<String> env(@RequestBody @Validated EnvCmd cmd){
        String value = ApplicationContextHelper.getEnvironment().getProperty(cmd.getKey());
        return ResultHelper.success(value);
    }
}
