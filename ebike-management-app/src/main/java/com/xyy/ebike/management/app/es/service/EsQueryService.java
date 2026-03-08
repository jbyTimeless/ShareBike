package com.xyy.ebike.management.app.es.service;

import cn.hutool.core.bean.BeanUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.xyy.ebike.management.api.dto.EsOrderByParam;
import com.xyy.ebike.management.api.query.EsPageQuery;
import com.xyy.ebike.management.api.vo.EsSocHistoryVo;
import com.xyy.ebike.management.app.es.dto.*;
import com.xyy.ebike.management.app.es.mapper.*;
import lombok.extern.slf4j.Slf4j;
import org.dromara.easyes.core.biz.EsPageInfo;
import org.dromara.easyes.core.biz.OrderByParam;
import org.dromara.easyes.core.biz.SAPageInfo;
import org.dromara.easyes.core.conditions.select.LambdaEsQueryWrapper;
import org.dromara.easyes.core.kernel.BaseEsMapper;
import org.dromara.easyes.core.kernel.EsWrappers;
import org.elasticsearch.search.sort.SortBuilders;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;
import org.springframework.util.StringUtils;

import javax.annotation.PostConstruct;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.stream.Collectors;

@Service
@Slf4j
public class EsQueryService {

    @Autowired
    private DeviceBatteryESMapper deviceBatteryESMapper;

    @Autowired
    private BatterySwapCabinetRemoteResultESMapper batterySwapCabinetRemoteResultESMapper;

    @Autowired
    private DeviceAlarmDataESMapper deviceAlarmDataESMapper;

    @Autowired
    private DeviceBatterySwapCabinetDoorESMapper deviceBatterySwapCabinetDoorESMapper;

    @Autowired
    private DeviceBatterySwapCabinetESMapper deviceBatterySwapCabinetESMapper;

    private final Map<String, IndexInfo<?>> registry = new HashMap<>();

    private final DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm:ss");

    @PostConstruct
    public void initMapperMap() {
        registry.put("deviceBattery", new IndexInfo<>(deviceBatteryESMapper, DeviceBatteryES.class));
        registry.put("swapRemoteResult", new IndexInfo<>(batterySwapCabinetRemoteResultESMapper, BatterySwapCabinetRemoteResultES.class));
        registry.put("deviceAlarm", new IndexInfo<>(deviceAlarmDataESMapper, DeviceAlarmDataES.class));
        registry.put("cabinetDoor", new IndexInfo<>(deviceBatterySwapCabinetDoorESMapper, DeviceBatterySwapCabinetDoorES.class));
        registry.put("swapCabinet", new IndexInfo<>(deviceBatterySwapCabinetESMapper, DeviceBatterySwapCabinetES.class));
    }

    /**
     * 根据devId和创建时间进行分页查询
     * @param query 查询参数
     * @param <T> 返回实体类类型
     */
    public <T> EsPageInfo<T> pageQuery(EsPageQuery query) {

        IndexInfo<T> indexInfo = (IndexInfo<T>) registry.getOrDefault(query.getIndexName(), null);
        if (indexInfo == null) {
            return null;
        }
        BaseEsMapper<T> mapper = indexInfo.getMapper();
        Class<T> entityClass = indexInfo.getDtoClass();

        LambdaEsQueryWrapper<T> wrapper = EsWrappers.lambdaQuery(entityClass);

        // 构造查询条件
        buildPageQueryConditions(wrapper, query, entityClass);

        // 执行分页查询
        EsPageInfo<T> tEsPageInfo = null;
        try {
            tEsPageInfo = mapper.pageQuery(wrapper, query.getPageNo(), query.getPageSize());
        }catch (Exception e) {
            log.error("【ES分页查询】查询失败，索引: {}, 错误: {}", query.getIndexName(), e.getMessage());
        }
        return tEsPageInfo;
    }

