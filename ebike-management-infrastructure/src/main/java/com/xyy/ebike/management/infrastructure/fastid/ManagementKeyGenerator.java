package com.xyy.ebike.management.infrastructure.fastid;

import com.baomidou.mybatisplus.core.incrementer.IdentifierGenerator;
import com.xyy.fastid.core.FastId;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;

/**
 * 自定义ID生成策略
 *
 * @author wxd
 * @date 2021-11-11 14:17
 */
@Component
@Slf4j
public class ManagementKeyGenerator implements IdentifierGenerator {

    @Resource
    private FastId fastId;

    @Override
    public Number nextId(Object entity) {
        long id = fastId.nextId();
        return id;
    }
}
