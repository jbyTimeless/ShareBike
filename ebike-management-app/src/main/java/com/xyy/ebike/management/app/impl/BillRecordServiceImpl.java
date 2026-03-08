package com.xyy.ebike.management.app.impl;

import com.xyy.common.utils.ConvertorHelper;
import com.xyy.dto.PageDTO;
import com.xyy.dto.PageQuery;
import com.xyy.ebike.management.api.clientobject.BillRecordCo;
import com.xyy.ebike.management.api.dto.BillRecordAddCmd;
import com.xyy.ebike.management.api.dto.BillRecordCmd;
import com.xyy.ebike.management.app.BillRecordService;
import com.xyy.ebike.management.domain.entity.BillRecordEntity;
import com.xyy.ebike.management.domain.gateway.BillRecordGateway;
import com.xyy.profile.annotation.JProfiler;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;

/**
 * @author wxd
 * @date 2021-11-01 19:43
 */
@Service
public class BillRecordServiceImpl implements BillRecordService {

    @Resource
    private BillRecordGateway billRecordGateway;

    @JProfiler
    @Override
    public PageDTO<BillRecordCo> list(PageQuery pageQuery) {
        return ConvertorHelper.convert(billRecordGateway.page(pageQuery), BillRecordCo.class);
    }

    @JProfiler
    @Override
    public BillRecordCo getById(BillRecordCmd cmd) {
        return ConvertorHelper.copyProperties(billRecordGateway.getById(ConvertorHelper.copyProperties(cmd, BillRecordEntity.class)), BillRecordCo.class);
    }

    @JProfiler
    @Override
    public BillRecordCo addAndUpdate(BillRecordAddCmd cmd) {
        // Id 为空新增记录
        BillRecordEntity bill = ConvertorHelper.copyProperties(cmd, BillRecordEntity.class);
        BillRecordEntity billRes;
        if(cmd.getId() == null){
            billRes = billRecordGateway.add(bill);
        }else {
            // Id 存在 更新记录
            billRecordGateway.update(bill);
            billRes = bill;
        }
        return ConvertorHelper.copyProperties(billRes, BillRecordCo.class);

    }
}
