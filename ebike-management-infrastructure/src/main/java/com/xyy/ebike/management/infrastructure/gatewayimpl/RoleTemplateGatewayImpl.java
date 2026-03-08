package com.xyy.ebike.management.infrastructure.gatewayimpl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.xyy.common.utils.ConvertorHelper;
import com.xyy.dto.PageDTO;
import com.xyy.ebike.management.infrastructure.gatewayimpl.database.dataobject.RoleTemplateDO;
import com.xyy.ebike.management.domain.entity.RoleEntity;
import com.xyy.ebike.management.domain.gateway.RoleTemplateGateway;
import com.xyy.ebike.management.infrastructure.convertor.PageConvertorHelper;
import com.xyy.ebike.management.infrastructure.gatewayimpl.database.mapper.RoleTemplateMapper;
import com.xyy.profile.annotation.JProfiler;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * @author liu'li'yi
 * @description
 * @date 2021/11/2 10:40
 */
@Service
public class RoleTemplateGatewayImpl implements RoleTemplateGateway {

    @Autowired
    private RoleTemplateMapper roleTemplateMapper;

    @JProfiler
    @Override
    public List<RoleEntity> getList() {
        List<RoleTemplateDO> doList = roleTemplateMapper.selectList(new QueryWrapper<>());
        return ConvertorHelper.convert(doList, RoleEntity.class);
    }

    @JProfiler
    @Override
    public Integer create(RoleEntity entity) {
        return roleTemplateMapper.insert(ConvertorHelper.copyProperties(entity, RoleTemplateDO.class));
    }

    @JProfiler
    @Override
    public Integer update(RoleEntity entity) {
        return roleTemplateMapper.updateById(ConvertorHelper.copyProperties(entity, RoleTemplateDO.class));
    }

    @JProfiler
    @Override
    public Integer delete(Long id) {
        return roleTemplateMapper.deleteById(id);
    }

    @JProfiler
    @Override
    public PageDTO<RoleEntity> getPageList(Integer pageNum, Integer pageSize) {
        Page<RoleTemplateDO> doPage = roleTemplateMapper.selectPage(new Page(pageNum, pageSize), null);
        return PageConvertorHelper.convert(doPage, RoleEntity.class);
    }

    @JProfiler
    @Override
    public RoleEntity getById(Long id) {
        RoleTemplateDO templateDO = roleTemplateMapper.selectById(id);
        return ConvertorHelper.copyProperties(templateDO, RoleEntity.class);
    }
}
