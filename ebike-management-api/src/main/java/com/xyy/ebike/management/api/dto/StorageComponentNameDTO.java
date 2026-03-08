package com.xyy.ebike.management.api.dto;

import com.xyy.dto.Command;
import lombok.Data;

/**
 * @Description 查询所有配件名称请求参数
 * @Author 余孛
 * @Date 2022/4/28 11:38
 */
@Data
public class StorageComponentNameDTO extends Command {

    /**
     * 有无编码 0-无 1-有
     */
    private Integer existCode;

    /**
     * 启用禁用状态 0-禁用 1-启用
     */
    private Integer isEnable;
}
