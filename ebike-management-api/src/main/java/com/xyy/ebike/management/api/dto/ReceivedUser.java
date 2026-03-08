package com.xyy.ebike.management.api.dto;

import com.alibaba.fastjson.JSONObject;


import lombok.Data;

import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;
import java.util.Map;

/**
 * @author liu'li'yi
 * @description
 * @date 2021/11/18 13:57
 */
@Data
public class ReceivedUser {

    /**
     * 接收人pin
     */
    @NotEmpty
    private String receivePin;

    /**
     * 接收人电话
     */
    @NotEmpty
    private String phone;

    /**
     * 模板参数
     */
    @NotEmpty
    private JSONObject templateParams;

    /**
     * 消息推送额外字段
     */
    private Map<String,String> extraObj;

    /**
     * 应用类型 1用户端  2商家端
     */
    @NotNull
    private Integer appType;
}
