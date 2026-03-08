package com.xyy.ebike.management.api.query;

import com.xyy.dto.PageQuery;
import lombok.Data;

/**
 * @Description 根据配件编号查询配件
 * @Author 余孛
 * @Date 2022/4/27 20:58
 */
@Data
public class StorageComponentNoQuery extends PageQuery {

    /**
     * 配件编号
     */
    private String componentNo;

    /**
     * 出入库类型 1-领用出库 2-归还入库
     */
    private Integer operationType;

}
