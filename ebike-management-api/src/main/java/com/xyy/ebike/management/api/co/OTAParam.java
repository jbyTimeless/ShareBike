package com.xyy.ebike.management.api.co;


import lombok.Data;

/**
 * @author JIA BOYAN
 * @date 2025/7/24
 * OTA升级
 */
@Data
public class OTAParam {
    private String url;

    private String md5;

    private String module;

    private String number;
}
