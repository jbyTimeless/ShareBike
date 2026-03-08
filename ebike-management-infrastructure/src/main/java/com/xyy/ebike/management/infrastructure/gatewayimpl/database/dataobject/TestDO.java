package com.xyy.ebike.management.infrastructure.gatewayimpl.database.dataobject;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

/**
 * @Description TODO
 * @Author HU WEI
 * Date 2021/9/22 11:30 上午
 */

@Data
@Accessors(chain = true)
@EqualsAndHashCode
@TableName("t_test")
public class TestDO extends BaseDO {

    private static final long serialVersionUID = 1L;

    /**
     * 主键ID
     */
    @TableId
    private Long id;

    private String name;

}
