package com.xyy.ebike.management.app.impl;

import com.xyy.common.utils.CommandContextHolder;
import com.xyy.common.utils.ConvertorHelper;
import com.xyy.dto.CommandContext;
import com.xyy.dto.PageDTO;
import com.xyy.ebike.management.api.clientobject.StationLetterCo;
import com.xyy.ebike.management.api.dto.StationLetterCmd;
import com.xyy.ebike.management.api.query.StationLetterQuery;
import com.xyy.ebike.management.app.StationLetterService;
import com.xyy.ebike.management.common.constant.ManagementMsgCode;
import com.xyy.ebike.management.common.utils.StringUtils;
import com.xyy.ebike.management.domain.entity.StationLetterEntity;
import com.xyy.ebike.management.domain.entity.UserEntity;
import com.xyy.ebike.management.domain.entity.UserLetterEntity;
import com.xyy.ebike.management.domain.gateway.*;
import com.xyy.exception.BizException;
import com.xyy.ebike.management.domain.gateway.*;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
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
 * @since 2022-02-18
 */
@Service
public class StationLetterServiceImpl implements StationLetterService {

    @Resource
    private StationLetterGateway stationLetterGateway;

    @Resource
    private StationLetterRecordGateway stationLetterRecordGateway;

    @Resource
    private UserLetterGateway userLetterGateway;

    @Resource
    private UserGateway userGateway;

    @Resource
    private TenantGateway tenantGateway;

    @Override
    public Long create(StationLetterCmd cmd) {
        return stationLetterGateway.create(ConvertorHelper.copyProperties(cmd, StationLetterEntity.class));
    }

    @Override
    public void delete(Long id) {
        stationLetterGateway.delete(id);
    }

    @Override
    public void update(StationLetterCmd cmd) {
        stationLetterGateway.update(ConvertorHelper.copyProperties(cmd,StationLetterEntity.class));
    }

    @Override
    public StationLetterCo selectById(Long id) {
        return ConvertorHelper.copyProperties(stationLetterGateway.selectById(id),StationLetterCo.class);
    }

    @Override
    public PageDTO<StationLetterCo> pageList(StationLetterQuery query) {
        StationLetterEntity entity = ConvertorHelper.copyProperties(query,StationLetterEntity.class);
        if (StringUtils.isNotEmpty(entity.getUpdateName())){
            List<String> pins = userGateway.getByName(entity.getUpdateName()).stream().map(u -> u.getPin()).collect(Collectors.toList());
            entity.setUserPins(pins);
        }
        PageDTO<StationLetterEntity> stationLetterEntityPageDTO = stationLetterGateway.pageList(entity, query.getPageNum(), query.getPageSize());
        List<String> userPins = stationLetterEntityPageDTO.getList().stream().map(s -> s.getUpdatedPin()).collect(Collectors.toList());
        List<UserEntity> userEntities = userGateway.getUserListByPin(userPins.toArray(String[]::new));
        Map<String,List<UserEntity>> userMap = userEntities.stream().collect(Collectors.groupingBy(UserEntity::getPin));
        stationLetterEntityPageDTO.getList().stream().forEach(s -> {
            s.setUpdatedPin(Optional.ofNullable(userMap.get(s.getUpdatedAt())).map(u -> u.get(0)).map(UserEntity::getName).orElse(null));
        });
        return ConvertorHelper.convert(stationLetterEntityPageDTO,StationLetterCo.class);
    }

    @Override
    public void sendStationLetter(StationLetterCmd cmd) {
        if (cmd.getTargetClient() != 1 && cmd.getTargetClient() != 2){
            throw new BizException(ManagementMsgCode.PARAM_MISS);
        }
        // 发布站内信 全部用户 或者指定用户
        StationLetterEntity entity = ConvertorHelper.copyProperties(cmd,StationLetterEntity.class);
        if (cmd.getTargetClient() == 1){
            List<String> tenantIds = tenantGateway.selectAllList().stream().map(t -> t.getTenantId()).collect(Collectors.toList());
            sendStationLetterRecord(tenantIds,entity);
        } else {
            if (StringUtils.isEmpty(cmd.getTenantIds())){
                throw new BizException(ManagementMsgCode.PARAM_MISS);
            }
            sendStationLetterRecord(cmd.getTenantIds(),entity);
        }
    }

    private void sendStationLetterRecord(List<String> tenantIds,StationLetterEntity entity){
        for (String tenantId:tenantIds) {
            CommandContext commandContext = CommandContextHolder.getCommandContext();
            commandContext.setTenantId(tenantId);
            CommandContextHolder.setCommandContext(commandContext);
            // 更新模板
            stationLetterGateway.update(entity);
            // 保存记录
            Long recordId = stationLetterRecordGateway.create(entity);
            UserLetterEntity userLetterEntity = new UserLetterEntity();
            List<String> userPins = userGateway.getList().stream().map(u -> u.getPin()).collect(Collectors.toList());
            for (String userPin:userPins) {
                userLetterEntity.setStationLetterRecordId(recordId).setUserPin(userPin);
                userLetterGateway.create(userLetterEntity);
            }
        }
    }
}
