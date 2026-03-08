package com.xyy.ebike.management.common.constant;

import com.xyy.common.constant.RedisKey;

public class DeviceRedisKey {
    public static final String CACHE_KEY_PREFIX = "device:battery:";

    public static final long CACHE_EXPIRE_TIME = 30;

    public static final RedisKey BATTERY_ID = RedisKey.builder()
            .format("device:battery:{}")
            .timeout(15L)
            .doc("type=string value=devId  电池设备id").build();

    public static final RedisKey LOGIN = RedisKey.builder()
            .format("device:login:{}")
            .timeout(1000L)
            .doc("type=string value=devId  设备devId").build();
    public static final RedisKey ATTRIBUTE = RedisKey.builder()
            .format("device:attribute:{}")
            .timeout(1000L)
            .doc("type=string value=devId  设备devId").build();
    public static final RedisKey ALARM = RedisKey.builder()
            .format("device:alarm:{}")
            .timeout(1000L)
            .doc("type=string value=devId  设备devId").build();

    public static final RedisKey BATTERY_MAP_LIST = RedisKey.builder()
           .format("device:battery:map:list")
           .timeout(1000L)
           .doc("type=string value=devId  设备devId").build();

    //- 存储格式：用Redis的String类型，key为device:channel:${设备ID}，value为服务实例的唯一标识（如192.168.1.101:10000，或服务名+端口）。
    public static final RedisKey DEVICE_ID_CHANNEL = RedisKey.builder()
           .format("device:channel:{}")
           .timeout(1200L)
           .doc("type=string value=devId  设备devId").build();

    public static final RedisKey DEVICE_ID_CHANNEL_MAIN = RedisKey.builder()
            .format("device:channel:main:{}")
            .timeout(1200L)
            .doc("type=string value=devId  设备devId").build();

    public static final RedisKey DEVICE_ID_CHANNEL_BACKUP = RedisKey.builder()
            .format("device:channel:backup:{}")
            .timeout(1200L)
            .doc("type=string value=devId  设备devId").build();


    public static final RedisKey CABINET_NO_MAINBOARD_ID = RedisKey.builder()
            .format("device:cabinet_no:mainboard_id:{}")
            .timeout(15L)
            .doc("type=string value=cabinetNo  换电柜编码").build();

    public static final RedisKey BATTERY_SIGNAL_MAPPER = RedisKey.builder()
            .format("device:battery:signal_mapper:{}")
            .timeout(900L)
            .doc("type=string value=signId  电池信号量id").build();

    public static final RedisKey BATTERY_SIGNAL_FIELD = RedisKey.builder()
            .format("device:battery:signal_field:{}")
            .timeout(900L)
            .doc("type=string value=signId  电池信号量id").build();


    public static final RedisKey MAINBOARD_ID_CABINET_NO = RedisKey.builder()
            .format("device:mainboard_id:cabinet_no:{}")
            .timeout(15L)
            .doc("type=string value=mainboardId  主板id").build();

    public static final RedisKey BATTERYID_DEVID = RedisKey.builder()
            .format("device:batteryId:{}")
            .timeout(15L)
            .doc("type=string value=devId  电池设备id").build();

    public static final RedisKey BATTERY_ORDER = RedisKey.builder()
            .format("device:batteryOrder:{}")
            .timeout(24L)
            .doc("type=string value=batteryOrder  devId+orderNo+notifyId").build();


    public static final RedisKey MAINBOARD_EXISTS_KEY = RedisKey.builder()
            .format("device:cabinet:mainboard:exist:{}")
            .timeout(1800L)
            .doc("type=string value=mainboardid  mainboardid").build();

    public static final RedisKey DEVICE_TYPE = RedisKey.builder()
            .format("device:type:{}")
            .timeout(1200L)
            .doc("type=string value=devId  设备devId").build();
}
