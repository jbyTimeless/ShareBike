package com.xyy.ebike.management.api.dto;

import com.xyy.dto.Command;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

import javax.validation.constraints.NotNull;

/**
 * 便捷菜单
 *
 * @author wxd
 * @date 2022-02-21 10:12
 */
@Data
@EqualsAndHashCode(callSuper = true)
@Accessors(chain = true)
public class UserMenuCmd extends Command {

    @NotNull
    private String[] perms;

    /**
     * 1 平台端 2 商家端
     */
    @NotNull
    private Integer type;
}
