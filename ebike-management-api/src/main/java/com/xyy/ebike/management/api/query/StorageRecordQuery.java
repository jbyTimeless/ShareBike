package com.xyy.ebike.management.api.query;


import com.fasterxml.jackson.annotation.JsonFormat;
import com.xyy.dto.PageQuery;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * @Description 出入库记录列表请求参数
 * @Author 余孛
 * @Date 2022/4/27 19:46
 */
@Data
public class StorageRecordQuery extends PageQuery {

    /**
     * 配件名称
     */
    private String componentName;


    /**
     * 出入库类型 1-领用出库 2-归还入库
     */
    private Integer operationType;

    /**
     * 操作时间开始条件
     */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime startOperationTime;

    /**
     * 操作时间结束条件
     */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime endOperationTime;

    /**
     * 关键字查询
     */
    private String keyWord;
}
