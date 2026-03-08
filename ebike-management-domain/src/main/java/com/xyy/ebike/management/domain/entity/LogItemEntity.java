package com.xyy.ebike.management.domain.entity;

import lombok.Data;
import lombok.experimental.Accessors;

import java.util.List;

/**
 * @author wxd
 * @date 2021-11-30 11:19
 */
@Data
@Accessors(chain = true)
public class LogItemEntity {

    /**
     * 事件类型
     */
    private String eventType;

    /**
     * 事件名称
     */
    private String eventName;


    private Long parentId;

    private Long id;

    private String type;

    private List<LogItemEntity> children;
}
