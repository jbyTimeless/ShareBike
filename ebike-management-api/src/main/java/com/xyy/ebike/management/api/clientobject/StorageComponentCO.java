package com.xyy.ebike.management.api.clientobject;

import lombok.Data;

import java.time.LocalDateTime;

/**
 * @Description 配件库存
 * @Author 余孛
 * @Date 2022/4/27 17:50
 */
@Data
public class StorageComponentCO extends BaseCo{


    /**
     * 配件主键id
     */
    private Long id;

    /**
     * 配件编号
     */
    private String componentNo;

    /**
     * 批次号
     */
    private String batchNo;

    /**
     * 健康状态 0-正常 1-建议维修 2-建议报废
     */
    private Integer healthState;


    /**
     * 健康状态 正常 建议维修建议报废
     */
    private String healthStateName;

    /**
     * 资产位置 1-在库 2-离库
     */
    private Integer stockState;


    /**
     * 资产位置 在库 离库
     */
    private String stockStateName;

    /**
     * 循环次数
     */
    private Integer cycleTimes;


    /**
     * 入库时间
     */
    private LocalDateTime warehousingTime;

    /**
     * 分类 用于给前端区分二维码
     */
    private String componentClassifyEnglish;

    private Long fenceId;

    /**
     * 站点信息 站点名称+站点
     */
    private String fenceInfo;
}
