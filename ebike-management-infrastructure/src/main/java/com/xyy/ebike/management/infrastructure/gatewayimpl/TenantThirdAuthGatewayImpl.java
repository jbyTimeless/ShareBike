package com.xyy.ebike.management.infrastructure.gatewayimpl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.xyy.common.utils.CommandContextHolder;
import com.xyy.common.utils.ConvertorHelper;
import com.xyy.dto.PageDTO;
import com.xyy.dto.PageQuery;
import com.xyy.ebike.management.common.constant.ManagementRedisKey;
import com.xyy.ebike.management.common.utils.JsonUtils;
import com.xyy.ebike.management.common.utils.StringUtils;
import com.xyy.ebike.management.domain.entity.TenantThirdAuthEntity;
import com.xyy.ebike.management.domain.gateway.TenantThirdAuthGateway;
import com.xyy.ebike.management.infrastructure.gatewayimpl.database.dataobject.TenantThirdAuth;
import com.xyy.ebike.management.infrastructure.gatewayimpl.database.mapper.TenantThirdAuthMapper;
import com.xyy.profile.annotation.JProfiler;
import com.xyy.redis.RedisMapper;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.List;
import java.util.concurrent.TimeUnit;

@Service
public class TenantThirdAuthGatewayImpl implements TenantThirdAuthGateway {

    @Resource
    private TenantThirdAuthMapper tenantThirdAuthMapper;

    @Resource
    private RedisMapper redisMapper;

    @JProfiler
    @Override
    public void insert(TenantThirdAuthEntity entity) {
        if (entity == null) {
            return;
        }
        TenantThirdAuth tenantThirdAuth = ConvertorHelper.copyProperties(entity, TenantThirdAuth.class);
        this.tenantThirdAuthMapper.insert(tenantThirdAuth);
    }

    @JProfiler
    @Override
    public TenantThirdAuthEntity queryTenantThirdAuthByTenantId(String tenantId) {
        if (StringUtils.isEmpty(tenantId)) {
            return null;
        }
        TenantThirdAuth tenantThirdAuth = tenantThirdAuthMapper.selectOne(new LambdaQueryWrapper<TenantThirdAuth>().eq(TenantThirdAuth::getTenantId, tenantId));
        TenantThirdAuthEntity tenantThirdAuthEntity = ConvertorHelper.copyProperties(tenantThirdAuth, TenantThirdAuthEntity.class);
        return tenantThirdAuthEntity;
    }

    @JProfiler
    @Override
    public PageDTO<TenantThirdAuthEntity> pageQuery(PageQuery query) {
        if (query == null) {
            return null;
        }
        IPage<TenantThirdAuth> page = tenantThirdAuthMapper.selectPage(ConvertorHelper.convert(query), null);
        PageDTO<TenantThirdAuthEntity> result = ConvertorHelper.convert(page, TenantThirdAuthEntity.class);
        return result;
    }

    @JProfiler
    @Override
    public List<TenantThirdAuthEntity> selectAllList() {
        List<TenantThirdAuth> tenantThirdAuthList = tenantThirdAuthMapper.selectList(null);
        List<TenantThirdAuthEntity> result = ConvertorHelper.convert(tenantThirdAuthList, TenantThirdAuthEntity.class);
        return result;
    }

    @JProfiler
    @Override
    public TenantThirdAuthEntity queryByType(Integer thirdType) {
        String key = ManagementRedisKey.TENANT_THIRD_AUTH_TYPE.format(CommandContextHolder.getTenantId(), thirdType);
        String result = redisMapper.get(key);
        if (StringUtils.isNotEmpty(result)) {
            return JsonUtils.fromJson(result, TenantThirdAuthEntity.class);
        }
        LambdaQueryWrapper<TenantThirdAuth> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(TenantThirdAuth::getThirdType, thirdType).last("limit 1");
        TenantThirdAuthEntity entity = ConvertorHelper.copyProperties(tenantThirdAuthMapper.selectOne(wrapper), TenantThirdAuthEntity.class);
        if (entity != null) {
            redisMapper.set(key, JsonUtils.toJson(entity), 24, TimeUnit.HOURS);
        }
        return ConvertorHelper.copyProperties(tenantThirdAuthMapper.selectOne(wrapper), TenantThirdAuthEntity.class);
    }
}
