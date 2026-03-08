package com.xyy.ebike.management.api.query;

import com.xyy.dto.PageQuery;
import lombok.Data;


/**
 * @Description 配件配置、库存列表请求参数
 * @Author 余孛
 * @Date 2022/4/27 16:33
 */
@Data
public class StorageComponentConfigurationQuery extends PageQuery {


    /**
     * 配件名称
     */
    private String componentName;

    /**
     * 品牌
     */
    private String brand;


    /**
     * 启用禁用状态 0-禁用 1-启用
     */
    private Integer isEnable;
}
