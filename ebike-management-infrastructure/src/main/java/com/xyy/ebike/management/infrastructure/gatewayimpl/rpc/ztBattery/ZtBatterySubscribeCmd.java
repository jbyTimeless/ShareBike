package com.xyy.ebike.management.infrastructure.gatewayimpl.rpc.ztBattery;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;
import lombok.ToString;
import lombok.experimental.Accessors;

/**
 * @author liu'jia'qing
 * @description TODO
 * @date 2022/8/31 14:34
 */
@Data
@Accessors(chain = true)
@ToString
public class ZtBatterySubscribeCmd {

    private String appid;

    private String uid;

    @JsonProperty("nonce_str")
    private String nonceStr;

    private String sign;

    private String notifyurl;

    private String time;
}











