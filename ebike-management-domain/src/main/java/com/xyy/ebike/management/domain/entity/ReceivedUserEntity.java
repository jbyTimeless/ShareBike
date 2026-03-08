package com.xyy.ebike.management.domain.entity;

import com.alibaba.fastjson.JSONObject;
import lombok.Data;

import java.util.Map;

/**
 * @author liu'li'yi
 * @description
 * @date 2021/11/18 13:57
 */
@Data
public class ReceivedUserEntity {

    /**
     * 接收人pin
     */
    private String receivePin;

    /**
     * 接收人电话
     */
    private String phone;

    /**
     * 模板参数
     */
    private JSONObject templateParams;

    /**
     * 消息推送额外字段
     */
    private Map<String,String> extraObj;

    /**
     * 应用类型 1用户端  2商家端
     */
    private Integer appType;
}
