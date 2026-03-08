package com.xyy.ebike.management.infrastructure.gatewayimpl.database.dataobject;

import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.time.LocalDateTime;

/**
 * @Description t_management_storage_record实体类
 * @Author 余孛
 * @Date 2022/5/7 13:54
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("t_management_storage_record")
public class StorageRecordDO extends BaseDO {

    /**
     * 记录信息id
     */
    private Long id;

    /**
     * 配件配置信息表的主键id
     */
    private Long storageComponentId;

    /**
     * 配件类型 1-电池
     */
    private Integer componentClassify;
    /**
     * 出入库类型 1-领用出库 2-归还入库
     */
    private Integer operationType;
    /**
     * 操作数量
     */
    private Integer operationNum;

    /**
     * 领用人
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
}
