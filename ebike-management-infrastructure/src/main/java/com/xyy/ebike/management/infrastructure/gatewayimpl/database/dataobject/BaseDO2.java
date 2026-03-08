package com.xyy.ebike.management.infrastructure.gatewayimpl.database.dataobject;

import com.baomidou.mybatisplus.annotation.FieldFill;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.Version;
import lombok.Data;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * @Description TODO
 * @Author HU WEI
 * Date 2021/10/23 5:14 下午
 */
@Data
public class BaseDO2 implements Serializable {

    /**
     * 创建用户PIN
     */
    @TableField(fill = FieldFill.INSERT)
    private String createdPin;
    /**
     * 创建时间
     */
    @TableField(fill = FieldFill.INSERT)
    private LocalDateTime createdAt;

    /**
     * 更新用户PIN
     */
    @TableField(fill = FieldFill.INSERT_UPDATE)
    private String updatedPin;

    /**
     * 更新时间
     */
    @TableField(fill = FieldFill.INSERT_UPDATE)
    private LocalDateTime updatedAt;

    /**
     * 版本号
     */
    @Version
    private Integer version;

    /**
     * 删除标记
     */
    private Boolean izDel;

}
