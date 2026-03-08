package com.xyy.ebike.management.api.clientobject;


import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * @author liu'li'yi
 * @description
 * @date 2021/10/28 14:45
 */
@EqualsAndHashCode(callSuper = true)
@Data
public class RepairConfigCO extends BaseCo {
    /**
     * 报修配置ID
     */
    private Long id;

    /**
     * 故障内容
     */
    private String content;

    private Integer type;

    private Boolean izStop;

    private String carModel;

    /**
     * 是否C端用户保修项目
     */
    private Boolean izClientUserRepair;
}
