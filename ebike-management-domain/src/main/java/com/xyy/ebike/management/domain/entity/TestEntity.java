package com.xyy.ebike.management.domain.entity;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * @Description TODO
 * @Author HU WEI
 * Date 2021/10/23 5:23 下午
 */
@Data
public class TestEntity {
    private Long id;
    private String name;
    private String tenantId;

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss",timezone="GMT+8")
    private LocalDateTime createdAt;
    private String createdPin;
    private LocalDateTime updatedAt;
    private String updatedPin;
    private Integer version;
    private Boolean izDel;
}
