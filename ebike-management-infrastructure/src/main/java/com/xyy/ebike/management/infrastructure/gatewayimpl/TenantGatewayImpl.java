package com.xyy.ebike.management.infrastructure.gatewayimpl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.xyy.common.utils.CommandContextHolder;
import com.xyy.common.utils.ConvertorHelper;
import com.xyy.common.utils.ResultHelper;
import com.xyy.dto.CommandContext;
import com.xyy.dto.PageDTO;
import com.xyy.ebike.fence.api.ServiceAreaApi;
import com.xyy.ebike.fence.api.dto.BaseCommand;
import com.xyy.ebike.fence.api.dto.packing.ServiceAreaCO;
import com.xyy.ebike.management.common.config.ApplicationProperties;
import com.xyy.ebike.management.common.constant.ManagementMsgCode;
import com.xyy.ebike.management.common.enums.TenantTypeEnum;
import com.xyy.ebike.management.common.utils.StringUtils;
import com.xyy.ebike.management.domain.entity.TenantAuthEntity;
import com.xyy.ebike.management.domain.entity.TenantEntity;
import com.xyy.ebike.management.domain.entity.TenantIotPlatformEntity;
import com.xyy.ebike.management.domain.entity.TenantThirdAuthEntity;
import com.xyy.ebike.management.domain.gateway.*;
import com.xyy.ebike.management.domain.query.TenantDomianPageQuery;
import com.xyy.ebike.management.infrastructure.gatewayimpl.database.dataobject.CarIncrementIdDO;
import com.xyy.ebike.management.infrastructure.gatewayimpl.database.dataobject.Tenant;
import com.xyy.ebike.management.infrastructure.gatewayimpl.database.mapper.CarIncrementIdMapper;
import com.xyy.ebike.management.infrastructure.gatewayimpl.database.mapper.TenantMapper;
import com.xyy.exception.BizException;
import com.xyy.profile.annotation.JProfiler;
import com.xyy.ebike.management.domain.gateway.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.stream.Collectors;

/**
 * @author wxd
 * @date 2022-01-04 11:15
 */
@Service
public class TenantGatewayImpl implements TenantGateway {

    @Resource
    private TenantMapper tenantMapper;

    @Resource
    private CarIncrementIdMapper carIncrementIdMapper;

    @Resource
    private VoltagePlanGateway voltagePlanGateway;

    @Resource
    private MsgTemplateGateway msgTemplateGateway;

    @Resource
    private TenantAuthGateway tenantAuthGateway;

    @Resource
    private TenantThirdAuthGateway tenantThirdAuthGateway;

    @Resource
    private TenantIotPlatformGateway tenantIotPlatformGateway;

    @Resource
    private ApplicationProperties applicationProperties;


    @Resource
    private ServiceAreaApi serviceAreaApi;

    @Resource
    private UserGateway userGateway;

    @JProfiler
    @Override
    @Transactional(rollbackFor = Exception.class)
    public TenantEntity add(TenantEntity entity) {
        CommandContext commandContext = CommandContextHolder.getCommandContext();
        String tenantId = entity.getNewTenantId();
        commandContext.setTenantId(tenantId);
        Tenant tenant = ConvertorHelper.copyProperties(entity, Tenant.class);
        if (tenantMapper.selectCount(new LambdaQueryWrapper<Tenant>().eq(Tenant::getTenantId, tenantId)) > 0) {
            throw new BizException(ManagementMsgCode.TENANT_ID_EXIST);
        }
        tenantMapper.insert(tenant);
        // 新增租户认证信息
        TenantAuthEntity tenantAuthEntity = new TenantAuthEntity();
        tenantAuthEntity.setTenantSecret(entity.getTenantSecret());
        tenantAuthEntity.setScope("all");
        tenantAuthEntity.setAuthorizedGrantTypes("password,phone_code,email_code,google,apple,facebook,social_bound_phone,wechat_third_miniapp,wechat_miniapp,refresh_token");
        tenantAuthEntity.setAccessTokenValidity(600);
        tenantAuthEntity.setRefreshTokenValidity(172800);
        tenantAuthEntity.setAutoapprove(0);
        tenantAuthGateway.insert(tenantAuthEntity);
        // 租户IOT平台绑定关系
        TenantIotPlatformEntity tenantIotPlatform = new TenantIotPlatformEntity();
        tenantIotPlatform.setTenantId(tenantId);
        tenantIotPlatform.setIotPlatformAppId(entity.getIotPlatformAppId());
        tenantIotPlatform.setIotPlatformAppSecret(entity.getIotPlatformAppSecret());
        tenantIotPlatform.setIotPlatformAppKey(entity.getIotPlatformAppKey());
        tenantIotPlatformGateway.insert(tenantIotPlatform);
        // 三方认证信息
        TenantThirdAuthEntity tenantThirdAuthEntity = new TenantThirdAuthEntity().setAppId(entity.getAppId()).setAppSecret(entity.getAppSecret()).setThirdType(entity.getThirdType());
        tenantThirdAuthGateway.insert(tenantThirdAuthEntity);
        carIncrementIdMapper.insert(new CarIncrementIdDO().setCarId(100599999L));

        // 新增默认电压方案
        voltagePlanGateway.addDefault();
        // 新增默认消息模板
        msgTemplateGateway.installTemplate(commandContext.getTenantId(), commandContext.getPin(), entity.getSmsSignName());
        CommandContextHolder.clearContext();
        return ConvertorHelper.copyProperties(tenant, TenantEntity.class);
    }

