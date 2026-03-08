package com.xyy.ebike.management.domain.query;

import com.xyy.dto.PageQuery;
import lombok.Data;
import lombok.EqualsAndHashCode;


/**
 * @Description 出入库记录信息明细分页查询参数
 * @Author 余孛
 * @Date 2022/5/7 20:45
 */
@EqualsAndHashCode(callSuper = true)
@Data
public class RecordDetailDomainQuery extends PageQuery {

    /**
     * 出入库记录信息的主键id
     */
    private Long recordId;
}
