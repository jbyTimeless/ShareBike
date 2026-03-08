package com.xyy.ebike.management.api.query;

import com.xyy.dto.PageQuery;
import com.xyy.ebike.management.api.validation.QueryGroup;
import lombok.Data;

import javax.validation.constraints.NotNull;

/**
 * @Description 根据出入库信息主键id查询明细请求参数
 * @Author 余孛
 * @Date 2022/4/27 20:15
 */
@Data
public class StorageRecordDetailQuery extends PageQuery {

    /**
     * 出入库记录信息的主键id
     */
    @NotNull(groups = {QueryGroup.class})
    private Long recordId;
}
