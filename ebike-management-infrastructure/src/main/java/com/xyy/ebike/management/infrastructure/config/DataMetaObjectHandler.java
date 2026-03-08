package com.xyy.ebike.management.infrastructure.config;

import com.baomidou.mybatisplus.core.handlers.MetaObjectHandler;
import com.xyy.common.utils.CommandContextHolder;
import com.xyy.dto.CommandContext;
import org.apache.ibatis.reflection.MetaObject;
import org.springframework.context.annotation.Configuration;

import java.time.LocalDateTime;

/**
 * 自动填充操作人和操作时间
 *
 * @author wxd
 * @date 2021-10-26 17:30
 */
@Configuration
public class DataMetaObjectHandler implements MetaObjectHandler {

    @Override
    public void insertFill(MetaObject metaObject) {
        CommandContext context = CommandContextHolder.getCommandContext();
        this.setFieldValByName("tenantId", context.getTenantId(), metaObject);
        this.setFieldValByName("createdPin", context.getPin(), metaObject);
        this.setFieldValByName("createdAt", LocalDateTime.now(), metaObject);
        this.setFieldValByName("updatedPin", context.getPin(), metaObject);
        this.setFieldValByName("updatedAt", LocalDateTime.now(), metaObject);

        this.setFieldValByName("createTime", LocalDateTime.now(), metaObject);
    }

    @Override
    public void updateFill(MetaObject metaObject) {
        this.setFieldValByName("updatedPin", CommandContextHolder.getCommandContext().getPin(), metaObject);
        this.setFieldValByName("updatedAt", LocalDateTime.now(), metaObject);

        this.setFieldValByName("updatedTime", LocalDateTime.now(), metaObject);
    }
}
