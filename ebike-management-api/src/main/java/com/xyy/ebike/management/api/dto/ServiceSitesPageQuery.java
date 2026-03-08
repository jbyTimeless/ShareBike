package com.xyy.ebike.management.api.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.xyy.dto.OrderItem;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.List;

@Data
public class ServiceSitesPageQuery {

    /** 页码，默认1 **/
    private Integer pageNum = 1;

    /** 每页数量，默认10 **/
    private Integer pageSize = 10;

    /** 站点名称模糊查询，可选 **/
    private String siteName;

    /** 站点类型ID，可选 **/
    private Integer siteType;

    /** 营业状态，可选 **/
    private Integer openingStatus;

    /** 是否已删除，可选，0未删除，1已删除 **/
    private Integer isDeleted;

    /** 查询开始时间，可选 **/
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime startTime;

    /** 查询结束时间，可选 **/
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime endTime;

    /** 时间范围类型 1=创建时间，2=更新时间 3=投放时间 可选 **/
    private Integer timeType = 2;

    /** 排序字段列表，可选 **/
    private List<OrderItem> orders;

    /** 是否统计总数，默认true **/
    private Boolean searchCount = true;

}
