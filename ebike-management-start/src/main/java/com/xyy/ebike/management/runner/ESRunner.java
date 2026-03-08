package com.xyy.ebike.management.runner;


import com.xyy.ebike.management.app.es.mapper.*;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;


@Slf4j
@Component
public class ESRunner implements CommandLineRunner {


    @Autowired
    private BatterySwapCabinetRemoteResultESMapper mp1;
    @Autowired
    private DeviceAlarmDataESMapper mp2;
    @Autowired
    private DeviceBatterySwapCabinetDoorESMapper mp3;
    @Autowired
    private DeviceBatteryESMapper mp4;
    @Autowired
    private DeviceBatterySwapCabinetESMapper mp5;

    public static final String ES_INDEX_NAME_1 = "t_management_device_batteryswapcabinet_remoteresult";
    public static final String ES_INDEX_NAME_2 = "t_management_device_alarm_data";
    public static final String ES_INDEX_NAME_3 = "t_management_device_batteryswapcabinet_door";
    public static final String ES_INDEX_NAME_4 = "t_management_device_battery_record";
    public static final String ES_INDEX_NAME_5 = "t_management_device_batteryswapcabinet";

    @Override
    public void run(String... args) throws Exception {
        log.info("检查ES索引是否存在...");
        // 检测索引是否存在，不存在则创建
        if (!mp1.existsIndex(ES_INDEX_NAME_1)) {
            log.info("创建索引: {}", ES_INDEX_NAME_1);
            mp1.createIndex(ES_INDEX_NAME_1);
        }
        if (!mp2.existsIndex(ES_INDEX_NAME_2)) {
            log.info("创建索引: {}", ES_INDEX_NAME_2);
            mp2.createIndex(ES_INDEX_NAME_2);
        }
        if (!mp3.existsIndex(ES_INDEX_NAME_3)) {
            log.info("创建索引: {}", ES_INDEX_NAME_3);
            mp3.createIndex(ES_INDEX_NAME_3);
        }
        if (!mp4.existsIndex(ES_INDEX_NAME_4)) {
            log.info("创建索引: {}", ES_INDEX_NAME_4);
            mp4.createIndex(ES_INDEX_NAME_4);
        }
        if (!mp5.existsIndex(ES_INDEX_NAME_5)) {
            log.info("创建索引: {}", ES_INDEX_NAME_5);
            mp5.createIndex(ES_INDEX_NAME_5);
        }

    }


}
