package com.xyy.ebike.management.app.impl;

import com.xyy.common.utils.ConvertorHelper;
import com.xyy.ebike.management.api.dto.PartCmd;
import com.xyy.ebike.management.app.PartService;
import com.xyy.ebike.management.domain.entity.PartEntity;
import com.xyy.ebike.management.domain.gateway.PartGateway;
import com.xyy.profile.annotation.JProfiler;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * @Description
 * @Date 2021/12/21
 * @Created HTZ
 */
@Service
public class PartServiceImpl implements PartService {

    @Autowired
    private PartGateway partGateway;

    @JProfiler
    @Override
    public Boolean insert(PartCmd partCmd) {
        return partGateway.insert(ConvertorHelper.copyProperties(partCmd, PartEntity.class));
    }

    @JProfiler
    @Override
    public void batch(List<PartCmd> list) {
        partGateway.batchInsert(ConvertorHelper.convert(list, PartEntity.class));
    }

    @JProfiler
    @Override
    public Boolean delete(PartCmd partCmd) {
        return partGateway.delete(ConvertorHelper.copyProperties(partCmd, PartEntity.class));
    }
}
