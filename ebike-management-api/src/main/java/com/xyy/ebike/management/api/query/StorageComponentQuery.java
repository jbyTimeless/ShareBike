package com.xyy.ebike.management.api.query;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.xyy.dto.PageQuery;
import com.xyy.ebike.management.api.validation.QueryGroup;
import lombok.Data;

import javax.validation.constraints.NotBlank;
import java.time.LocalDateTime;

/**
 * @Description 具体配件库存列表请求参数
 * @Author 余孛
 * @Date 2022/4/27 19:03
 */
@Data
public class StorageComponentQuery extends PageQuery {

    /**
     * 配件名称
     */
    @NotBlank(groups = {QueryGroup.class})
    private String componentName;

    /**
     * 电池编号
     */
    private String componentNo;

    /**
     * 批次
     */
    private String batchNo;

    /**
     * 资产位置 1-在库 2-离库
     */
    private Integer stockState;

    /**
     * 入库开始时间条件
     */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime warehousingTimeStart;

    /**
     * 入库结束时间条件
     */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime warehousingTimeEnd;
}
