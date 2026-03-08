package com.xyy.ebike.management.domain.entity;

import com.alibaba.fastjson.JSONObject;
import com.xyy.dto.ClientDTO;
import com.xyy.dto.Command;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.util.Map;

/**
 * 远程短信实体
 *
 * @author wxd
 * @date 2021-11-02 16:18
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Accessors(chain = true)
public class SmsEntity extends ClientDTO {
    /**
     * 手机号
     */
    private String phone;

    /**
     * 模板编号
     */
    private String templateCode;

    /**
     * 模板参数
     */
    private JSONObject templateParam;

    /**
     * 签名
     */
    private String signName;

    /**
     * 商户名
     */
    private String customerName;

    /**
     * 商户名
     */
    private String customerId;

    /**
     * 短信内容
     */
    private String msg;

    private String type;

    private Map<String,String> params;

    private String secret;

    public SmsEntity(String phone, String templateCode, JSONObject templateParam, String signName, String customerName, String customerId, String msg, String type) {
        this.phone = phone;
        this.templateCode = templateCode;
        this.templateParam = templateParam;
        this.signName = signName;
        this.customerName = customerName;
        this.customerId = customerId;
        this.msg = msg;
        this.type = type;
    }
}
