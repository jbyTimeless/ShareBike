package com.xyy.ebike.management.mq;

import com.xyy.common.utils.CommandContextHolder;
import com.xyy.dto.CommandContext;
import com.xyy.ebike.management.api.dto.SendUpgradeCmdResCmd;
import com.xyy.ebike.management.app.DeviceUpgradeService;
import com.xyy.ebike.management.app.VoiceUpgradeService;
import com.xyy.ebike.management.common.utils.JsonUtils;
import lombok.extern.slf4j.Slf4j;
import org.apache.kafka.clients.consumer.ConsumerRecord;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.support.Acknowledgment;
import org.springframework.stereotype.Component;
import org.springframework.util.CollectionUtils;

import javax.annotation.Resource;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

/**
 * @author liu'jia'qing
 * @description TODO
 * @date 2023/1/12 20:01
 */
@Component
@Slf4j
public class UpgradeJobResConsumer {

    @Resource
    private DeviceUpgradeService deviceUpgradeService;

    @Resource
    private VoiceUpgradeService voiceUpgradeService;

    @KafkaListener(topics = "${spring.kafka.topic-prefix}_job_res", groupId = "${spring.kafka.consumer.group-id}",containerFactory = "batchFactory")
    public void consumer(List<ConsumerRecord<String,String>> records, Acknowledgment ack){
        log.info("job_res kafka size {} body {}",records.size(),records.stream().map(n -> JsonUtils.toJson(n.value())).collect(Collectors.toList()));
        try {
            CommandContext commandContext = new CommandContext();
            commandContext.setTraceId(UUID.randomUUID().toString());
            commandContext.setTenantId("1");
            commandContext.setPin("ebike-device-consume");
            CommandContextHolder.setCommandContext(commandContext);
            List<SendUpgradeCmdResCmd> collect = records.stream().map(ConsumerRecord::value).map(n -> JsonUtils.fromJson(n, SendUpgradeCmdResCmd.class)).collect(Collectors.toList());
            List<SendUpgradeCmdResCmd> deviceSendList = collect.stream().filter(n -> n.getCmdType().equals(35)).collect(Collectors.toList());
            // 2、设备升级job res
            if (!CollectionUtils.isEmpty(deviceSendList)){
                deviceUpgradeService.deviceSendCmdRes(deviceSendList);
            }
            List<SendUpgradeCmdResCmd> voiceSendList = collect.stream().filter(n -> n.getCmdType().equals(57)).collect(Collectors.toList());
            // 3、语音升级login
            if (!CollectionUtils.isEmpty(voiceSendList)) {
                voiceUpgradeService.voiceSendCmdRes(voiceSendList);
            }

        }catch (Exception e){
            log.error("job res error",e);
        }
        finally {
            CommandContextHolder.clearContext();
            ack.acknowledge();
        }
    }
}
