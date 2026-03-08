package com.xyy.ebike.management.infrastructure.gatewayimpl.database.dataobject;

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
@TableName("t_management_station_letter_record")
public class StationLetterRecordDO extends BaseDO {

    private static final long serialVersionUID = 1L;

    /**
     * 站内信记录id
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
    private Integer targeClient;


}
