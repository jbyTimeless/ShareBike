package com.xyy.ebike.management.infrastructure.gatewayimpl.database.dataobject;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * <p>
 * 站内信模板表
 * </p>
 *
 * @author liu'li'yi
 * @since 2022-02-21
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("t_management_user_letter")
public class UserLetterDO extends BaseDO {

    private static final long serialVersionUID = 1L;

    /**
     * id
     */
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

    @TableField(exist = false)
    private Integer count;
}
