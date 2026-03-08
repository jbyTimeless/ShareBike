package com.xyy.ebike.management.api.query;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.xyy.ebike.management.api.dto.EsOrderByParam;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.List;

@Data
public class EsPageQuery {
    private String indexName;
    private int pageNo;
    private int pageSize;
    private String devId;
    private String batteryStatus;
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime startTime;
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime endTime;
    // 用于 search_after 分页
    private List<Object> searchAfter;
    private List<EsOrderByParam> orders;
}
