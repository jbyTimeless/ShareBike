package com.xyy.ebike.management.api.clientobject;

import com.xyy.dto.ClientDTO;
import lombok.Data;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * 商户资产表
 *
 * @author zyg
 * @since 2021-06-19
 */
@Data
public class BusinessAssetsCO {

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
