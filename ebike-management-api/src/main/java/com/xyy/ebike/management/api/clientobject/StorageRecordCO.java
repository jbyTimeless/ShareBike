package com.xyy.ebike.management.api.clientobject;

import lombok.Data;

import java.time.LocalDateTime;

/**
 * @Description 出入库记录信息
 * @Author 余孛
 * @Date 2022/4/27 19:54
 */
@Data
public class StorageRecordCO extends BaseCo{

    /**
     * 主键id
     */
    private Long id;

    /**
     * 配件类型 1-电池
     */
    private Integer componentClassify;

    /**
     * 配件类型名称
     */
    private String componentClassifyName;
    /**
     * 配件名称
     */
    private String componentName;

    /**
     * 出入库类型 1-领用出库 2-归还入库
     */
    private Integer operationType;


    /**
     * 出入库类型 领用出库 归还入库
     */
    private String operationTypeName;

    /**
     * 出入库数量
     */
    private Integer operationNum;

    /**
     * 领用人、归还人
     */
    private String receiver;

    /**
     * 操作时间
     */
    private LocalDateTime operationTime;

    /**
     * 操作人
     */
    private String operator;
    /**
     * 入库、出库人手机号(程序操作人)
     */
    private String operatorPhone;

    /**
     * 领用、归还人手机号（实际选择的人）
     */
    private String receiverPhone;

    /**
     * 有无编码 0-无 1-有
     */
    private Integer existCode;
}
