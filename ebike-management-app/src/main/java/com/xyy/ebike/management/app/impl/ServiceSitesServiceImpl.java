package com.xyy.ebike.management.app.impl;

import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.OrderItem;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.xyy.common.utils.Assert;
import com.xyy.common.utils.ResultHelper;
import com.xyy.dto.PageDTO;
import com.xyy.dto.Result;
import com.xyy.ebike.management.api.dataobject.ServiceSitesDO;
import com.xyy.ebike.management.api.dto.ServiceSitesCmd;
import com.xyy.ebike.management.api.dto.ServiceSitesPageQuery;
import com.xyy.ebike.management.api.vo.ServiceSitesVo;
import com.xyy.ebike.management.app.IServiceSitesService;
import com.xyy.ebike.management.app.mapper.ServiceSitesMapper;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class ServiceSitesServiceImpl extends ServiceImpl<ServiceSitesMapper,ServiceSitesDO> implements IServiceSitesService {

    @Override
    public PageDTO<ServiceSitesVo> getSitesPage(ServiceSitesPageQuery pageQuery) {
        Page<ServiceSitesDO> page = new Page<>(pageQuery.getPageNum(), pageQuery.getPageSize());
        if(pageQuery.getOrders() != null){
            List<OrderItem> orders = pageQuery.getOrders().stream()
                    .map(order -> new OrderItem(order.getColumn(), order.isAsc()))
                    .collect(Collectors.toList());
            page.setOrders(orders);
        }

        page.setSearchCount(pageQuery.getSearchCount());
        if(pageQuery.getTimeType() == null)
            pageQuery.setTimeType(2);
        LambdaQueryWrapper<ServiceSitesDO> lqw = buildTimeRangeCondition(pageQuery);

        lqw.isNull(ServiceSitesDO::getFatherId);
        if(StrUtil.isNotBlank(pageQuery.getSiteName())){
            lqw.like(ServiceSitesDO::getSiteName, pageQuery.getSiteName());
        }
        if(pageQuery.getSiteType() != null){
            lqw.eq(ServiceSitesDO::getSiteType, pageQuery.getSiteType());
        }
        if(pageQuery.getOpeningStatus() != null){
            lqw.eq(ServiceSitesDO::getOpeningStatus, pageQuery.getOpeningStatus());
        }
        if(pageQuery.getIsDeleted() == null)pageQuery.setIsDeleted(0);

        if(pageQuery.getIsDeleted().equals(0)){
            // 查询未删除的数据
            lqw.isNull(ServiceSitesDO::getDeletedAt);
        } else if(pageQuery.getIsDeleted().equals(1)){
            // 查询已删除的数据
            lqw.isNotNull(ServiceSitesDO::getDeletedAt);
        } // 其余条件查询所有数据
        // 分页查询
        Page<ServiceSitesDO> resultPage = this.page(page, lqw);
        // 转换为VO对象
        List<ServiceSitesVo> records = resultPage.getRecords().stream()
                .map(site -> {
                    ServiceSitesVo vo = new ServiceSitesVo();
                    BeanUtils.copyProperties(site, vo);
                    return vo;
                })
                .collect(Collectors.toList());

        // 4. 转换为PageDTO返回
        PageDTO<ServiceSitesVo> pageDTO = new PageDTO<>(
                pageQuery.getPageNum(),
                pageQuery.getPageSize(),
                resultPage.getTotal(),
                records
        );
        pageDTO.setSearchCount(pageQuery.getSearchCount());
        if (resultPage.getOrders() != null) {
            List<com.xyy.dto.OrderItem> orderItems = resultPage.getOrders().stream()
                    .map(orderItem -> new com.xyy.dto.OrderItem(orderItem.getColumn(), orderItem.isAsc()))
                    .collect(Collectors.toList());
            pageDTO.setOrders(orderItems);
        }
        return pageDTO;
    }

    private LambdaQueryWrapper<ServiceSitesDO> buildTimeRangeCondition(ServiceSitesPageQuery pageQuery) {
        LambdaQueryWrapper<ServiceSitesDO> lqw = new LambdaQueryWrapper<>();
        if(pageQuery.getTimeType() == 1){
            // 创建时间
            if (pageQuery.getStartTime() != null)
                lqw.ge(ServiceSitesDO::getCreatedAt, pageQuery.getStartTime());
            if (pageQuery.getEndTime() != null)
                lqw.le(ServiceSitesDO::getCreatedAt, pageQuery.getEndTime());
        } else if(pageQuery.getTimeType() == 2){
            // 更新时间
            if (pageQuery.getStartTime() != null)
                lqw.ge(ServiceSitesDO::getUpdatedAt, pageQuery.getStartTime());
            if (pageQuery.getEndTime() != null)
                lqw.le(ServiceSitesDO::getUpdatedAt, pageQuery.getEndTime());
        } else {
            // 投放时间 对应数据库的startTime endTime
            if (pageQuery.getStartTime() != null) {
                // 数据库 startTime 必须大于等于传入 startTime
                lqw.ge(ServiceSitesDO::getStartTime, pageQuery.getStartTime());
            }
            if (pageQuery.getEndTime() != null) {
                // 数据库 endTime 必须小于等于传入 endTime
                lqw.le(ServiceSitesDO::getEndTime, pageQuery.getEndTime());
            }
        }
        return lqw;
    }

    @Override
    public List<ServiceSitesVo> getChildren(Integer fatherId) {
        if(fatherId == null){
            return List.of();
        }
        List<ServiceSitesDO> children = this.lambdaQuery()
                .eq(ServiceSitesDO::getFatherId, fatherId)
                .isNull(ServiceSitesDO::getDeletedAt)
                .list();

        if(children == null || children.isEmpty()){
            return List.of();
        }

        return children.stream().map( item ->{
            ServiceSitesVo vo = new ServiceSitesVo();
            BeanUtils.copyProperties(item, vo);
            return vo;
        }).collect(Collectors.toList());
    }

    @Override
    public Result<Void> delete(ServiceSitesCmd cmd) {
        Assert.notNull(cmd);
        Assert.notNull(cmd.getId(), null,"id不能为空");
        // 检查是否有子节点
        List<ServiceSitesDO> children = this.lambdaQuery()
                .eq(ServiceSitesDO::getFatherId, cmd.getId())
                .isNull(ServiceSitesDO::getDeletedAt)
                .list();
        if (children != null && !children.isEmpty()) {
            return ResultHelper.exception("该站点下存在子站点，请先删除子站点");
        }
        // 执行删除操作(deleteAt更新为当前时间)
        ServiceSitesDO db = this.getById(cmd.getId());
        db.setDeletedAt(LocalDateTime.now());
        db.setDeletedBy(cmd.getDeletedBy());
        this.updateById(db);
        return ResultHelper.success();
    }
}
