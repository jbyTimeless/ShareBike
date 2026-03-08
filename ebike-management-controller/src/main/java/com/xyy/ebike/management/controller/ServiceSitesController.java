package com.xyy.ebike.management.controller;

import com.xyy.common.utils.Assert;
import com.xyy.common.utils.JsonUtils;
import com.xyy.common.utils.ResultHelper;
import com.xyy.dto.PageDTO;
import com.xyy.dto.Result;
import com.xyy.ebike.management.api.ServiceSitesApi;
import com.xyy.ebike.management.api.dataobject.ServiceSitesDO;
import com.xyy.ebike.management.api.dto.ServiceSitesCmd;
import com.xyy.ebike.management.api.dto.ServiceSitesPageQuery;
import com.xyy.ebike.management.api.vo.ServiceSitesVo;
import com.xyy.ebike.management.app.IServiceSitesService;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Stack;

@RestController
public class ServiceSitesController implements ServiceSitesApi {

    @Autowired
    private IServiceSitesService serviceSitesService;

    @Override
    public Result<Void> saveOrUpdate(ServiceSitesCmd cmd) {
        Assert.notNull(cmd);
        if (cmd.getId() != null
                && cmd.getFatherId() != null
                && cmd.getId().equals(cmd.getFatherId())) {
            return ResultHelper.exception("不能将站点设置为自己的父节点");
        }
        if(cmd.getFatherId() != null
                && !serviceSitesService.lambdaQuery()
                    .eq(ServiceSitesDO::getId, cmd.getFatherId())
                    .isNull(ServiceSitesDO::getDeletedAt)
                    .exists()) {
            // 验证父节点是否存在
            return ResultHelper.exception("父节点不存在");
        }
        ServiceSitesDO serviceSitesDO = new ServiceSitesDO();
        BeanUtils.copyProperties(cmd, serviceSitesDO);
        LocalDateTime now = LocalDateTime.now();
        serviceSitesDO.setUpdatedAt(now);
        if(cmd.getImgUrlList() != null && !cmd.getImgUrlList().isEmpty()){
            // 将图片列表转换为JSON字符串
            String imgUrlListJson = JsonUtils.toJson(cmd.getImgUrlList());
            serviceSitesDO.setImgUrls(imgUrlListJson);
        } else {
            serviceSitesDO.setImgUrls(null);
        }
        if(cmd.getId() != null){
            if(serviceSitesService.getById(cmd.getId()) == null) {
                return ResultHelper.exception("未找到该站点");
            }
        } else {
            serviceSitesDO.setCreatedAt(now);
            serviceSitesDO.setDeletedAt(null);
        }
        serviceSitesService.saveOrUpdate(serviceSitesDO);
        return ResultHelper.success();
    }

    @Override
    public Result<Void> delete(ServiceSitesCmd cmd) {
        return serviceSitesService.delete(cmd);
    }

    @Override
    public Result<PageDTO<ServiceSitesVo>> page(ServiceSitesPageQuery pageQuery) {
        if(pageQuery == null){
            return ResultHelper.exception("查询条件不能为空");
        }
        PageDTO<ServiceSitesVo> pageDTO = serviceSitesService.getSitesPage(pageQuery);
        if(pageDTO == null){
            return ResultHelper.exception("未找到该配置");
        }
        // 使用迭代方式替代递归，提高性能
        setChildrenIteratively(pageDTO.getList());
        return ResultHelper.success(pageDTO);
    }

    @Override
    public Result<ServiceSitesVo> getById(ServiceSitesCmd cmd) {
        Assert.notNull(cmd);
        Assert.notNull(cmd.getId(), null, "id不能为空");
        ServiceSitesDO serviceSitesDO = serviceSitesService.lambdaQuery()
                .eq(ServiceSitesDO::getId, cmd.getId())
                .isNull(ServiceSitesDO::getDeletedAt)
                .one();
        if (serviceSitesDO == null) {
            return ResultHelper.exception("未找到该站点");
        }
        List<ServiceSitesVo> serviceSitesVo = new ArrayList<>();
        ServiceSitesVo vo = new ServiceSitesVo();
        BeanUtils.copyProperties(serviceSitesDO, vo);
        serviceSitesVo.add(vo);
        setChildrenIteratively(serviceSitesVo);
        return ResultHelper.success(serviceSitesVo.get(0));
    }

    private void setChildrenIteratively(List<ServiceSitesVo> list) {
        if (list == null || list.isEmpty()) {
            return;
        }

        // 使用栈来模拟递归过程
        Stack<ServiceSitesVo> stack = new Stack<>();

        // 先将所有根节点入栈
        for (ServiceSitesVo entityVo : list) {
            stack.push(entityVo);
        }

        // 处理栈中的所有节点
        while (!stack.isEmpty()) {
            ServiceSitesVo current = stack.pop();

            // 获取当前实体的直接子节点
            List<ServiceSitesVo> children = serviceSitesService.getChildren(current.getId());
            current.setChildren(children);

            // 将子节点入栈，继续处理它们的子节点
            if (children != null && !children.isEmpty()) {
                for (ServiceSitesVo child : children) {
                    stack.push(child);
                }
            }
        }
    }
}
