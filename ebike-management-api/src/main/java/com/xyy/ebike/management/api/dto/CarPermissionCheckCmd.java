package com.xyy.ebike.management.api.dto;

import com.xyy.dto.Command;
import lombok.Data;
import lombok.ToString;

import javax.validation.constraints.NotNull;

/**
 * Created with IntelliJ IDEA.
 *
 * @Author: Tian Yu
 * @Date: 2022/09/27/11:13
 * @Description: des
 */
@Data
@ToString
public class CarPermissionCheckCmd extends Command {

    @NotNull(message = "车辆号不能为空")
    private String carId;
    @NotNull(message = "服务区不能为空")
    private Long serviceId;
}
