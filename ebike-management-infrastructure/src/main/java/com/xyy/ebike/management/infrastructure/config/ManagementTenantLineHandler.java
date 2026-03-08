package com.xyy.ebike.management.infrastructure.config;

import com.baomidou.mybatisplus.extension.plugins.handler.TenantLineHandler;
import com.xyy.common.utils.CommandContextHolder;
import com.xyy.ebike.management.common.utils.StringUtils;
import com.xyy.ebike.management.infrastructure.config.properties.TenantFilterProperties;
import lombok.extern.slf4j.Slf4j;
import net.sf.jsqlparser.expression.Expression;
import net.sf.jsqlparser.expression.NullValue;
import net.sf.jsqlparser.expression.StringValue;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Configuration;

/**
 * management模块租户处理器
 *
 * @author wxd
 * @date 2021-11-04 13:52
 */
@Configuration
@Slf4j
public class ManagementTenantLineHandler implements TenantLineHandler {

    @Autowired
    private TenantFilterProperties tenantFilterProperties;

    /**
     * 获取租户ID
     *
     * @return
     */
    @Override
    public Expression getTenantId() {
        String tenantId = CommandContextHolder.getCommandContext().getTenantId();
        log.debug("租户id为:{}", tenantId);
        if (StringUtils.isNotBlank(tenantId)) {
            return new StringValue(tenantId);
        }
        return new NullValue();
    }

    /**
     * 设置租户ID字段
     *
     * @return
     */
    @Override
    public String getTenantIdColumn() {
        return tenantFilterProperties.getTenantIdColumn();
    }

    /**
     * 忽略租户ID的表
     *
     * @param tableName
     * @return
     */
    @Override
    public boolean ignoreTable(String tableName) {
        return tenantFilterProperties.getTableFilter().stream().anyMatch(
                e -> e.equalsIgnoreCase(tableName)
        );
    }

}