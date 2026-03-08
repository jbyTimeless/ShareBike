package com.xyy.ebike.management.app.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.xyy.ebike.management.api.dataobject.BatterySwapCabinetRemoteResultDO;
import com.xyy.ebike.management.app.IBatterySwapCabinetRemoteResultService;
import com.xyy.ebike.management.app.IMainboardCabinetBindService;
import com.xyy.ebike.management.app.mapper.BatterySwapCabinetRemoteResultMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.time.LocalDateTime;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.CompletableFuture;

@Service
@RequiredArgsConstructor
@Slf4j
public class BatterySwapCabinetRemoteResultServiceImpl extends ServiceImpl<BatterySwapCabinetRemoteResultMapper, BatterySwapCabinetRemoteResultDO> implements IBatterySwapCabinetRemoteResultService {
    private final BatterySwapCabinetRemoteResultMapper batterySwapCabinetRemoteResultMapper;

    private final RestTemplate restTemplate;

    private final static  String PRIVATE_REMOTE_CONTROL_RESULT_URL = "http://192.168.31.7:10086/cabinet/recordRemoteControlResult";

    private final static  String TEST_REMOTE_CONTROL_RESULT_URL = "https://new-api-test.uuswap.cn/cabinet/recordRemoteControlResult";

    private final static  String PRO_REMOTE_CONTROL_RESULT_URL = "https://new-api-pro.uuswap.cn/cabinet/recordRemoteControlResult";

    private final IMainboardCabinetBindService mainboardCabinetBindService; ;

    @Async("remoteControlResultExecutor")
    @Override
    public void asyncDeliverRemoteResult(Map<String, Object> messageMap) {

        Map<String, Object> deliverMap = messageMap;
        String devId = (String) messageMap.get("devId");

        deliverMap.put("cabinetNo", Optional.ofNullable(mainboardCabinetBindService.getCabinetNoByMainboardNo(devId)).orElse( ""));

        try {
            // 1. 转换Map为JSON请求体（RestTemplate会自动序列化）
            // 2. 发送POST请求，参数为JSON格式，返回值为String（根据接口实际响应类型调整）
            String response = restTemplate.postForObject(
                    TEST_REMOTE_CONTROL_RESULT_URL,
                    deliverMap,
                    String.class
            );

            log.info("异步远程控制结果转发成功，接口响应：{}", response);

        } catch (Exception e) {
            log.error("异步远程控制结果转发失败，请求参数：{}，错误信息：{}", messageMap, e.getMessage(), e);
        }
    }

    @Async("remoteControlResultExecutor")
    @Override
    public CompletableFuture<Integer> cleanData(Integer cabinetCleanDataDays) {
        LocalDateTime time = LocalDateTime.now().minusDays(cabinetCleanDataDays);
        LambdaQueryWrapper<BatterySwapCabinetRemoteResultDO> wrapper = new LambdaQueryWrapper<>();
        wrapper.lt(BatterySwapCabinetRemoteResultDO::getCreateTime, time);
        return CompletableFuture.completedFuture(batterySwapCabinetRemoteResultMapper.delete(wrapper));
    }
}
