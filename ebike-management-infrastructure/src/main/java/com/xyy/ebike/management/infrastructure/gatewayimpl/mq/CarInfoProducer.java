package com.xyy.ebike.management.infrastructure.gatewayimpl.mq;

import com.alibaba.fastjson.JSONObject;
import com.xyy.common.utils.ApplicationContextHelper;
import com.xyy.ebike.management.common.utils.StringUtils;
import com.xyy.ebike.management.infrastructure.gatewayimpl.mq.dto.*;
import com.xyy.profile.annotation.JProfiler;
import com.xyy.ebike.management.infrastructure.gatewayimpl.mq.dto.*;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

/**
 * 车辆信息生产者
 *
 * @author wxd
 * @date 2021-11-24 17:07
 */
@Slf4j
@Component
public class CarInfoProducer {

    @Autowired
    private KafkaTemplate<String, Object> kafkaTemplate;

    private final String CAR_BIND_TOPIC = "${spring.kafka.topic-prefix}_car_bind";

    private final String CAR_LINE_TOPIC = "${spring.kafka.topic-prefix}_car_online";

    private final String CAR_TAG_TOPIC = "${spring.kafka.topic-prefix}_car_tag";

    private static final String SUPERVISE_TOPIC = "${spring.kafka.topic-prefix}_supervise_report";

    private static final String CAR_BIND_PART = "${spring.kafka.topic-prefix}_car_bind_part";

    @JProfiler
    public void carBindStatus(CarInfoKafkaDto dto) {
        if (StringUtils.isNull(dto)) {
            return;
        }
        log.info("发送消息->开始.CarInfoProducer...carBindStatus:{}", dto);
        String topic = (String) ApplicationContextHelper.getValue(CAR_BIND_TOPIC);
        kafkaTemplate.send(topic, JSONObject.toJSONString(dto))
                .addCallback(
                        success -> {
                            log.info("消息发送->成功。CarInfoProducer...carBindStatus:{}", dto);
                        }, failure -> {
                            log.info("消息发送->失败。CarInfoProducer...carBindStatus:{}", dto);
                        }
                );
    }

    @JProfiler
    public void carLineStatus(CarLineStatusKafkaDto dto) {
        if (StringUtils.isNull(dto)) {
            return;
        }
        log.info("发送消息->开始.CarInfoProducer...carLineStatus:{}", dto);
        String topic = (String) ApplicationContextHelper.getValue(CAR_LINE_TOPIC);
        kafkaTemplate.send(topic, JSONObject.toJSONString(dto))
                .addCallback(
                        success -> {
                            log.info("消息发送->成功。CarInfoProducer...carLineStatus:{}", dto);
                        }, failure -> {
                            log.info("消息发送->失败。CarInfoProducer...carLineStatus:{}", dto);
                        }
                );
    }

    @JProfiler
    public void carTagStatus(CarTagKafkaDto dto){
        if (StringUtils.isNull(dto)) {
            return;
        }
        log.info("发送消息->开始.CarInfoProducer...carTagStatus:{}", dto);
        String topic = (String) ApplicationContextHelper.getValue(CAR_TAG_TOPIC);
        kafkaTemplate.send(topic, JSONObject.toJSONString(dto))
                .addCallback(
                        success -> {
                            log.info("消息发送->成功。CarInfoProducer...carTagStatus:{}", dto);
                        }, failure -> {
                            log.info("消息发送->失败。CarInfoProducer...carTagStatus:{}", dto);
                        }
                );
    }

    @JProfiler
    public void carOnlineOfflineSuperviseReport(CarOnlineOfflineSuperviseReportDto dto){
        if (StringUtils.isNull(dto)) {
            return;
        }
        log.info("发送消息->开始.CarInfoProducer...carOnlineOfflineSuperviseReport:{}", dto);
        String topic = (String) ApplicationContextHelper.getValue(SUPERVISE_TOPIC);
        kafkaTemplate.send(topic, JSONObject.toJSONString(dto))
                .addCallback(
                        success -> {
                            log.info("消息发送->成功。CarInfoProducer...carOnlineOfflineSuperviseReport:{}", dto);
                        }, failure -> {
                            log.info("消息发送->失败。CarInfoProducer...carOnlineOfflineSuperviseReport:{}", dto);
                        }
                );
    }

    @JProfiler
    public void carBindPartKafka(CarBindPartKafkaDto dto){
        if (StringUtils.isNull(dto)) {
            return;
        }
        log.info("发送消息->开始.CarInfoProducer...carBindPart:{}", dto);
        String topic = (String) ApplicationContextHelper.getValue(CAR_BIND_PART);
        kafkaTemplate.send(topic, JSONObject.toJSONString(dto))
            .addCallback(
                    success -> {
                        log.info("消息发送->成功。CarInfoProducer...carBindPart:{}", dto);
                    }, failure -> {
                        log.info("消息发送->失败。CarInfoProducer...carBindPart:{}", dto);
                    }
            );
    }
}
