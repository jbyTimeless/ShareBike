package com.xyy.ebike.management.domain.entity;

import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * <p>
 * 字典数据表
 * </p>
 *
 * @author liu'li'yi
 * @since 2021-10-26
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class DictDataEntity extends BaseEntity {

    private static final long serialVersionUID = 1L;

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
