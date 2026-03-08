package com.xyy.ebike.management.api.vo;

import com.baomidou.mybatisplus.annotation.TableField;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
public class EsSocHistoryVo {
    private BigDecimal soc;

    /**
     * 电源温度，单位：℃
     */
    private BigDecimal powerTemperature;

    /**
     * 电芯温度，单位：℃
     */
    private BigDecimal cellTemperature;

    /**
     * 环境温度，单位：℃
     */
    private BigDecimal ambientTemperature;

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime updateTime;
}
