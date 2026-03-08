package com.xyy.ebike.management.infrastructure.gatewayimpl.rpc.map.gaode.impl;

import com.alibaba.fastjson.TypeReference;
import com.xyy.common.constant.MsgCodeEnum;
import com.xyy.common.utils.Assert;
import com.xyy.common.utils.CommandContextHolder;
import com.xyy.common.utils.JsonUtils;
import com.xyy.common.utils.ResultHelper;
import com.xyy.dto.Result;
import com.xyy.ebike.management.common.config.ApplicationProperties;
import com.xyy.ebike.management.common.utils.RestTemplateUtils;
import com.xyy.ebike.management.domain.entity.GaodeMapEntity;
import com.xyy.ebike.management.infrastructure.gatewayimpl.rpc.map.gaode.GaodeMapStrategy;
import com.xyy.ebike.management.infrastructure.gatewayimpl.rpc.map.gaode.entity.AddressCo;
import com.xyy.ebike.management.infrastructure.gatewayimpl.rpc.map.gaode.entity.Location;
import com.xyy.ebike.management.infrastructure.gatewayimpl.rpc.map.gaode.entity.MapCmd;
import com.xyy.profile.annotation.JProfiler;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import javax.annotation.Resource;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

/**
 * @author chenll
 * @version 1.0.0
 * @ClassName GaodeMapStrategyImpl.java
 * @Description
 * @createTime 2021年12月30日 10:29:00
 */
@Service
@Slf4j
public class GaodeMapStrategyImpl implements GaodeMapStrategy {

    @Autowired
    private RestTemplate restTemplate;

    @Resource
    private ApplicationProperties applicationProperties;

    @Override
    public GaodeMapEntity getAddressByLocation(GaodeMapEntity entity) {
        String url = this.applicationProperties.getMapServiceConfig().getUrl() + "/map/regeo";

        MapCmd mapCmd = new MapCmd();
        mapCmd.setTraceId(UUID.randomUUID().toString());
        mapCmd.setTenantId(CommandContextHolder.getTenantId());
        mapCmd.setApi("aMap");
        mapCmd.setLatitude(entity.getDimension());
        mapCmd.setLongitude(entity.getLongitude());

        Map<String, String> headers = new HashMap<>();
        headers.put("secret", this.applicationProperties.getMapServiceConfig().getSecret());


        String response = RestTemplateUtils.postJson(restTemplate, url, mapCmd, headers);

        if (log.isInfoEnabled()) {
            log.info("经纬度转地址 traceId={} mapCmd={}  response={}", mapCmd.getTraceId(), JsonUtils.toJson(mapCmd), response);
        }

        Result<AddressCo> rpcResult = JsonUtils.fromJson(response, new TypeReference<>() {
        });

        Assert.notNull(rpcResult, MsgCodeEnum.RPC_INVOKE_EXCEPTION, "经纬度转地址为null");
        Assert.isTrue(rpcResult.isSuccess(), MsgCodeEnum.RPC_INVOKE_EXCEPTION, "经纬度转地址失败:" + rpcResult.getMsg());
        GaodeMapEntity gaodeMapEntity = new GaodeMapEntity();
        AddressCo addressCo = ResultHelper.getResultData(rpcResult);
        gaodeMapEntity.setAddress(addressCo.getName()).setAdCode(addressCo.getAdcode()).setSeaArea(addressCo.getArea());
        return gaodeMapEntity;
    }

    @JProfiler
    @Override
    public GaodeMapEntity getLocationByAddress(GaodeMapEntity entity) {
        String url = this.applicationProperties.getMapServiceConfig().getUrl() + "/map/geo";

        MapCmd mapCmd = new MapCmd();
        mapCmd.setTraceId(UUID.randomUUID().toString());
        mapCmd.setTenantId(CommandContextHolder.getTenantId());
        mapCmd.setApi("aMap");
        mapCmd.setAddress(entity.getAddress());

        Map<String, String> headers = new HashMap<>();
        headers.put("secret", this.applicationProperties.getMapServiceConfig().getSecret());


        String response = RestTemplateUtils.postJson(restTemplate, url, mapCmd, headers);

        if (log.isInfoEnabled()) {
            log.info("地址转经纬度 traceId={} mapCmd={}  response={}", mapCmd.getTraceId(), JsonUtils.toJson(mapCmd), response);
        }

        Result<Location> rpcResult = JsonUtils.fromJson(response, new TypeReference<>() {
        });

        Assert.notNull(rpcResult, MsgCodeEnum.RPC_INVOKE_EXCEPTION, "地址转经纬度为null");
        Assert.isTrue(rpcResult.isSuccess(), MsgCodeEnum.RPC_INVOKE_EXCEPTION, "地址转经纬度失败:" + rpcResult.getMsg());
        GaodeMapEntity gaodeMapEntity = new GaodeMapEntity();
        Location location = ResultHelper.getResultData(rpcResult);
        gaodeMapEntity.setDimension(location.getLatitude()).setLongitude(location.getLongitude());
        return gaodeMapEntity;
    }
}
