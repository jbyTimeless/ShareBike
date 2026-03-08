package com.xyy.ebike.management.infrastructure.gatewayimpl.database.dataobject;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

/**
 * @Description
 * @Date 2021/12/20
 * @Created HTZ
 */
@Data
@TableName("t_management_part")
public class PartDO extends BaseDO {

    /**
     * 配件 ID
     */
    @TableId(value = "id", type = IdType.ASSIGN_ID)
    private Long id;

    /**
     * 配件类型 0：头盔
     */
    private Integer type;

    /**
     * 头盔 MAC 地址
     */
    private String helmet;

    /**
     * 加盟商 ID
     */
    private Long applyId;

}
