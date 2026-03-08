package com.xyy.ebike.management.api.clientobject;

import lombok.Data;

import java.time.LocalDateTime;

/**
 * @author liu'jia'qing
 * @description TODO
 * @date 2022/4/18 13:41
 */
@Data
public class CarTagTypeCo {

    private Integer id;

    private Long serviceId;

    private Integer typeId;

    private String name;

    private Integer sort;

    private Boolean izEnable;

    private Boolean izDel;

    private String updatedName;

    private String updatedPin;

    private LocalDateTime updatedAt;
}
