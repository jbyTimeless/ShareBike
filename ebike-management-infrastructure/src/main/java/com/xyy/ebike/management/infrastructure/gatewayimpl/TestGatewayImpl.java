package com.xyy.ebike.management.infrastructure.gatewayimpl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.xyy.common.utils.ConvertorHelper;
import com.xyy.ebike.management.infrastructure.gatewayimpl.database.dataobject.TestDO;
import com.xyy.ebike.management.domain.entity.TestEntity;
import com.xyy.ebike.management.domain.gateway.TestGateway;
import com.xyy.ebike.management.infrastructure.gatewayimpl.database.mapper.TestMapper;
import com.xyy.profile.annotation.JProfiler;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * @Description TODO
 * @Author HU WEI
 * Date 2021/10/20 10:54 下午
 */
@Service
public class TestGatewayImpl implements TestGateway {

    @Autowired
    private TestMapper testMapper;

    @JProfiler
    @Override
    public List<TestEntity> selectAllTestEntity() {
        List<TestDO> list = this.testMapper.selectList(null);
        return ConvertorHelper.convert(list, TestEntity.class);
    }

    @JProfiler
    @Override
    public TestEntity selectTestEntityByName(String name) {
        if (StringUtils.isBlank(name)) {
            return null;
        }
        TestDO testDO = this.testMapper.selectOne(
                new QueryWrapper<TestDO>().lambda().eq(TestDO::getName, name));
        return ConvertorHelper.copyProperties(testDO, TestEntity.class);
    }
}
