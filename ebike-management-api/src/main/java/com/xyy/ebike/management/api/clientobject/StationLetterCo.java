package com.xyy.ebike.management.api.clientobject;

import lombok.Data;

/**
 * @author liu'li'yi
 * @description
 * @date 2022/2/18 10:01
 */
@Data
public class StationLetterCo extends BaseCo {

    /**
     * 站内信id
     */
    private Long id;

    /**
     * 消息标题
     */
    private String title;

    /**
     * 消息内容
     */
    private String content;

    /**
     * 1全部客户 2特定客户
     */
    private Integer targetClient;

    private Integer count;
}
