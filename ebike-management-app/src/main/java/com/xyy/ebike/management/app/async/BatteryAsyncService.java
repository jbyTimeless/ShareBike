package com.xyy.ebike.management.app.async;


import com.alibaba.fastjson.JSONObject;
import com.xyy.ebike.management.app.wechat.service.WechatMiniProgramMessageService;
import com.xyy.ebike.management.app.wechat.service.WechatOfficialMessageService;
import com.xyy.ebike.management.common.config.BatterySocProperties;
import com.xyy.ebike.management.common.constant.DeviceRedisKey;
import com.xyy.redis.RedisMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.*;
import java.util.concurrent.TimeUnit;


/**
 * @author JIA BOYAN
 * @date 2025/8/7
 */
@Service
@Slf4j
@RequiredArgsConstructor
public class BatteryAsyncService {

    private final WechatOfficialMessageService wechatOfficialMessageService;

    private final WechatMiniProgramMessageService wechatMiniProgramMessageService;

    private final RestTemplate restTemplate;

    private final BatterySocProperties batterySocProperties;

    private final RedisMapper redisMapper;

    private static final String OPENID_PRO_URL = "https://new-api-pro.uuswap.cn/user/getOpenIdByBattery?battery_sn=";

    private static final String OPENID_TEST_URL = "https://new-api-test.uuswap.cn/user/getOpenIdByBattery?battery_sn=";


    @Async("batteryCheckSocExecutor")
    public void batteryCheckSoc(Map<String,Object> messageMap) {
        String devId = (String) messageMap.get("devId");
        List<?> rawList = (List<?>) messageMap.get("attrList");
        Map<String, Object> socMap = new HashMap<>();
        Map<String, Object> batColMAP = new HashMap<>();
        rawList.stream()
                .filter(obj -> obj instanceof Map)
                .forEach(obj -> {
                    Map<?, ?> map = (Map<?, ?>) obj;
                    String signalId = (String) map.get("id");
                    if (signalId != null && signalId.equals("01113001")) {
                        socMap.put("soc", map.get("value"));
                    }
                    if (signalId != null && signalId.equals("01122001")) {
                        batColMAP.put("batteryControl", map.get("value"));
                    }
                });

        Integer currentSoc = Optional.ofNullable(socMap.get("soc"))
                .map(Object::toString)
                .map(Integer::valueOf)
                .orElse(null);

        String batteryControl = Optional.ofNullable(batColMAP.get("batteryControl"))
                .map(Object::toString)
                .orElse("");

        if(currentSoc == null){
            return;
        }
        if(!batteryControl.equals("0")){
            return;
        }

        List<Integer> THRESHOLDS = batterySocProperties.getTHRESHOLDS();
        if(THRESHOLDS == null){
            log.info("当前电量通知阈值未配置");
            return;
        }
        List<String> NOTIFY_IDS = batterySocProperties.getNOTIFY_IDS();
        if(currentSoc > THRESHOLDS.get(1)){
            return;
        }

        //调用远程接口查询微信openid以及订单编号
        String openid = null;
        String orderid = null;

//        String openid = "666";
//        String orderid = "777";
        //TODO 调用接口查询
        try {
            String sendUrl = OPENID_TEST_URL + devId;
            String response = restTemplate.getForObject(sendUrl, String.class);
            JSONObject result = JSONObject.parseObject(response);
            openid = result.getString("open_id");
            orderid = result.getString("order_id");
        } catch (Exception e) {
            log.info("查询微信openid以及订单编号异常，batteryId：{}", devId, e);
            return;
        }
        if(openid == null){
            log.info("电池[{}]当前电量为[{}], 无法获取微信openid以及订单编号", devId, currentSoc);
            return;
        }

        //存redis缓存查询是否发送
        for(int i = 1; i < THRESHOLDS.size(); i++){
            int flag=0;
            if(currentSoc <= THRESHOLDS.get(i)){
                String notifyId = NOTIFY_IDS.get(i);
                String batteryOrder = devId+"-"+orderid+"-"+notifyId;
                String batteryOrderKey = DeviceRedisKey.BATTERY_ORDER.format(batteryOrder);
                if(!redisMapper.exists(batteryOrderKey)){
                    flag=1;
                    redisMapper.set(batteryOrderKey, "1", DeviceRedisKey.BATTERY_ORDER.getTimeout(), TimeUnit.HOURS);
                    boolean sendSuccess = wechatMiniProgramMessageService.sendSubscribeMsg(
                            openid, devId, currentSoc, THRESHOLDS.get(i));

                    //boolean sendSuccess = true;
                    if (sendSuccess) {
                        log.info("电池[{}]已记录阈值通知：{}%", devId, THRESHOLDS.get(i));
                    }
                }
            }
            if(flag==1){
                break;
            }
        }


    }
}
