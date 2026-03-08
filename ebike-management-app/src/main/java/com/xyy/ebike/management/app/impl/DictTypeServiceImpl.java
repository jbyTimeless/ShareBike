package com.xyy.ebike.management.app.impl;


import com.xyy.common.utils.ConvertorHelper;
import com.xyy.dto.PageDTO;
import com.xyy.ebike.management.api.clientobject.DictTypeCO;
import com.xyy.ebike.management.api.dto.DictTypeCmd;
import com.xyy.ebike.management.api.query.DictTypePageQuery;
import com.xyy.ebike.management.api.query.DictTypeQuery;
import com.xyy.ebike.management.app.DictTypeService;
import com.xyy.ebike.management.domain.entity.DictTypeEntity;
import com.xyy.ebike.management.domain.gateway.DictTypeGateway;
import com.xyy.profile.annotation.JProfiler;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * <p>
 * 字典类型表 服务实现类
 * </p>
 *
 * @author liu'li'yi
 * @since 2021-10-26
 */
@Service
public class DictTypeServiceImpl implements DictTypeService {

    @Autowired
    private DictTypeGateway dictTypeDateApi;

    @JProfiler
    @Override
    public Integer create(DictTypeCmd dictTypeCmd) {
        return dictTypeDateApi.create(ConvertorHelper.copyProperties(dictTypeCmd, DictTypeEntity.class));
    }

    @JProfiler
    @Override
    public Integer update(DictTypeCmd dictTypeCmd) {
        return dictTypeDateApi.update(ConvertorHelper.copyProperties(dictTypeCmd, DictTypeEntity.class));
    }

    @JProfiler
    @Override
    public Integer delete(Long id) {
        return dictTypeDateApi.delete(id);
    }

    @JProfiler
    @Override
    public PageDTO<DictTypeCO> getPageList(DictTypePageQuery query) {
        return ConvertorHelper.convert(dictTypeDateApi.getPageList(query), DictTypeCO.class);
    }

    @JProfiler
    @Override
    public List<DictTypeCO> getList(DictTypeQuery dictTypeQuery) {
        return ConvertorHelper.convert(dictTypeDateApi.getList(), DictTypeCO.class);
    }
}
