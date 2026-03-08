package com.xyy.ebike.management.domain.entity;

import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

/**
 * @Description TODO
 * @Author HU WEI
 * Date 2021/12/4 22:30
 */
@Data
@EqualsAndHashCode(callSuper = true)
@Accessors(chain = true)
public class TenantThirdAuthEntity extends BaseEntity {

    private static final long serialVersionUID = 1L;

    private Long id;

    private String appId;

    private String appSecret;

    private Integer thirdType;
}
