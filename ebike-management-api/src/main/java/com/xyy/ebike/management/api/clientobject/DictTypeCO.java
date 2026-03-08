package com.xyy.ebike.management.api.clientobject;

import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * @author liu'li'yi
 * @description
 * @date 2021/10/26 17:13
 */
@EqualsAndHashCode(callSuper = true)
@Data
public class DictTypeCO extends BaseCo {
    /**
     * 字典ID
     */
    private Long id;

    /**
     * 字典名称
     */
    private String name;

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
