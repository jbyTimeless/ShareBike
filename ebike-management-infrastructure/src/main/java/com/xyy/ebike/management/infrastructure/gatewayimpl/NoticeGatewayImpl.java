package com.xyy.ebike.management.infrastructure.gatewayimpl;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.fastjson.TypeReference;
import com.xyy.common.utils.CommandContextHolder;
import com.xyy.dto.PageDTO;
import com.xyy.dto.Result;
import com.xyy.ebike.management.domain.entity.NoticeEntity;
import com.xyy.ebike.management.domain.gateway.NoticeGateway;
import com.xyy.ebike.management.infrastructure.config.properties.TenantManageProperties;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Repository;
import org.springframework.web.client.RestTemplate;

import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

/**
 * Created with IntelliJ IDEA.
 *
 * @Author: Tian Yu
 * @Date: 2022/09/16/18:02
 * @Description: des
 */
@Repository
@Slf4j
public class NoticeGatewayImpl implements NoticeGateway {

    private static HttpHeaders header = null;
    private final RestTemplate restTemplate;
    private final TenantManageProperties tenantManageProperties;

    public NoticeGatewayImpl(RestTemplate restTemplate, TenantManageProperties tenantManageProperties) {
        this.restTemplate = restTemplate;
        this.tenantManageProperties = tenantManageProperties;
        header = new HttpHeaders();
        header.set("Content-type", "application/json");
    }

    @Override
    public PageDTO<NoticeEntity> getPage(Integer pageNum, Integer pageSize) {
        Map<String, Object> paramMap = new HashMap<>();
        paramMap.put("pageNum", pageNum);
        paramMap.put("pageSize", pageSize);
        paramMap.put("status", 2);  // 查询已发布的公告
        paramMap.put("traceId", CommandContextHolder.getCommandContext().getTraceId());
        HttpEntity<String> requestEntity = new HttpEntity<>(JSON.toJSONString(paramMap), header);
        String url = tenantManageProperties.getDomain() + tenantManageProperties.getPagePath();
        try {
            ResponseEntity<Result> response = restTemplate.exchange(url, HttpMethod.POST, requestEntity, Result.class);
            if(Objects.requireNonNull(response.getBody()).isSuccess()){
                Object body = Objects.requireNonNull(response.getBody()).getData();
                return JSON.parseObject(JSON.toJSONString(body), new TypeReference<PageDTO<NoticeEntity>>(){});
            }else {
                log.error("notice getPage pin={}, error={}", CommandContextHolder.getPin(), response.getBody().getMsg());
                return new PageDTO<NoticeEntity>();
            }
        }catch (Exception e){
            log.error("notice getPage pin={}, error={}", CommandContextHolder.getPin(), e.getMessage());
            return new PageDTO<NoticeEntity>();
        }

    }

    @Override
    public NoticeEntity detail(Long noticeId) {
        Map<String, Object> paramMap = new HashMap<>();
        paramMap.put("id", noticeId);
        paramMap.put("traceId", CommandContextHolder.getCommandContext().getTraceId());
        HttpEntity<String> requestEntity = new HttpEntity<>(JSON.toJSONString(paramMap), header);
        String url = tenantManageProperties.getDomain() + tenantManageProperties.getDetailPath();
        try {
            ResponseEntity<Result> response = restTemplate.exchange(url, HttpMethod.POST, requestEntity, Result.class);
            if(Objects.requireNonNull(response.getBody()).isSuccess()){
                Object body = Objects.requireNonNull(response.getBody()).getData();
                return JSONObject.parseObject(JSON.toJSONString(body), NoticeEntity.class);
            }else {
                log.error("notice getPage pin={}, error={}", CommandContextHolder.getPin(), response.getBody().getMsg());
                return new NoticeEntity();
            }
        }catch (Exception e){
            log.error("notice getPage pin={}, error={}", CommandContextHolder.getPin(), e.getMessage());
            return new NoticeEntity();
        }
    }

    @Override
    public void click(Long noticeId) {
        Map<String, Object> paramMap = new HashMap<>();
        paramMap.put("id", noticeId);
        paramMap.put("traceId", CommandContextHolder.getCommandContext().getTraceId());
        HttpEntity<String> requestEntity = new HttpEntity<>(JSON.toJSONString(paramMap), header);
        String url = tenantManageProperties.getDomain() + tenantManageProperties.getClickPath();
        try {
            restTemplate.exchange(url, HttpMethod.POST, requestEntity, Result.class);
        }catch (Exception e){
            log.error("notice getPage pin={}, error={}", CommandContextHolder.getPin(), e.getMessage());
        }
    }
}
