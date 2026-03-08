package com.xyy.ebike.management.infrastructure.gatewayimpl.database.dataobject;

import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * @Description t_management_storage_batch实体类
 * @Author 余孛
 * @Date 2022/5/5 14:39
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("t_management_storage_batch")
public class StorageBatchDO extends BaseDO{

    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    private Long id;

    /**
     * 批次号
     */
    private String batchNo;

    /**
     * 配件配置信息表的主键id
     */
    private Long storageComponentId;

    /**
     * 配件类型 1-电池
     */
    private Integer componentClassify;

    /**
     * 入库数量(仅仅做个记录，不随着操作变化)
     */
    private Integer storageQuantity;
}
