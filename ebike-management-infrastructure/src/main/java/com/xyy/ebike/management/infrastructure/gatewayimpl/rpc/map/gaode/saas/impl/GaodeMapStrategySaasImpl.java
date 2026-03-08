package com.xyy.ebike.management.infrastructure.gatewayimpl.rpc.map.gaode.saas.impl;

import com.alibaba.fastjson.JSONObject;
import com.xyy.common.constant.MsgCodeEnum;
import com.xyy.common.utils.ResultHelper;
import com.xyy.dto.Result;
import com.xyy.ebike.management.domain.entity.GaodeMapEntity;
import com.xyy.ebike.management.infrastructure.gatewayimpl.rpc.map.gaode.GaodeMapStrategy;
import com.xyy.exception.BizException;
import com.xyy.profile.annotation.JProfiler;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.cloud.context.config.annotation.RefreshScope;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import javax.annotation.Resource;

/**
 * @author chenll
 * @version 1.0.0
 * @ClassName GaodeMapStrategySaasImpl.java
 * @Description
 * @createTime 2021年12月30日 11:16:00
 */
@Service
@Slf4j
@RefreshScope
public class GaodeMapStrategySaasImpl implements GaodeMapStrategy {

    @Resource
    private RestTemplate restTemplate;

    @Value("${xyy.map.gaode.url}")
    private String url;

    @Value("${xyy.map.enabled}")
    private boolean enabled;

    @JProfiler
    @Override
    public GaodeMapEntity getAddressByLocation(GaodeMapEntity entity) {
        log.info("高德通过经纬度查询位置信息服务开始...");
        HttpHeaders httpHeaders = new HttpHeaders();
        httpHeaders.set("Content-type", "application/json");

//        HttpEntity<Object> requestEntity = new HttpEntity<>(JSONObject.toJSON(dto), httpHeaders);
        Result result = ResultHelper.success(null);
        if (enabled) {
            log.info("调用中台【高德】逆地址解析服务...");
            result = restTemplate.getForObject(url+entity.getLongitude()+"/"+entity.getDimension(), Result.class);
        }
        if (result.isSuccess()) {
            log.info("通过经纬度查询位置信息成功");
            return (GaodeMapEntity)result.getData();
        } else {
            log.error("通过经纬度查询位置信息失败：{}", result.getMsg());
            throw new BizException(MsgCodeEnum.EXCEPTION, "逆地址解析失败");
        }
    }

    @JProfiler
    @Override
    public GaodeMapEntity getLocationByAddress(GaodeMapEntity entity) {
        log.info("高德通过位置信息查询经纬度服务开始...");
        HttpHeaders httpHeaders = new HttpHeaders();
        httpHeaders.set("Content-type", "application/json");

        HttpEntity<Object> requestEntity = new HttpEntity<>(JSONObject.toJSON(entity), httpHeaders);
        Result result = ResultHelper.success(null);
        if (enabled) {
            log.info("调用中台【高德】通过位置信息查询经纬度服务...");
            result = restTemplate.exchange(url+"/address", HttpMethod.POST, requestEntity, Result.class).getBody();
        }
        if (result.isSuccess()) {
            log.info("通过位置信息查询经纬度成功");
            return (GaodeMapEntity) result.getData();
        } else {
            log.error("通过位置信息查询经纬度失败：{}", result.getMsg());
            throw new BizException(MsgCodeEnum.EXCEPTION, "逆地址解析失败");
        }
    }
}
