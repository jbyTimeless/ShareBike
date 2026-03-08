package com.xyy.ebike.management.mq;

import com.xyy.common.utils.CommandContextHolder;
import com.xyy.dto.CommandContext;
import com.xyy.ebike.management.api.dto.DeviceCmd;
import com.xyy.ebike.management.app.DeviceService;
import com.xyy.ebike.management.app.DeviceUpgradeService;
import com.xyy.ebike.management.app.VoiceUpgradeService;
import com.xyy.ebike.management.common.utils.JsonUtils;
import lombok.extern.slf4j.Slf4j;
import org.apache.kafka.clients.consumer.ConsumerRecord;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.support.Acknowledgment;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;
import java.util.*;
import java.util.stream.Collectors;

/**
 * @author liu'jia'qing
 * @description TODO
 * @date 2023/1/11 14:27
 */
@Component
@Slf4j
public class DeviceLoginConsumer {

    @Resource
    private DeviceService deviceService;

    @Resource
    private DeviceUpgradeService deviceUpgradeService;

    @Resource
    private VoiceUpgradeService voiceUpgradeService;

    @KafkaListener(topics = "${spring.kafka.topic-prefix}_device_login", groupId = "${spring.kafka.consumer.group-id}",containerFactory = "batchFactory")
    public void consumer(List<ConsumerRecord<String,String>> records, Acknowledgment ack){
        ack.acknowledge();
        log.info("device_login kafka size {} body {}",records.size(),records.stream().map(n -> JsonUtils.toJson(n.value())).collect(Collectors.toList()));
        // 相同key(imei)只要最后一条
        // 如果一次拉取多条 同一key的记录 则只需取最后一条消息
        HashMap<String,ConsumerRecord<String,String>> recordSet = new HashMap<>(8);
        List<ConsumerRecord<String,String>> records1 = new ArrayList<>();
        for (int i = 0; i < records.size(); i++) {
            ConsumerRecord<String, String> record = records.get(i);
            if (record.key() != null) {
                ConsumerRecord consumerRecord = recordSet.get(record.key());
                if (consumerRecord == null || consumerRecord.offset() < record.offset()){
                    recordSet.put(record.key(), record);
                }
            }else {
                records1.add(record);
            }
        }
        records1.addAll(recordSet.values());

        log.info("接收到消息数量：{}",records.size());
        try {
            CommandContext commandContext = new CommandContext();
            commandContext.setTraceId(UUID.randomUUID().toString());
            commandContext.setTenantId("1");
            commandContext.setPin("ebike-device-consume");
            CommandContextHolder.setCommandContext(commandContext);
            List<DeviceCmd> collect = records1.stream().map(n -> JsonUtils.fromJson(n.value(), DeviceCmd.class)).collect(Collectors.toList());
            // 1、设备信息更新
            try {
                deviceService.saveOrUpdate(collect);
            }catch (Exception e){
                log.error("deviceService.saveOrUpdate batch error",e);
            }
            // 2、设备升级login
            try {
                deviceUpgradeService.deviceUpgradeLogin(collect);
            }catch (Exception e) {
                log.error("deviceUpgradeService.deviceUpgradeLogin batch error",e);
            }
            // 3、语音升级login
            try {
                voiceUpgradeService.voiceUpgradeLogin(collect);
            }catch (Exception e){
                log.error("voiceUpgradeService.voiceUpgradeLogin batch error",e);
            }

        }catch (Exception e){
            log.error("device login batch error",e);
        }
        finally {
            CommandContextHolder.clearContext();

        }

    }
}
