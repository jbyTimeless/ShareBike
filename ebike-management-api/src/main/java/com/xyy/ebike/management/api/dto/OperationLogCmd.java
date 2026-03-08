package com.xyy.ebike.management.api.dto;

import com.xyy.dto.Command;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * @author wxd
 * @date 2021-11-30 11:19
 */
@EqualsAndHashCode(callSuper = true)
@Data
public class OperationLogCmd extends Command {

    /**
     * 页码
     */
    int pageNum;
    /**
     * 每页条数
     */
    int pageSize;
    /**
     * 是否倒序
     */
    boolean reverse;
    /**
     * 开始时间 (秒级时间戳)
     */
    Integer startTime;
    /**
     * 结束时间
     */
    Integer entTime;

    /**
     * 车辆编号
     */
    private String carId;
    /**
     * 设备号
     */
    private String imei;
    /**
     * 操作人手机号
     */
    private String phone;

    /**
     * 操作人名称
     */
    private String name;

    /**
     * 操作类型
     */
    private String type;

    /**
     * 服务区ID
     */
    private Long serviceId;

    private String platform;

}
