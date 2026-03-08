package com.xyy.ebike.management.domain.entity;

import lombok.Data;

/**
 * @author liu'jia'qing
 * @description TODO
 * @date 2022/12/26 14:45
 */
@Data
public class PersonalizeConfigEntity extends BaseEntity {

    private Long id;

    private Long userId;

    private Long serviceId;

    private String codes;

    private Boolean izDefault;

}
