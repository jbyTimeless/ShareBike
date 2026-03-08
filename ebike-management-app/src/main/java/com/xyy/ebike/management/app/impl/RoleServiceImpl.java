package com.xyy.ebike.management.app.impl;

import com.xyy.common.utils.CommandContextHolder;
import com.xyy.common.utils.ConvertorHelper;
import com.xyy.dto.PageDTO;
import com.xyy.ebike.management.api.clientobject.RoleCO;
import com.xyy.ebike.management.api.clientobject.RoleManagementCO;
import com.xyy.ebike.management.api.dto.BaseCmd;
import com.xyy.ebike.management.api.dto.RoleBatchUpdateCmd;
import com.xyy.ebike.management.api.dto.RoleCmd;
import com.xyy.ebike.management.api.query.RolePageQuery;
import com.xyy.ebike.management.app.RoleService;
import com.xyy.ebike.management.common.config.ApplicationProperties;
import com.xyy.ebike.management.common.constant.ManagementMsgCode;
import com.xyy.ebike.management.domain.entity.RoleEntity;
import com.xyy.ebike.management.domain.gateway.RoleGateway;
import com.xyy.ebike.management.domain.gateway.UserGateway;
import com.xyy.ebike.management.domain.query.RoleDomainPageQuery;
import com.xyy.exception.BizException;
import com.xyy.profile.annotation.JProfiler;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.List;
import java.util.Map;

/**
 * <p>
 * 角色表 服务实现类
 * </p>
 *
 * @author liu'li'yi
 * @since 2021-11-01
 */
@Service
public class RoleServiceImpl implements RoleService {

    @Resource
    private RoleGateway roleGateway;

    @Resource
    private UserGateway userGateway;

    @Resource
    private ApplicationProperties applicationProperties;

    @JProfiler
    @Override
    public Boolean create(RoleCmd cmd) {
        // 分部可以新增角色，但是不能新增总部角色
        if (!applicationProperties.isRootTenant(CommandContextHolder.getTenantId()) && applicationProperties.isRootTenant(cmd.getSubTenantId())) {
            throw new BizException(ManagementMsgCode.NOT_ROOT_TENANT);
        }
        roleGateway.create(ConvertorHelper.copyProperties(cmd, RoleEntity.class));
        return true;
    }

    @JProfiler
    @Override
    public Boolean update(RoleCmd cmd) {
        if (!applicationProperties.isRootTenant(CommandContextHolder.getTenantId()) && applicationProperties.isRootTenant(cmd.getSubTenantId())) {
            throw new BizException(ManagementMsgCode.NOT_ROOT_TENANT);
        }
        return roleGateway.update( ConvertorHelper.copyProperties(cmd, RoleEntity.class));
    }

    @JProfiler
    @Override
    public Integer delete(Long id) {
        return roleGateway.delete(id);
    }

    @JProfiler
    @Override
    public PageDTO<RoleCO> getPageList(RolePageQuery query) {
        PageDTO<RoleCO> roleCOPageDTO = ConvertorHelper.convert(roleGateway.getPageList(ConvertorHelper.copyProperties(query, RoleDomainPageQuery.class)), RoleCO.class);
        Map<Long, Integer> countMap = userGateway.getCountByRoleId();
        roleCOPageDTO.getList().forEach(roleCO -> {
            roleCO.setMemberNum(countMap.get(roleCO.getId()));
        });
        return roleCOPageDTO;
    }

    @JProfiler
    @Override
    public RoleCO select(Long id) {
        return ConvertorHelper.copyProperties(roleGateway.select(id), RoleCO.class);
    }

    @Override
    public Integer batchUpdate(RoleBatchUpdateCmd cmd) {
        return roleGateway.batchUpdate(cmd.getIds(),cmd.getType());
    }

    @JProfiler
    @Override
    public List<RoleCO> list(RoleCmd cmd) {
        return ConvertorHelper.convert(roleGateway.list(ConvertorHelper.copyProperties(cmd, RoleEntity.class)), RoleCO.class);
    }

    @Override
    public Boolean disableEnabled(RoleCmd cmd) {
        return roleGateway.disableEnabled(cmd.getId());
    }

    @Override
    public List<RoleCO> appList(RoleCmd cmd) {
        return ConvertorHelper.convert(roleGateway.appList(ConvertorHelper.copyProperties(cmd, RoleEntity.class)), RoleCO.class);
    }

    @Override
    public List<RoleManagementCO> management(RoleCmd cmd) {
        return ConvertorHelper.convert(roleGateway.management(ConvertorHelper.copyProperties(cmd, RoleEntity.class)), RoleManagementCO.class);
    }

    @Override
    public RoleCO getRootRole(BaseCmd cmd) {
        RoleEntity rootRole = roleGateway.getRootRole();
        return ConvertorHelper.copyProperties(rootRole,RoleCO.class);
    }


}
