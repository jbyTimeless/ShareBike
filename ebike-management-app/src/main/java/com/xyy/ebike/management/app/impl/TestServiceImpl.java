package com.xyy.ebike.management.app.impl;

import com.xyy.ebike.management.app.TestService;
import com.xyy.ebike.management.domain.gateway.TestGateway;
import com.xyy.ebike.management.domain.entity.TestEntity;
import com.xyy.profile.annotation.JProfiler;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * @Description TODO
 * @Author HU WEI
 * Date 2021/10/23 5:35 下午
 */
@Service
public class TestServiceImpl implements TestService {

    @Autowired
    private TestGateway testGateway;


    @JProfiler
    @Override
    public List<TestEntity> selectAllTestEntity() {
        return testGateway.selectAllTestEntity();
    }

    @JProfiler
    @Override
    public TestEntity selectTestEntityByName(String name) {
        return testGateway.selectTestEntityByName(name);
    }

    @JProfiler
    @Override
    public String testUserApiRpc(String method, String name, long timeout) {
        return null;
    }
}
