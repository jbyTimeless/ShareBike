package com.xyy.ebike.management.infrastructure.config;

import com.baomidou.mybatisplus.annotation.DbType;
import com.baomidou.mybatisplus.core.handlers.MetaObjectHandler;
import com.baomidou.mybatisplus.extension.plugins.MybatisPlusInterceptor;
import com.baomidou.mybatisplus.extension.plugins.inner.*;
import com.xyy.common.utils.CommandContextHolder;
import com.xyy.ebike.management.infrastructure.config.properties.TenantFilterProperties;
import org.apache.ibatis.reflection.MetaObject;
import org.mybatis.spring.annotation.MapperScan;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;

import javax.annotation.Resource;
import java.time.LocalDateTime;

/**
 * @Description TODO
 * @Author JIA BOYAN
 * Date 2025/6/23 9:14 上午
 */
@Configuration
@MapperScan("com.xyy.ebike.management.infrastructure.gatewayimpl.database")
public class MybatisPlusConfig {

    @Resource
    private ManagementTenantLineHandler managementTenantLineHandler;

    @Autowired
    private TenantFilterProperties splitTableNameProperties;


    @Bean
    @Primary
    public MybatisPlusInterceptor mybatisPlusInterceptor() {
        MybatisPlusInterceptor interceptor = new MybatisPlusInterceptor();
        // 动态表名
        DynamicTableNameInnerInterceptor dynamicTableNameInnerInterceptor = new DynamicTableNameInnerInterceptor();
        dynamicTableNameInnerInterceptor.setTableNameHandler((sql, tableName) -> {
            // 如果是需要拆分的表， 动态拼接表名。
            if(splitTableNameProperties.getSplitTableEnable() && splitTableNameProperties.getSplitTableNames().contains(tableName)){
                return tableName + "_" + CommandContextHolder.getTenantId();
            }
            return tableName;
        });
        interceptor.addInnerInterceptor(dynamicTableNameInnerInterceptor);
        // 多租户配置
        interceptor.addInnerInterceptor(new TenantLineInnerInterceptor(managementTenantLineHandler));

        // 分页插件配置（新增详细参数）
        PaginationInnerInterceptor paginationInterceptor = new PaginationInnerInterceptor(DbType.MYSQL);
        paginationInterceptor.setMaxLimit(1000L);      // 单页最大记录数
        paginationInterceptor.setOverflow(true);       // 超出页数时返回第一页
        interceptor.addInnerInterceptor(paginationInterceptor);

        // 乐观锁配置
        interceptor.addInnerInterceptor(new OptimisticLockerInnerInterceptor());
        // 禁止全表更新和删除
        interceptor.addInnerInterceptor(new BlockAttackInnerInterceptor());
        return interceptor;
    }




}
