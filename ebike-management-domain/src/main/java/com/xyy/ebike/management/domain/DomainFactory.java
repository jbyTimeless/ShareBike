package com.xyy.ebike.management.domain;

import com.xyy.ebike.management.domain.entity.*;
import com.xyy.ebike.management.domain.entity.BaseEntity;
import com.xyy.ebike.management.domain.entity.BatteryTypeEntity;
import com.xyy.ebike.management.domain.entity.TestEntity;
import com.xyy.ebike.management.domain.entity.VoltagePlanEntity;

/**
 * @Description TODO
 * @Author HU WEI
 * Date 2021/10/20 10:46 下午
 */
public class DomainFactory {

    public static TestEntity getTestEntity() {
        return new TestEntity();
    }

    public static VoltagePlanEntity getVoltagePlanEntity() {
        return new VoltagePlanEntity();
    }

    public static BatteryTypeEntity getBatteryTypeEntity() {
        return new BatteryTypeEntity();
    }

    public static BaseEntity getEntity() {
        return new BaseEntity();
    }

}
