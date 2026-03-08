package com.xyy.ebike.management.domain.query;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.xyy.dto.PageQuery;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.time.LocalDateTime;

/**
 * @Description 出入库记录分页查询参数
 * @Author 余孛
 * @Date 2022/5/7 19:48
 */
@EqualsAndHashCode(callSuper = true)
@Data
public class RecordDomainQuery extends PageQuery {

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
