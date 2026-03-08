package com.xyy.ebike.management.infrastructure.gatewayimpl.database.dataobject;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

/**
 * @author liu'jia'qing
 * @description 车辆标签类型
 * @date 2022/4/18 10:52
 */
@Data
@EqualsAndHashCode(callSuper = true)
@Accessors(chain = true)
@TableName("t_management_car_tag_type")
public class CarTagTypeDO extends BaseDO{

    /**
     * 主键ID
     */
    @TableId(type = IdType.AUTO)
    private Integer id;

    /**
     * 业务主键
     */
    private Integer typeId;

    /**
     * 标签名称
     */
    private String name;

    /**
     * 标签顺序
     */
    private Integer sort;

    private Boolean izEnable;

}
