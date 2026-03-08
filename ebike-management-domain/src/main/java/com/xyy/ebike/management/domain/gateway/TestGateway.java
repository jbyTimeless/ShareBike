package com.xyy.ebike.management.domain.gateway;

import com.xyy.ebike.management.domain.entity.TestEntity;

import java.util.List;

public interface TestGateway {

    List<TestEntity> selectAllTestEntity();


    TestEntity selectTestEntityByName(String name);
}
