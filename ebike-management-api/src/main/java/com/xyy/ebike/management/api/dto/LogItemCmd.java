package com.xyy.ebike.management.api.dto;

import com.xyy.dto.Command;
import lombok.Data;

import javax.validation.constraints.NotBlank;

/**
 * @author liu'li'yi
 * @description
 * @date 2021/11/1 17:38
 */
@Data
public class LogItemCmd extends Command {

    @NotBlank
    private String type;
}
