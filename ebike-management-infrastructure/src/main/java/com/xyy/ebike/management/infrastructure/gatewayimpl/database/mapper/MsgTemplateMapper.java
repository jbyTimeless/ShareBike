package com.xyy.ebike.management.infrastructure.gatewayimpl.database.mapper;

import com.baomidou.mybatisplus.annotation.InterceptorIgnore;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.xyy.ebike.management.infrastructure.gatewayimpl.database.dataobject.MsgTemplateDO;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;

/**
 * <p>
 * 消息模板表 Mapper 接口
 * </p>
 *
 * @author liu'li'yi
 * @since 2021-10-27
 */
@Mapper
public interface MsgTemplateMapper extends BaseMapper<MsgTemplateDO> {

    /**
     * @return
     */
    @Select("select type,mode, name, content, template_code, sign_name, template_params, remark from t_management_msg_template where tenant_id = 0")
    @InterceptorIgnore(tenantLine = "true")
    List<MsgTemplateDO> getTemplateByTenantId();

    /**
     * 新增消息模板
     *
     * @param templateDO 消息模板实体
     * @param tenantId   租户id
     * @param pin        userPin
     * @param id         id
     */
    @Insert("INSERT INTO t_management_msg_template (id,tenant_id, type,mode, name, content, template_code, sign_name, template_params, remark, created_pin, created_at, updated_pin, updated_at)" +
            "VALUES (#{id},#{tenant}, #{templateDO.type},#{templateDO.mode}, #{templateDO.name}, #{templateDO.content}, #{templateDO.templateCode}, #{templateDO.signName}, #{templateDO.templateParams}, #{templateDO.remark}" +
            ", #{pin}, NOW(), #{pin}, NOW())")
    @InterceptorIgnore(tenantLine = "true")
    void insertTemplate(@Param("templateDO") MsgTemplateDO templateDO, @Param("tenant") String tenantId, @Param("pin") String pin,
                        @Param("id") Long id);
}
