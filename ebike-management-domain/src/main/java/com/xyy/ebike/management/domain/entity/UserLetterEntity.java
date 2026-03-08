package com.xyy.ebike.management.domain.entity;

import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

/**
 * <p>
 * 站内信模板表
 * </p>
 *
 * @author liu'li'yi
 * @since 2022-02-21
 */
@Data
@Accessors(chain = true)
@EqualsAndHashCode(callSuper = true)
public class UserLetterEntity extends BaseEntity {

    private Long id;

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

    private Integer count;

}
