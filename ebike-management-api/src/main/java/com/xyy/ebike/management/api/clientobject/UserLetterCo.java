package com.xyy.ebike.management.api.clientobject;

import lombok.Data;

/**
 * @author liu'li'yi
 * @description
 * @date 2022/2/21 14:12
 */
@Data
public class UserLetterCo {

    /**
     * 站内信记录id
     */
    private Long stationLetterRecordId;

    /**
     * 接收人唯一标识
     */
    private String userPin;

    /**
     * 是否已读
     */
    private Boolean izRead;

    /**
     * 租户id
     */
    private String tenantId;

    /**
     * 公司名称
     */
    private String companyName;

    /**
     * 用户名
     */
    private String username;
}
