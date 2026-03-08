package com.xyy.ebike.management.domain.gateway;

import com.xyy.dto.PageDTO;
import com.xyy.ebike.management.domain.entity.RoleEntity;

import java.util.List;

/**
 * @author liu'li'yi
 * @description
 * @date 2021/11/2 10:39
 */
public interface RoleTemplateGateway {
    /**
     * 获取角色模板列表
     * @return
     */
    List<RoleEntity> getList();

    /**
     * 创建角色模板
     * @param entity
     * @return
     */
    Integer create(RoleEntity entity);

    /**
     * 更新角色模板
     * @param entity
     * @return
     */
    Integer update(RoleEntity entity);

    /**
     * 删除角色模板
     * @param id
     * @return
     */
    Integer delete(Long id);

    /**
     * 角色模板分页列表
     * @param pageNum
     * @param pageSize
     * @return
     */
    PageDTO<RoleEntity> getPageList(Integer pageNum, Integer pageSize);

    /**
     * 根据id获取角色模板
     * @param id
     * @return
     */
    RoleEntity getById(Long id);
}
