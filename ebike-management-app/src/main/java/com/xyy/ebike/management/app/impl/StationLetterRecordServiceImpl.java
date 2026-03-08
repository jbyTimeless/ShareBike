package com.xyy.ebike.management.app.impl;

import com.xyy.common.utils.CommandContextHolder;
import com.xyy.common.utils.ConvertorHelper;
import com.xyy.dto.CommandContext;
import com.xyy.dto.PageDTO;
import com.xyy.ebike.management.api.clientobject.StationLetterCo;
import com.xyy.ebike.management.api.clientobject.StationLetterDetailCo;
import com.xyy.ebike.management.api.clientobject.UserLetterCo;
import com.xyy.ebike.management.api.query.StationLetterQuery;
import com.xyy.ebike.management.app.StationLetterRecordService;
import com.xyy.ebike.management.common.utils.StringUtils;
import com.xyy.ebike.management.domain.entity.*;
import com.xyy.ebike.management.domain.entity.*;
import com.xyy.ebike.management.domain.gateway.StationLetterRecordGateway;
import com.xyy.ebike.management.domain.gateway.TenantGateway;
import com.xyy.ebike.management.domain.gateway.UserGateway;
import com.xyy.ebike.management.domain.gateway.UserLetterGateway;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

/**
 * <p>
 * 站内信模板表 服务实现类
 * </p>
 *
 * @author liu'li'yi
 * @since 2022-02-21
 */
@Service
public class StationLetterRecordServiceImpl implements StationLetterRecordService {

    @Resource
    private StationLetterRecordGateway stationLetterRecordGateway;

    @Resource
    private UserLetterGateway userLetterGateway;

    @Resource
    private UserGateway userGateway;

    @Resource
    private TenantGateway tenantGateway;

    @Override
    public PageDTO<StationLetterCo> pageList(StationLetterQuery query) {
        StationLetterEntity entity = ConvertorHelper.copyProperties(query,StationLetterEntity.class);
        if (StringUtils.isNotEmpty(entity.getUpdateName())){
            List<String> pins = userGateway.getByName(entity.getUpdateName()).stream().map(u -> u.getPin()).collect(Collectors.toList());
            entity.setUserPins(pins);
        }
        PageDTO<StationLetterEntity> stationLetterEntityPageDTO = stationLetterRecordGateway.pageList(query.getPageNum(), query.getPageSize(),entity);
        // 替换发布人
        List<String> userPins = stationLetterEntityPageDTO.getList().stream().map(s -> s.getUpdatedPin()).collect(Collectors.toList());
        Map<String,List<UserEntity>> userMap = userMapByPin(userPins);
        // 添加发布人数
        List<Long> recordIds = stationLetterEntityPageDTO.getList().stream().map(r -> r.getId()).collect(Collectors.toList());
        List<UserLetterEntity> userLetterEntityList = userLetterGateway.countByRecordId(recordIds);
        Map<Long,List<UserLetterEntity>> letterMap = userLetterEntityList.stream().collect(Collectors.groupingBy(UserLetterEntity::getStationLetterRecordId));
        // 替换数据
        stationLetterEntityPageDTO.getList().stream().forEach(s -> {
            s.setCreatedPin(Optional.ofNullable(userMap.get(s.getCreatedPin())).map(u -> u.get(0)).map(UserEntity::getName).orElse(null));
            s.setCount(Optional.ofNullable(letterMap.get(s.getCount())).map(u -> u.get(0)).map(UserLetterEntity::getCount).orElse(0));
        });
        return ConvertorHelper.convert(stationLetterEntityPageDTO,StationLetterCo.class);
    }

    @Override
    public StationLetterDetailCo getById(Long id) {
        StationLetterEntity stationLetterEntity = stationLetterRecordGateway.getById(id);
        List<UserLetterCo> userLetterCos = new ArrayList<>();
        // 特定用户 需要查出接收人列表
        if (stationLetterEntity.getTargetClient() == 2){
            List<UserLetterEntity> userLetterEntityList = new ArrayList<>();
            // 查所有租户
            List<TenantEntity> tenantEntityList = tenantGateway.selectAllList();
            for (TenantEntity t:tenantEntityList) {
                CommandContext commandContext = CommandContextHolder.getCommandContext();
                commandContext.setTenantId(t.getTenantId());
                CommandContextHolder.setCommandContext(commandContext);
                userLetterEntityList.addAll(userLetterGateway.listByRecordId(id));
            }
            // 替换接收人
            List<String> userPins = userLetterEntityList.stream().map(s -> s.getUserPin()).collect(Collectors.toList());
            Map<String,List<UserEntity>> userMap = userMapByPin(userPins);
            // 租户信息
            Map<String,List<TenantEntity>> tenantMap = tenantEntityList.stream().collect(Collectors.groupingBy(BaseEntity::getTenantId));
            userLetterCos = ConvertorHelper.convert(userLetterEntityList,UserLetterCo.class);
            userLetterCos.forEach(c -> {
                c.setCompanyName(Optional.ofNullable(tenantMap.get(c.getCompanyName())).map(u -> u.get(0)).map(TenantEntity::getCompanyName).orElse(null));
                c.setUsername(Optional.ofNullable(userMap.get(c.getUsername())).map(u -> u.get(0)).map(UserEntity::getName).orElse(null));
            });
        }
        StationLetterDetailCo detailCo = ConvertorHelper.copyProperties(stationLetterEntity,StationLetterDetailCo.class);
        detailCo.setUserLetterCos(userLetterCos);
        return detailCo;
    }


    private Map<String,List<UserEntity>> userMapByPin(List<String> userPins){
        List<UserEntity> userEntities = userGateway.getUserListByPin(userPins.toArray(String[]::new));
        Map<String,List<UserEntity>> userMap = userEntities.stream().collect(Collectors.groupingBy(UserEntity::getPin));
        return userMap;
    }
}
