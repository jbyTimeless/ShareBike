package com.xyy.ebike.management.domain.entity;

import com.alibaba.fastjson.JSONObject;
import lombok.Data;


/**
 * 发送短信
 *
 * @author wxd
 * @date 2021/11/1 10:22
 */
@Data
public class SmsSendEntity extends BaseEntity {

    /**
     * 短信模板ID
     */
    private Long id;

    /**
     * 接收人手机号
     */
    private String phone;

    private JSONObject templateParams;
}
