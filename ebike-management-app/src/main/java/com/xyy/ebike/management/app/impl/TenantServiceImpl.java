package com.xyy.ebike.management.app.impl;

import com.xyy.common.utils.Assert;
import com.xyy.common.utils.CommandContextHolder;
import com.xyy.common.utils.ConvertorHelper;
import com.xyy.common.utils.JsonUtils;
import com.xyy.dto.PageDTO;
import com.xyy.ebike.management.api.clientobject.TenantCo;
import com.xyy.ebike.management.api.dto.*;
import com.xyy.ebike.management.api.dto.*;
import com.xyy.ebike.management.api.query.PageQueryTenantQry;
import com.xyy.ebike.management.api.query.QueryAllTenantQry;
import com.xyy.ebike.management.app.TenantService;
import com.xyy.ebike.management.common.config.ApplicationProperties;
import com.xyy.ebike.management.common.constant.ManagementMsgCode;
import com.xyy.ebike.management.common.constant.ManagementRedisKey;
import com.xyy.ebike.management.common.enums.TenantTypeEnum;
import com.xyy.ebike.management.domain.entity.PhoneTenantEntity;
import com.xyy.ebike.management.domain.entity.TenantEntity;
import com.xyy.ebike.management.domain.gateway.TenantGateway;
import com.xyy.ebike.management.domain.gateway.UserGateway;
import com.xyy.ebike.management.domain.query.TenantDomianPageQuery;
import com.xyy.redis.RedisMapper;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.stream.Collectors;

/**
 * @Description TODO
 * @Author HU WEI
 * Date 2021/12/4 23:22
 */
@Service
@Slf4j
public class TenantServiceImpl implements TenantService {

    @Autowired
    private TenantGateway tenantGateway;

    @Autowired
    private UserGateway userGateway;

    @Autowired
    private ApplicationProperties applicationProperties;

    @Autowired
    private RedisMapper redisMapper;



    @Override
    public TenantCo createTenant(CreateTenantCmd createTenantCmd) {
        Assert.isTrue(applicationProperties.isRootTenant(CommandContextHolder.getTenantId()), ManagementMsgCode.NOT_ROOT_TENANT);
        if (createTenantCmd == null) {
            return null;
        }
        TenantEntity tenant = ConvertorHelper.copyProperties(createTenantCmd, TenantEntity.class);
        tenantGateway.add(tenant);
        TenantCo result = ConvertorHelper.copyProperties(tenant, TenantCo.class);
        return result;
    }

    @Override
    public TenantCo queryTenantByDomain(String domain) {
        if (StringUtils.isEmpty(domain)) {
            return null;
        }
        TenantEntity tenant = tenantGateway.queryTenantByDomain(domain);
        TenantCo result = ConvertorHelper.copyProperties(tenant, TenantCo.class);
        return result;
    }

    @Override
    public TenantCo queryTenantByTenantId(String tenantId) {
        if (StringUtils.isEmpty(tenantId)) {
            return null;
        }
        TenantEntity tenant = tenantGateway.queryTenantByTenantId(tenantId);
        TenantCo result = ConvertorHelper.copyProperties(tenant, TenantCo.class);
        return result;
    }

    @Override
    public PageDTO<TenantCo> pageQuery(PageQueryTenantQry query) {
        if (query == null) {
            return null;
        }
        TenantDomianPageQuery tenantDomianPageQuery = ConvertorHelper.copyProperties(query, TenantDomianPageQuery.class);
        PageDTO<TenantEntity> page = tenantGateway.pageQuery(tenantDomianPageQuery);
        PageDTO<TenantCo> result = ConvertorHelper.convert(page, TenantCo.class);
        Map<String, Integer> countMap = userGateway.getCountByTenantId();
        result.getList().forEach(e -> {
            e.setMemberNum(countMap.get(e.getTenantId()));
        });
        return result;
    }

    @Override
    public List<TenantCo> queryAll(QueryAllTenantQry query) {
        List<TenantEntity> tenantList = tenantGateway.selectAllList();
        if (query.getIzFilterRootTenant() != null && query.getIzFilterRootTenant()) {
            // 过滤root租户
            tenantList = tenantList.stream().filter(tenant -> !applicationProperties.isRootTenant(tenant.getTenantId())).collect(Collectors.toList());
        }
        if (!applicationProperties.isRootTenant(CommandContextHolder.getTenantId())) {
            // 使用分部ID进来的请求，只能查询到自己的分部
            tenantList = tenantList.stream().filter(tenant -> StringUtils.equals(tenant.getTenantId(), CommandContextHolder.getTenantId())).collect(Collectors.toList());
        }
        // 特殊过滤
        if (!userGateway.isSuperRoot(CommandContextHolder.getPin())) {
            tenantList = tenantList.stream().filter(tenant -> !Objects.equals(tenant.getType(), TenantTypeEnum.SHARE_SUB_HIDE.getCode())).collect(Collectors.toList());
        }
        List<TenantCo> result = ConvertorHelper.convert(tenantList, TenantCo.class);
        return result;
    }

    @Override
    public List<TenantCo> getAllSubTenant(BaseCmd cmd) {
        List<TenantEntity> tenantList = tenantGateway.selectAllList();
        tenantList = tenantList.stream().filter(tenant -> !applicationProperties.isRootTenant(tenant.getTenantId())).collect(Collectors.toList());
        List<TenantCo> result = ConvertorHelper.convert(tenantList, TenantCo.class);
        return result;
    }

    @Override
    public List<SimpleTenantCO> selectPhoneTenants(String phone, String password) {
        if (StringUtils.isEmpty(phone)) {
            return null;
        }
        List<PhoneTenantEntity> phoneTenants = this.userGateway.selectPhoneTenants(phone, password);
        if (phoneTenants == null || phoneTenants.isEmpty()) {
            return null;
        }
        List<SimpleTenantCO> list = ConvertorHelper.convert(phoneTenants, SimpleTenantCO.class);
        return list;
    }

    @Override
    public Boolean update(TenantUpdateCmd cmd) {
        Assert.isTrue(applicationProperties.isRootTenant(CommandContextHolder.getTenantId()), ManagementMsgCode.NOT_ROOT_TENANT);
        return tenantGateway.update(ConvertorHelper.copyProperties(cmd, TenantEntity.class));
    }

    @Override
    public AppConfigCO selectAppConfig(String tenantId) {
        if (StringUtils.isEmpty(tenantId)) {
            return null;
        }
        try {
            String key = ManagementRedisKey.APP_CONFIG.format(tenantId);
            String configJson = redisMapper.get(key);
            log.info("查询AppConfig key={} value={}", key, configJson);
            if (StringUtils.isEmpty(configJson)) {
                return null;
            }
            AppConfigCO appConfig = JsonUtils.fromJson(configJson, AppConfigCO.class);
            return appConfig;
        } catch (Exception e) {
            log.error("查询APP配置异常", e);
            return null;
        }
    }

    @Override
    public void setAppConfig(String tenantId, String json) {
        String key = ManagementRedisKey.APP_CONFIG.format(tenantId);
        redisMapper.set(key, json);
    }

    @Override
    public List<String> ignore(BaseCmd cmd) {
        if (userGateway.isSuperRoot(CommandContextHolder.getPin())) {
            return new ArrayList<>();
        }
        List<TenantEntity> tenantList = tenantGateway.selectHideShare();
        return Optional.ofNullable(tenantList).orElse(new ArrayList<>()).stream().map(TenantEntity::getTenantId).collect(Collectors.toList());
    }
}
