package com.xyy.ebike.management.domain.entity;

import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * @author wxd
 * @date 2022-07-22 16:36
 */
@Data
public class BusinessAssetsEntity {

    private Long id;

    private Long agentId;

    private String businessName;

    private BigDecimal totalAssets;

    private BigDecimal usableMoney;

    private BigDecimal frozenMoney;

    private BigDecimal giveMoney;

    private BigDecimal creditMoney;

    private BigDecimal usableCredit;

    private BigDecimal spendCredit;

    private Integer state;

    private Integer izNeedEntrust;

    private BigDecimal usedCapped;

    private BigDecimal lastYearUsedCapped;

    private BigDecimal usedDeployFeeReduction;

    private BigDecimal warningMoney;

    private Boolean warning;

    private String rate;

    private Long createId;

    private LocalDateTime createTime;
}
