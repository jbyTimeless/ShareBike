package com.xyy.ebike.management.infrastructure.gatewayimpl;

import cn.hutool.crypto.digest.MD5;
import com.alibaba.fastjson.JSONObject;
import com.xyy.common.utils.ApplicationContextHelper;
import com.xyy.common.utils.CommandContextHolder;
import com.xyy.common.utils.ConvertorHelper;
import com.xyy.dto.PageDTO;
import com.xyy.ebike.management.api.dto.BatteryQueryParams;
import com.xyy.ebike.management.api.dataobject.DeviceBatteryDO;
import com.xyy.ebike.management.common.constant.ManagementRedisKey;
import com.xyy.ebike.management.domain.entity.StorageBatteryEntity;
import com.xyy.ebike.management.domain.entity.TenantBatteryServerEntity;
import com.xyy.ebike.management.domain.entity.ZtBatteryInfoDataEntity;
import com.xyy.ebike.management.domain.gateway.BatteryGateway;
import com.xyy.ebike.management.domain.gateway.StorageComponentGateway;
import com.xyy.ebike.management.infrastructure.gatewayimpl.database.dataobject.TenantBatteryServerDO;
import com.xyy.ebike.management.infrastructure.gatewayimpl.database.mapper.TenantBatteryServerMapper;
import com.xyy.ebike.management.infrastructure.gatewayimpl.rpc.ztBattery.ZtBatteryFeign;
import com.xyy.ebike.management.infrastructure.gatewayimpl.rpc.ztBattery.ZtBatterySubscribeCmd;
import com.xyy.redis.RedisMapper;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;
import org.springframework.util.StringUtils;

import javax.annotation.Resource;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.TimeUnit;

/**
 * @author liu'jia'qing
 * @description
 * @date 2022/8/30 17:15
 */
@Service
@Slf4j
public  class BatteryGatewayImpl implements BatteryGateway {

    @Resource
    private TenantBatteryServerMapper tenantBatteryServerMapper;


    @Resource
    private ZtBatteryFeign ztBatteryFeign;

    @Resource
    private RedisMapper redisMapper;

    @Resource
    private StorageComponentGateway storageComponentGateway;


    @Override
    public List<TenantBatteryServerEntity> getAllConfig() {
        List<TenantBatteryServerDO> allConfig = tenantBatteryServerMapper.getAllConfig();
        return ConvertorHelper.convert(allConfig, TenantBatteryServerEntity.class);
    }


    @Override
    public void ztBatterySubscribe(List<TenantBatteryServerEntity> listConfig) {
        Object value = ApplicationContextHelper.getValue("${third-server.ztBattery.notifyUrl}");
        if (value == null || value.toString().equals("")) {
            log.info("zt battery subscribe not have notifyUrl");
            return;
        }
        String notifyUrl = value.toString();
        for (TenantBatteryServerEntity tenantBatteryServerEntity : listConfig) {
            String nonceStr = UUID.randomUUID().toString().replaceAll("-", "");
            String appId = tenantBatteryServerEntity.getAppId();
            String key = tenantBatteryServerEntity.getKey();
            String uid = ApplicationContextHelper.getValue("${third-server.ztBattery.uid:ALL}").toString();
            String time = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMddHHmmss"));
            String sign = generateSign(appId, nonceStr, uid, key);
            ZtBatterySubscribeCmd ztBatterySubscribeCmd = new ZtBatterySubscribeCmd();
            ztBatterySubscribeCmd.setAppid(appId).setNonceStr(nonceStr)
                    .setNotifyurl(notifyUrl + "/" + tenantBatteryServerEntity.getTenantId()).setUid(uid).setSign(sign).setTime(time);
            log.info("zt battery send tenantId:{} param:{}", tenantBatteryServerEntity.getTenantId(), ztBatterySubscribeCmd);
            try {
                JSONObject subscribe = ztBatteryFeign.subscribe(ztBatterySubscribeCmd);
                if ("0".equals(subscribe.getString("errno"))) {
                    //设置过期  订阅的消息持续30分钟
                    log.info("zt battery subscribe success tenantId:{}", tenantBatteryServerEntity.getTenantId());
                } else {
                    log.warn("subscribe error tenantId:{} msg:{}", tenantBatteryServerEntity.getTenantId(), subscribe.getString("errmsg"));
                }
            } catch (Exception e) {
                log.error("zt battery subscribe error tenantId:{}", tenantBatteryServerEntity.getTenantId());
            }
        }
    }

    @Override
    public void setZtBatteryInfoAll(List<ZtBatteryInfoDataEntity> list) {
        if (CollectionUtils.isEmpty(list)) {
            return;
        }
        String tenantId = CommandContextHolder.getTenantId();
        for (ZtBatteryInfoDataEntity ztBatteryInfoDataEntity : list) {
            String key = ManagementRedisKey.ZT_BATTERY_INFO.format(tenantId, ztBatteryInfoDataEntity.getUid());
            redisMapper.set(key, JSONObject.toJSONString(ztBatteryInfoDataEntity), 30, TimeUnit.MINUTES);
        }
    }

    @Override
    public ZtBatteryInfoDataEntity getZtBatteryInfoBySn(String sn) {
        if (StringUtils.isEmpty(sn)) {
            return null;
        }
        String tenantId = CommandContextHolder.getTenantId();
        String key = ManagementRedisKey.ZT_BATTERY_INFO.format(tenantId, sn);
        return JSONObject.parseObject(redisMapper.get(key), ZtBatteryInfoDataEntity.class);
    }

    private String generateSign(String appId, String nonceStr, String uid, String key) {
        String signTemp = "appid=" + appId + "&" +
                "nonce_str=" + nonceStr + "&" +
                "uid=" + uid + "&" +
                "key=" + key;
        return MD5.create().digestHex(signTemp).toUpperCase();
    }

    @Override
    public StorageBatteryEntity getInfoBySn(String sn) {
        return storageComponentGateway.info(sn);
    }



    @Override
    public PageDTO<DeviceBatteryDO> queryBatteryList(BatteryQueryParams queryParams) {
        return null;
    }

}
