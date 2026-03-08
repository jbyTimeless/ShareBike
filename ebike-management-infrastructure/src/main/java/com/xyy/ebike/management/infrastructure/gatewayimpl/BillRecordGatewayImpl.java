package com.xyy.ebike.management.infrastructure.gatewayimpl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.xyy.common.utils.ConvertorHelper;
import com.xyy.dto.PageDTO;
import com.xyy.dto.PageQuery;
import com.xyy.ebike.management.common.utils.StringUtils;
import com.xyy.ebike.management.infrastructure.gatewayimpl.database.dataobject.BillRecordDO;
import com.xyy.ebike.management.domain.entity.BillRecordEntity;
import com.xyy.ebike.management.domain.gateway.BillRecordGateway;
import com.xyy.ebike.management.infrastructure.convertor.PageConvertorHelper;
import com.xyy.ebike.management.infrastructure.gatewayimpl.database.mapper.BillRecordMapper;
import com.xyy.profile.annotation.JProfiler;
import com.xyy.starter.operationlog.annotation.OptLog;
import com.xyy.starter.operationlog.constant.OperationTypeEnum;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;

/**
 * 任务
 *
 * @author wxd
 * @date 2021-11-01 17:34
 */
@Service
public class BillRecordGatewayImpl implements BillRecordGateway {

    @Resource
    private BillRecordMapper billRecordMapper;

    @JProfiler
    @Override
    @Transactional(rollbackFor = Exception.class)
    @OptLog(businessType = OperationTypeEnum.BILL_RECORD_ADD)
    public BillRecordEntity add(BillRecordEntity billRecordEntity) {
        BillRecordDO billRecordDO = ConvertorHelper.copyProperties(billRecordEntity, BillRecordDO.class);
        billRecordMapper.insert(billRecordDO);
        billRecordEntity.setId(billRecordDO.getId());
        return billRecordEntity;
    }

    @JProfiler
    @Override
    @OptLog(businessType = OperationTypeEnum.BILL_RECORD_UPDATE)
    public Boolean update(BillRecordEntity billRecordEntity) {
        return billRecordMapper.updateById(ConvertorHelper.copyProperties(billRecordEntity, BillRecordDO.class)) > 0;
    }

    @JProfiler
    @Override
    @OptLog(businessType = OperationTypeEnum.BILL_RECORD_PAGE)
    public PageDTO<BillRecordEntity> page(PageQuery pageQuery) {
        LambdaQueryWrapper<BillRecordDO> wrapper = new LambdaQueryWrapper<>();
        BillRecordDO billRecordDO = ConvertorHelper.copyProperties(pageQuery, BillRecordDO.class);
        wrapper.eq(StringUtils.isNotNull(billRecordDO.getFileType()), BillRecordDO::getFileType, billRecordDO.getFileType());
        wrapper.eq(StringUtils.isNotNull(billRecordDO.getServiceId()), BillRecordDO::getServiceId, billRecordDO.getServiceId());
        wrapper.orderBy(true, false, BillRecordDO::getId);
        return PageConvertorHelper.convert(
                billRecordMapper.selectPage(new Page<>(pageQuery.getPageNum(), pageQuery.getPageSize()), wrapper), BillRecordEntity.class);
    }

    @JProfiler
    @Override
    @OptLog(businessType = OperationTypeEnum.BILL_RECORD_DETAILS_BY_ID)
    public BillRecordEntity getById(BillRecordEntity entity) {
        LambdaQueryWrapper<BillRecordDO> wrapper = new LambdaQueryWrapper<BillRecordDO>().eq(BillRecordDO::getId, entity.getId());
        return ConvertorHelper.copyProperties(billRecordMapper.selectOne(wrapper), BillRecordEntity.class);
    }

    @JProfiler
    @Override
    public BillRecordEntity notFinishTask(BillRecordEntity entity) {
        LambdaQueryWrapper<BillRecordDO> wrapper = new LambdaQueryWrapper<BillRecordDO>().eq(BillRecordDO::getFileType, entity.getFileType())
                .eq(BillRecordDO::getStatus, 0);
        return ConvertorHelper.copyProperties(billRecordMapper.selectOne(wrapper), BillRecordEntity.class);
    }
}
