package com.xyy.ebike.management.app;

import com.xyy.ebike.management.domain.entity.TestEntity;

import java.util.List;

/**
 * @Description TODO
 * @Author HU WEI
 * Date 2021/10/20 10:20 下午
 */
public interface TestService {

    List<TestEntity> selectAllTestEntity();

    TestEntity selectTestEntityByName(String name);

    String testUserApiRpc(String method,String name, long timeout);
}
