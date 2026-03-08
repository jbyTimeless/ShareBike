package com.xyy.ebike.management.api.query;

import com.xyy.dto.PageQuery;
import lombok.Data;

/**
 * 下载任务
 *
 * @author wxd
 * @date 2021年11月1日19:36:59
 */
@Data
public class BillRecordPageQuery extends PageQuery {

    private static final long serialVersionUID = 1L;

    /**
     * 文件类型
     */
    private Integer fileType;

    private Long serviceId;

}