    @JProfiler
    @Override
    public TenantEntity queryTenantByDomain(String domain) {
        if (StringUtils.isEmpty(domain)) {
            return null;
        }
        Tenant tenant = tenantMapper.selectOne(new LambdaQueryWrapper<Tenant>().eq(Tenant::getDomain, domain));
        TenantEntity result = ConvertorHelper.copyProperties(tenant, TenantEntity.class);
        return result;
    }

    @Override
    public TenantEntity queryTenantByTenantId(String tenantId) {
        if (StringUtils.isEmpty(tenantId)) {
            return null;
        }
        Tenant tenant = tenantMapper.selectOne(new LambdaQueryWrapper<Tenant>().eq(Tenant::getTenantId, tenantId));
        TenantEntity result = ConvertorHelper.copyProperties(tenant, TenantEntity.class);
        return result;
    }

    @JProfiler
    @Override
    public PageDTO<TenantEntity> pageQuery(TenantDomianPageQuery query) {
        if (query == null) {
            return null;
        }
        LambdaQueryWrapper<Tenant> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(!applicationProperties.isRootTenant(CommandContextHolder.getTenantId()), Tenant::getTenantId, CommandContextHolder.getTenantId());
        wrapper.like(StringUtils.isNotEmpty(query.getCompanyName()), Tenant::getCompanyName, query.getCompanyName());
        wrapper.like(StringUtils.isNotEmpty(query.getUsername()), Tenant::getUsername, query.getUsername());
        wrapper.in(Tenant::getType, TenantTypeEnum.allShareTenant());
        wrapper.in(Tenant::getType, TenantTypeEnum.allShareTenant());
        // 特殊过滤
        if (!userGateway.isSuperRoot(CommandContextHolder.getPin())) {
            wrapper.ne(Tenant::getType, TenantTypeEnum.SHARE_SUB_HIDE.getCode());
        }
        IPage<Tenant> page = tenantMapper.selectPage(ConvertorHelper.convert(query), wrapper);
        PageDTO<TenantEntity> result = ConvertorHelper.convert(page, TenantEntity.class);
        BaseCommand baseCmd = CommandContextHolder.genParam(BaseCommand.class);
        result.getList().forEach(entity -> {
            baseCmd.getCommandContext().setTenantId(entity.getTenantId());
            List<ServiceAreaCO> serviceList = ResultHelper.getResultData(serviceAreaApi.getServiceAreas(baseCmd));
            entity.setServiceName(serviceList.stream().map(ServiceAreaCO::getName).toArray(String[]::new));
        });
        return result;
    }

    @JProfiler
    @Override
    public List<TenantEntity> selectAllList() {
        LambdaQueryWrapper<Tenant> wrapper = new LambdaQueryWrapper<>();
        wrapper.in(Tenant::getType, TenantTypeEnum.allShareTenant());
        List<Tenant> tenantList = tenantMapper.selectList(wrapper);
        List<TenantEntity> result = ConvertorHelper.convert(tenantList, TenantEntity.class);
        return result;
    }

    @Override
    public Boolean update(TenantEntity entity) {
        tenantMapper.updateById(ConvertorHelper.copyProperties(entity, Tenant.class));
        return true;
    }

    @Override
    public Map<String, String> selectTenant() {
        List<TenantEntity> tenantList = selectAllList();
        return tenantList.stream().collect(Collectors.toMap(TenantEntity::getTenantId, TenantEntity::getTenantName, (k, v) -> k));
    }

    @Override
    public List<TenantEntity> selectHideShare() {
        List<TenantEntity> tenantList = selectAllList();
        return tenantList.stream().filter(tenant -> Objects.equals(tenant.getType(), TenantTypeEnum.SHARE_SUB_HIDE.getCode())).collect(Collectors.toList());
    }
}
