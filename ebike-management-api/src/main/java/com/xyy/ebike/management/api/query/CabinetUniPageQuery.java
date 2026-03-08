package com.xyy.ebike.management.api.query;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.xyy.dto.OrderItem;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.List;


@Data
public class CabinetUniPageQuery {

    //换电柜编码
    private String cabinetNo;

    //主板id
    private String mainBoardNo;


    //页码
    private Integer pageNum = 1 ;

    //每页数量
    private Integer pageSize = 10;

    private Integer siteId;
    //柜体是否启用,0=禁用，1=启用
    private Integer cabIsEnable;

    private String cabStatus;

    private String memberOf;

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime startTime = null;

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime endTime = null;

    /**
     * 排序字段
     */
    private List<OrderItem> orders = null;


    private Boolean searchCount = true ;
}
