package com.xyy.ebike.management.app.impl;

import com.xyy.common.utils.ConvertorHelper;
import com.xyy.dto.PageDTO;
import com.xyy.ebike.management.api.clientobject.DictDataCO;
import com.xyy.ebike.management.api.dto.DictDataCmd;
import com.xyy.ebike.management.api.query.DictDataListQuery;
import com.xyy.ebike.management.api.query.DictDataPageQuery;
import com.xyy.ebike.management.app.DictDataService;
import com.xyy.ebike.management.domain.entity.DictDataEntity;
import com.xyy.ebike.management.domain.gateway.DictDataGateway;
import com.xyy.profile.annotation.JProfiler;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * <p>
 * 字典数据表 服务实现类
 * </p>
 *
 * @author liu'li'yi
 * @since 2021-10-26
 */
@Service
public class DictDataServiceImpl implements DictDataService {

    @Autowired
    private DictDataGateway dictDataGateway;

    @JProfiler
    @Override
    public Integer create(DictDataCmd dictDataCmd) {
        return dictDataGateway.create(ConvertorHelper.copyProperties(dictDataCmd, DictDataEntity.class));
    }

    @JProfiler
    @Override
    public Integer update(DictDataCmd dictDataCmd) {
        return dictDataGateway.update(ConvertorHelper.copyProperties(dictDataCmd, DictDataEntity.class));
    }

    @JProfiler
    @Override
    public Integer delete(Long id) {
        return dictDataGateway.delete(id);
    }

    @JProfiler
    @Override
    public PageDTO<DictDataCO> getPageList(DictDataPageQuery dictDataPageQuery) {
        return ConvertorHelper.convert(dictDataGateway.getPageList(dictDataPageQuery), DictDataCO.class);
    }

    @JProfiler
    @Override
    public List<DictDataCO> getListByType(String type) {
        List<String> list = new ArrayList<>();
        list.add(type);
        return ConvertorHelper.convert(dictDataGateway.getListByType(list), DictDataCO.class);
    }

    @JProfiler
    @Override
    public Map<String, List<DictDataCO>> getMapByTypes(DictDataListQuery query) {
        List<DictDataCO> list = ConvertorHelper.convert(dictDataGateway.getListByType(query.getTypes()), DictDataCO.class);
        Map<String, List<DictDataCO>> result = list.stream().collect(Collectors.groupingBy(DictDataCO::getType));
        return result;
    }
}
