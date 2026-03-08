package com.xyy.ebike.management.common.constant;

import com.xyy.common.constant.RedisKey;

import java.util.concurrent.TimeUnit;

/**
 * @Description RedisKey 描述
 * 用法：OrderRedisKey.NAME.format(Object ... args)
 * @Author HU WEI
 * Date 2021/9/22 3:36 下午
 */
public class ManagementRedisKey {

    /**
     * 示例，后续直接删除
     */
    public static final RedisKey NAME = RedisKey.builder()
            .format("test_key_{name}")
            .timeout(1000L)
            .doc("type=string value=name  名称").build();

    public static final RedisKey MESSAGE_CODE = RedisKey.builder()
            .format("msgcode_{phone}")
            .timeout(20L)
            .timeUnit(TimeUnit.MINUTES)
            .doc("type=string value=randomNumbers  短信验证码").build();

    public static final RedisKey NEW_BATTERY_MODEL = RedisKey.builder()
            .format("new_battery_model_{tenantId}_{type}")
            .doc("type=string value=电量百分比与电压映射关系  自定义电压方案").build();

    public static final RedisKey CAR_DETAILS_BY_CARID = RedisKey.builder()
            .format("car_details_by_carid_{tenantId}_{carId}")
            .doc("type=string value=车辆编号  设备详情").build();

    public static final RedisKey CAR_DETAILS_BY_IMEI = RedisKey.builder()
            .format("car_details_by_imei_{tenantId}_{imei}")
            .doc("type=string value=设备编号  设备详情").build();

    public static final RedisKey VOLTAGE_PLAN_DETAILS_BY_ID = RedisKey.builder()
            .format("voltage_plan_details_by_id_{tenantId}_{id}")
            .doc("type=string value=方案id  电压方案详情").build();

    public static final RedisKey REPAIRS_MODEL_V2 = RedisKey.builder()
            .format("repairsByModel_{tenantId}_{carModel}")
            .timeout(1)
            .timeUnit(TimeUnit.DAYS)
            .doc("type=string value=车辆型号  报修类型").build();

    public static final RedisKey OWN_PER_MODEL_REPAIRS_V2 = RedisKey.builder()
            .format("ownPerModelRepairs_{tenantId}")
            .timeout(1)
            .timeUnit(TimeUnit.DAYS)
            .doc("type=string value=车辆型号  报修类型").build();

    public static final RedisKey ALL_REPAIRS = RedisKey.builder()
            .format("allRepairConfig_{tenantId}")
            .timeout(1)
            .timeUnit(TimeUnit.DAYS)
            .doc("type=string value=JSON(List<RepairConfigEntity> )").build();


    public static final RedisKey CAR_LIST_EXPORT_LOCK = RedisKey.builder()
            .format("car_list_export_{tenantId}")
            .timeout(20 * 60)
            .doc("type=string").build();

    public static final RedisKey LOGIN_DEVICE = RedisKey.builder()
            .format("login_device_{platform}_{pin}")
            .doc("type=string value={deviceId} 登陆态信息").build();

    public static final RedisKey ZT_BATTERY_INFO = RedisKey.builder()
            .format("zt_battery_{tenantId}_{sn}")
            .doc("type=string  中天电池信息").build();

    public static final RedisKey DEVICE_UPGRADE_JOB_ID = RedisKey.builder()
            .format("device_upgrade_job_id_{tenantId}_{jobId}")
            .doc("type=string  设备升级").build();

    public static final RedisKey FENCE_UPGRADE_JOB_ID = RedisKey.builder()
            .format("fence_upgrade_job_id_{tenantId}_{jobId}")
            .doc("type=string  设备升级").build();

    public static final RedisKey VOICE_UPGRADE_JOB_ID = RedisKey.builder()
            .format("voice_upgrade_job_id_{tenantId}_{jobId}")
            .doc("type=string  设备升级").build();

    public static final RedisKey TENANT_THIRD_AUTH_TYPE = RedisKey.builder()
            .format("tenant_third_auth_{tenantId}_{type}")
            .doc("type=string  类型").build();

    public static final RedisKey SN_BATTERY_INFO = RedisKey.builder()
            .format("sn_battery_{tenantId}_{sn}")
            .doc("type=string  带编号电池信息").build();

    public static final RedisKey APP_CONFIG = RedisKey.builder()
            .format("app_config_{tenant}")
            .doc("type=string value=json{AppConfig} app配置").build();

}
