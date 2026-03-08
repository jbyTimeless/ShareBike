package com.xyy.ebike.management.api.query;

import com.xyy.dto.PageQuery;
import lombok.Data;

/**
 * @author liu'li'yi
 * @description
 * @date 2021/12/8 14:44
 */
@Data
public class DeviceUpgradeRecordPageQuery extends PageQuery {

    /**
     * 任务id
     */
    private Long ConfigId;
}
