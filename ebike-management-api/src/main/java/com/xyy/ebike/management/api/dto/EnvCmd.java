package com.xyy.ebike.management.api.dto;

import com.xyy.dto.Command;
import lombok.Data;

import javax.validation.constraints.NotEmpty;

/**
 * @Description TODO
 * @Author HU WEI
 * Date 2022/1/26 23:09
 */
@Data
public class EnvCmd extends Command {

    @NotEmpty
    private String key;
}
