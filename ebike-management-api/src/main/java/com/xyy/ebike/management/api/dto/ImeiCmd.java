package com.xyy.ebike.management.api.dto;

import com.xyy.dto.Command;
import lombok.Data;

import javax.validation.constraints.NotBlank;

/**
 * @author liu'jia'qing
 * @description TODO
 * @date 2022/12/1 14:28
 */
@Data
public class ImeiCmd extends Command {

    private String imei;

    private String carId;

}
