package com.xyy.ebike.management.infrastructure.gatewayimpl.database.dataobject;

import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * @Description t_management_storage_record_detail实体类
 * @Author 余孛
 * @Date 2022/5/7 14:00
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("t_management_storage_record_detail")
public class StorageRecordDetailDO extends BaseDO {

    /**
     * 记录明细id
     */
    private Long id;

    /**
     * 记录信息id（recordId）
     */
    private Long recordId;

    /**
     * 配件编号
     */
    private String componentNo;

    /**
     * 配件品牌
     */
    private String brand;

}
