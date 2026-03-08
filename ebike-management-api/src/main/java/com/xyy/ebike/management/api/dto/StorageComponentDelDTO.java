package com.xyy.ebike.management.api.dto;

import com.xyy.dto.Command;
import com.xyy.ebike.management.api.validation.DeleteGroup;
import lombok.Data;

import javax.validation.constraints.NotNull;

/**
 * @Description 删除配件配置信息请求参数
 * @Author 余孛
 * @Date 2022/5/5 14:04
 */
@Data
public class StorageComponentDelDTO extends Command {

    @NotNull(groups = {DeleteGroup.class})
    private Long id;
}
