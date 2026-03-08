package com.xyy.ebike.management.infrastructure.gatewayimpl.database.dataobject;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * 商户资产表
 *
 * @author zyg
 * @since 2021-06-19
 */
@Data
@TableName("business_assets")
public class BusinessAssetsDO{

    private static final long serialVersionUID = 1L;

    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    @TableField("agentId")
    private Long agentId;

    @TableField("businessName")
    private String businessName;

    @TableField("totalAssets")
    private BigDecimal totalAssets;

    @TableField("usableMoney")
    private BigDecimal usableMoney;

    @TableField("frozenMoney")
    private BigDecimal frozenMoney;

    @TableField("giveMoney")
    private BigDecimal giveMoney;

    @TableField("creditMoney")
    private BigDecimal creditMoney;

    @TableField("usableCredit")
    private BigDecimal usableCredit;

    @TableField("spendCredit")
    private BigDecimal spendCredit;

    @TableField("state")
    private Integer state;

    @TableField("izNeedEntrust")
    private Integer izNeedEntrust;

    @TableField("usedCapped")
    private BigDecimal usedCapped;

    @TableField("lastYearUsedCapped")
    private BigDecimal lastYearUsedCapped;

    @TableField("usedDeployFeeReduction")
    private BigDecimal usedDeployFeeReduction;

    @TableField("warningMoney")
    private BigDecimal warningMoney;

    @TableField("warning")
    private Boolean warning;

    @TableField("rate")
    private String rate = "0.6";

    @TableField(value = "createId", fill = FieldFill.INSERT)
    private Long createId;

    @TableField(value = "createTime", fill = FieldFill.INSERT)
    private LocalDateTime createTime;

    @TableField(value = "operateId", fill = FieldFill.INSERT_UPDATE)
    private Long operateId;

    @TableField(value = "updateTime", fill = FieldFill.INSERT_UPDATE)
    private LocalDateTime updateTime;

    @TableField("deleteUserId")
    private Long deleteUserId;

    @TableField("deleteTime")
    private LocalDateTime deleteTime;

    @TableLogic
    @TableField("deleted")
    private Integer deleted;

    @TableField("version")
    private Integer version;

}
