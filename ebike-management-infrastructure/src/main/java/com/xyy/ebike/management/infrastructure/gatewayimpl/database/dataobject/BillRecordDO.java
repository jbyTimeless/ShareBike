package com.xyy.ebike.management.infrastructure.gatewayimpl.database.dataobject;

import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.time.LocalDateTime;

/**
 * 导出任务表
 *
 * @author wxd
 * @date 2021-11-01
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("t_management_bill_record")
public class BillRecordDO extends BaseDO {


    /**
     * 主键ID
     */
    private Long id;

    /**
     * 服务区ID
     */
    private Long serviceId;

    /**
     * 文件名称
     */
    private String name;

    /**
     * 状态：0处理中，1处理成功，2处理失败
     */
    private Integer status;

    /**
     * 文件类型
     */
    private Integer fileType;

    /**
     * 完成时间
     */
    private LocalDateTime completeAt;

    /**
     * 文件路径
     */
    private String url;

}