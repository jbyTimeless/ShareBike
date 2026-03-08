package com.xyy.ebike.management.infrastructure.config.mybatisplus.aspect;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.aspectj.lang.annotation.Pointcut;
import org.springframework.stereotype.Component;

import java.util.Arrays;

/**
 * Mapper方法增强
 *
 * @author wxd
 * @date 2021-11-12 14:28
 */
@Aspect
@Slf4j
public class MapperWrapperAspect {

    /**
     * 切入点描述 这个是controller包的切入点
     */
    @Pointcut("execution(public * com.xyy.ebike.management.infrastructure.gatewayimpl.database.mapper..*.delete*(..))")
    public void deleteWrapper() {
    }

    @Pointcut("execution(public * com.xyy.ebike.management.infrastructure.gatewayimpl.database.mapper..*.update*(..))")
    public void updateWrapper() {
    }

    @Pointcut("execution(public * com.xyy.ebike.management.infrastructure.gatewayimpl.database.mapper..*.logicDelete*(..))")
    public void logicDeleteWrapper() {
    }

    @Before("deleteWrapper() || updateWrapper() || logicDeleteWrapper()")
    public void logBeforeController(JoinPoint point) {
        log.info("@Before：模拟权限检查...");
        log.info("@Before：目标方法为：{}.{}", point.getSignature().getDeclaringTypeName(), point.getSignature().getName());
        log.info("@Before：参数为：{}", Arrays.toString(point.getArgs()));
        for (Object obj : point.getArgs()) {
            if (obj instanceof LambdaQueryWrapper) {
                ((LambdaQueryWrapper<?>) obj).last("limit 1");
            }if (obj instanceof QueryWrapper) {
                ((QueryWrapper<?>) obj).last("limit 1");
            }
        }
        log.info("@Before：被织入的目标对象为：{}", point.getTarget());
    }
}
