package com.xyy.ebike.management.api.dto;

import com.xyy.dto.Command;


import lombok.Data;

import javax.validation.constraints.NotBlank;

/**
 * 车辆信息表
 *
 * @author wxd
 * @date 2021-10-29
 */
@Data
public class CarInfoExportCmd extends Command {

    @NotBlank
    private String time;

}