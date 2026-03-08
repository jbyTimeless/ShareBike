package com.xyy.ebike.management.domain.entity;

import lombok.Data;
import lombok.EqualsAndHashCode;

import java.time.LocalDateTime;
import java.util.List;

/**
 * <p>
 * 站内信模板表
 * </p>
 *
 * @author liu'li'yi
 * @since 2022-02-18
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class StationLetterEntity extends BaseEntity {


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

    /**
     * 编辑人员
     */
    private String updateName;

    /**
     * 开始时间
     */
    private LocalDateTime startTime;

    /**
     * 结束时间
     */
    private LocalDateTime endTime;

    private List<String> userPins;

    private Integer count;
}