    /**
     * 根据 search_after 进行分页查询，解决深分页问题
     * @param query 分页查询参数
     */
    public <T> SAPageInfo<T> searchAfterPage(EsPageQuery query) {
        IndexInfo<T> indexInfo = (IndexInfo<T>) registry.getOrDefault(query.getIndexName(), null);
        if (indexInfo == null) {
            return null;
        }
        BaseEsMapper<T> mapper = indexInfo.getMapper();
        Class<T> entityClass = indexInfo.getDtoClass();

        LambdaEsQueryWrapper<T> wrapper = EsWrappers.lambdaQuery(entityClass);

        // 构造查询条件
        buildPageQueryConditions(wrapper, query, entityClass);

        // 执行 search_after 分页查询
        SAPageInfo<T> tEsPageInfo = null;
        try {
            tEsPageInfo = mapper.searchAfterPage(wrapper, query.getSearchAfter(), query.getPageSize());
        } catch (Exception e) {
            log.error("【ES SearchAfter 分页查询】查询失败，索引: {}, 错误: {}", query.getIndexName(), e.getMessage());
        }
        return tEsPageInfo;
    }



    private <T> void buildPageQueryConditions(LambdaEsQueryWrapper<T> wrapper, EsPageQuery query, Class<T> clazz) {

        // 字段排序 默认按照createTime，部分索引没有此字段
        if(query.getOrders() == null) {
            if(clazz.equals(DeviceBatteryES.class)) {
                // DeviceBatteryES 特例，默认按照 updateTime 和 id 排序
                wrapper.orderByAsc("updateTime").orderByAsc("devId");
            } else {
                // 其他情况，默认按照 createTime 排序 和 id 排序
                wrapper.orderByAsc("createTime").orderByAsc("devId");
            }
        }else{
            // 转换成 List<OrderByParam>
            List<OrderByParam> orderBy = BeanUtil.copyToList(query.getOrders(), OrderByParam.class);
            wrapper.orderBy(orderBy);
        }

        // 假设所有实体类都有 devId 字段
        if (StringUtils.hasText(query.getDevId())) {
            wrapper.eq("devId", query.getDevId());
        }

        if (query.getStartTime() != null && query.getEndTime() != null) {
            if(clazz.equals(DeviceBatteryES.class)){
                // DeviceBatteryES 特例，使用 updateTime 字段
                wrapper.between("updateTime", query.getStartTime().format(formatter), query.getEndTime().format(formatter));
            } else {
                // 其他情况，使用 createTime 字段
                wrapper.between("createTime", query.getStartTime().format(formatter), query.getEndTime().format(formatter));
            }
        }

        if(query.getBatteryStatus() != null) {
            wrapper.eq("batteryStatus", query.getBatteryStatus());
        }
    }


    public EsPageInfo<DeviceBatteryES> getSOCRecords(EsPageQuery esQuery) {
        // 若果没传 startTime 默认为 endTime - 12h
        esQuery.setEndTime(Optional.ofNullable(esQuery.getEndTime()).orElse(LocalDateTime.now()));
        esQuery.setStartTime(Optional.ofNullable(esQuery.getStartTime())
                .orElse(esQuery.getEndTime().minusHours(12)));
        esQuery.setPageNo(Optional.ofNullable(esQuery.getPageNo()).orElse(1));
        esQuery.setPageSize(Optional.ofNullable(esQuery.getPageSize()).orElse(20));

        LambdaEsQueryWrapper<DeviceBatteryES> wrapper = EsWrappers.lambdaQuery(DeviceBatteryES.class);
        buildPageQueryConditions(wrapper, esQuery, DeviceBatteryES.class);
        return deviceBatteryESMapper.pageQuery(wrapper, esQuery.getPageNo(), esQuery.getPageSize());
    }

    public List<EsSocHistoryVo> getSocHistory(EsPageQuery esQuery) {
        esQuery.setEndTime(Optional.ofNullable(esQuery.getEndTime()).orElse(LocalDateTime.now()));
        esQuery.setStartTime(Optional.ofNullable(esQuery.getStartTime())
                .orElse(esQuery.getEndTime().minusHours(12)));

        LambdaEsQueryWrapper<DeviceBatteryES> wrapper = EsWrappers.lambdaQuery(DeviceBatteryES.class);
        wrapper.select(DeviceBatteryES::getSoc,DeviceBatteryES::getPowerTemperature, DeviceBatteryES::getCellTemperature,
                DeviceBatteryES::getAmbientTemperature, DeviceBatteryES::getUpdateTime);
        buildPageQueryConditions(wrapper, esQuery, DeviceBatteryES.class);
        return BeanUtil.copyToList(deviceBatteryESMapper.selectList(wrapper), EsSocHistoryVo.class);
    }
}
