package com.xyy.ebike.management.api.dto;

import com.xyy.dto.Command;
import com.xyy.ebike.management.api.validation.QueryGroup;
import lombok.Data;

import javax.validation.constraints.NotBlank;

/**
 * @Description 查询库存量、归还量请求参数
 * @Author 余孛
 * @Date 2022/5/12 14:28
 */
@Data
public class StorageQuantityDTO extends Command {

    /**
     * 配件名称
     */
    @NotBlank(groups = {QueryGroup.class})
    private String componentName;
}
