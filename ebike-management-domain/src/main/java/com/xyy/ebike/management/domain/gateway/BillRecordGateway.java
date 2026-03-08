package com.xyy.ebike.management.domain.gateway;

import com.xyy.dto.PageDTO;
import com.xyy.dto.PageQuery;
import com.xyy.ebike.management.domain.entity.BillRecordEntity;

/**
 * 任务服务
 *
 * @author wxd
 * @date 2021-11-01 17:00
 */
public interface BillRecordGateway {
    /**
     * 新增任务
     *
     * @param billRecordEntity 入参
     * @return 出参
     */
    BillRecordEntity add(BillRecordEntity billRecordEntity);

    /**
     * 更新任务状态
     *
     * @param billRecordEntity 入参
     * @return 结果
     */
    Boolean update(BillRecordEntity billRecordEntity);

    /**
     * 下载任务列表
     *
     * @param pageQuery 分页条件
     * @return 结果
     */
    PageDTO<BillRecordEntity> page(PageQuery pageQuery);

    BillRecordEntity getById(BillRecordEntity entity);

    /**
     * 是否有上次未完成的报表
     * @param entity
     * @return
     */
    BillRecordEntity notFinishTask(BillRecordEntity entity);
}
