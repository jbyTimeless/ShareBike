package com.xyy.ebike.management.domain.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

/**
 * 导出任务表
 *
 * @author wxd
 * @date 2021-11-01
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class BillRecordEntity extends BaseEntity {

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
     * 下载路径
     */
    private String url;

    public BillRecordEntity(String name, Integer status, Integer fileType,Long serviceId) {
        this.name = name;
        this.status = status;
        this.fileType = fileType;
        this.serviceId = serviceId;
        this.completeAt = LocalDateTime.now();
    }

}