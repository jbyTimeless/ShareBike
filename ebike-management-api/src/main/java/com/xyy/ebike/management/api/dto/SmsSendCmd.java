package com.xyy.ebike.management.api.dto;

import com.alibaba.fastjson.JSONObject;
import com.xyy.dto.Command;

import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;

/**
 * 发送短信
 *
 * @author wxd
 * @date 2021/11/1 10:22
 */
@EqualsAndHashCode(callSuper = true)
@Data
@Accessors
public class SmsSendCmd extends Command {

    /**
     * 短信模板ID
     */
    @NotEmpty
    private Long id;

    /**
     * 接收人手机号
     */
    @NotEmpty
    private String phone;

    /**
     * 模板参数
     */
    @NotNull
    private JSONObject templateParams;
}
