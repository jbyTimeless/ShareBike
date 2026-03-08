package com.xyy.ebike.management.api.dto;

import cn.afterturn.easypoi.excel.annotation.Excel;
import com.xyy.dto.Command;
import lombok.Data;
import lombok.EqualsAndHashCode;

import javax.validation.constraints.Max;
import javax.validation.constraints.Min;
import javax.validation.constraints.NotBlank;

/**
 * 车辆上架校验入参
 *
 * @author wxd
 * @date 2022年6月20日16:17:24
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class CarInfoCheckCmd extends Command {

    /**
     * 车辆编号
     */
    @NotBlank
    private String carId;

}