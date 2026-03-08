package com.xyy.ebike.management.app;

import com.xyy.dto.PageDTO;
import com.xyy.ebike.management.api.clientobject.RoleTemplateCO;
import com.xyy.ebike.management.api.dto.RoleTemplateCmd;
import com.xyy.ebike.management.api.query.RoleTemplatePageQuery;

/**
 * <p>
 * 角色模板表 服务类
 * </p>
 *
 * @author liu'li'yi
 * @since 2021-11-01
 */
public interface RoleTemplateService {

    /**
     * 创建角色模板
     * @param cmd
     * @return
     */
    Integer create(RoleTemplateCmd cmd);

    /**
     * 更新角色模板
     * @param cmd
     * @return
     */
    Integer update(RoleTemplateCmd cmd);

    /**
     * 删除角色模板
     * @param id
     * @return
     */
    Integer delete(Long id);

    /**
     * 角色模板分页列表
     * @param query
     * @return
     */
    PageDTO<RoleTemplateCO> getPageList(RoleTemplatePageQuery query);

    /**
     * 根据id获取角色模板
     * @param id
     * @return
     */
    RoleTemplateCO getById(Long id);
}
