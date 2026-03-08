package com.xyy.ebike.management.api.query;

import com.xyy.dto.PageQuery;
import lombok.Data;

/**
 * @description: TODO
 * @author JIA BOYAN
 * @date 2025年6月25日
 */
@Data
public class BatteryPageQuery extends PageQuery {

    private String devId;

    //TODO 查询属性状态
}
