package com.xyy.ebike.management.api.clientobject;

import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * @author liu'li'yi
 * @description
 * @date 2021/10/27 20:03
 */
@EqualsAndHashCode(callSuper = true)
@Data
public class DictDataCO extends BaseCo {
    /**
     * 字典数据ID
     */
    private Long id;

    /**
     * 字典排序
     */
    private Integer sort;

    /**
     * 字典标签
     */
    private String label;

    /**
     * 字典键值
     */
    private Integer value;

    /**
     * 字典类型
     */
    private String type;

    /**
     * 状态（1正常 0停用）
     */
    private Boolean status;

    /**
     * 备注
     */
    private String remark;
}
