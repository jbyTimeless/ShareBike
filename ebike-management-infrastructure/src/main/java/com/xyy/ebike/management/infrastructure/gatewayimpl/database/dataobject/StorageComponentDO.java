package com.xyy.ebike.management.infrastructure.gatewayimpl.database.dataobject;

import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.time.LocalDateTime;

/**
 * @Description t_management_storage_component实体类
 * @Author 余孛
 * @Date 2022/5/6 15:26
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("t_management_storage_component")
public class StorageComponentDO extends BaseDO{

    /**
     * 配件id
     */
    private Long id;

    /**
     * 配置表Id
     */
    private Long configId;
    /**
     * 配件编号
     */
    private String componentNo;


    /**
     * 批次表t_management_storage_batch主键id
     */
    private Long batchId;

    /**
     * 批次号
     */
    private String batchNo;


    /**
     * 资产位置 1-在库 2-离库
     */
    private Integer stockState;

    /**
     * 循环次数
     */
    private Integer cycleTimes;

    /**
     * 入库时间
     */
    private LocalDateTime warehousingTime;


}
