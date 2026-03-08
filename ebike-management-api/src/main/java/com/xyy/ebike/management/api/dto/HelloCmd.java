package com.xyy.ebike.management.api.dto;

import com.xyy.dto.Command;
import lombok.Data;

import javax.validation.constraints.NotEmpty;

/**
 * @Description TODO
 * @Author HU WEI
 * Date 2021/10/20 1:21 下午
 */
@Data
public class HelloCmd extends Command {

    @NotEmpty
    private String name;
}
