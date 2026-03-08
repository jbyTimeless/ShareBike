package com.xyy.ebike.management.app.impl;

import com.xyy.common.utils.ConvertorHelper;
import com.xyy.dto.PageDTO;
import com.xyy.ebike.management.api.clientobject.RoleTemplateCO;
import com.xyy.ebike.management.api.dto.RoleTemplateCmd;
import com.xyy.ebike.management.api.query.RoleTemplatePageQuery;
import com.xyy.ebike.management.app.RoleTemplateService;
import com.xyy.ebike.management.domain.entity.RoleEntity;
import com.xyy.ebike.management.domain.gateway.RoleTemplateGateway;
import com.xyy.profile.annotation.JProfiler;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * <p>
 * 角色模板表 服务实现类
 * </p>
 *
 * @author liu'li'yi
 * @since 2021-11-01
 */
@Service
public class RoleTemplateServiceImpl implements RoleTemplateService {

    @Autowired
    private RoleTemplateGateway roleTemplateGateway;

    @JProfiler
    @Override
    public Integer create(RoleTemplateCmd cmd) {
        return roleTemplateGateway.create(ConvertorHelper.copyProperties(cmd, RoleEntity.class));
    }

    @JProfiler
    @Override
    public Integer update(RoleTemplateCmd cmd) {
        return roleTemplateGateway.update(ConvertorHelper.copyProperties(cmd, RoleEntity.class));
    }

    @JProfiler
    @Override
    public Integer delete(Long id) {
        return roleTemplateGateway.delete(id);
    }

    @JProfiler
    @Override
    public PageDTO<RoleTemplateCO> getPageList(RoleTemplatePageQuery query) {
        PageDTO<RoleEntity> entityPageDTO = roleTemplateGateway.getPageList(query.getPageNum(), query.getPageSize());
        return ConvertorHelper.convert(entityPageDTO, RoleTemplateCO.class);
    }

    @JProfiler
    @Override
    public RoleTemplateCO getById(Long id) {
        return ConvertorHelper.copyProperties(roleTemplateGateway.getById(id), RoleTemplateCO.class);
    }
}
