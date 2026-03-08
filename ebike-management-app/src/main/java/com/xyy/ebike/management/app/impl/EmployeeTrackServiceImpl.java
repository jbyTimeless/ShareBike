package com.xyy.ebike.management.app.impl;

import com.xyy.common.utils.ConvertorHelper;
import com.xyy.common.utils.JsonUtils;
import com.xyy.common.utils.MessageUtils;
import com.xyy.dto.PageDTO;
import com.xyy.ebike.management.api.clientobject.EmployeeTrackCo;
import com.xyy.ebike.management.api.dto.EmployeeTrackCmd;
import com.xyy.ebike.management.api.query.EmployeeRealTrackQuery;
import com.xyy.ebike.management.api.query.EmployeeTrackQuery;
import com.xyy.ebike.management.app.EmployeeTrackService;
import com.xyy.ebike.management.common.enums.EmployeeOperationTypeEnum;
import com.xyy.ebike.management.common.utils.StringUtils;
import com.xyy.ebike.management.domain.entity.EmployeeTrackEntity;
import com.xyy.ebike.management.domain.entity.UserEntity;
import com.xyy.ebike.management.domain.gateway.EmployeeTrackGateway;
import com.xyy.ebike.management.domain.gateway.UserGateway;
import com.xyy.ebike.management.domain.query.UserDomainPageQuery;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

/**
 * <p>
 * 员工轨迹表 服务实现类
 * </p>
 *
 * @author liu'li'yi
 * @since 2021-12-06
 */
@Slf4j
@Service
public class EmployeeTrackServiceImpl implements EmployeeTrackService {

    @Resource
    private UserGateway userGateway;

    @Resource
    private EmployeeTrackGateway employeeTrackGateway;

    @Override
    public Boolean creat(EmployeeTrackCmd cmd) {
        EmployeeTrackEntity trackEntity = ConvertorHelper.copyProperties(cmd, EmployeeTrackEntity.class);
        trackEntity.setCarIds(JsonUtils.toJson(cmd.getCarIds()));
        if (StringUtils.isNotNull(cmd.getOperationType())) {
            trackEntity.setOperationType(EmployeeOperationTypeEnum.getType(cmd.getOperationType()));
        }
        return employeeTrackGateway.creat(trackEntity);
    }

    @Override
    public List<EmployeeTrackCo> getList(EmployeeTrackQuery query) {
        UserEntity userEntity = userGateway.getUserByPin(query.getUserPin());
        List<EmployeeTrackEntity> entityList = employeeTrackGateway.getList(ConvertorHelper.copyProperties(query, EmployeeTrackEntity.class));
        entityList.forEach(e -> {
            e.setOperationType(MessageUtils.getLocaleMessage(e.getOperationType()));
            e.setPhone(userEntity.getPhone());
            e.setName(userEntity.getName());
        });
        return ConvertorHelper.convert(entityList, EmployeeTrackCo.class);
    }

    @Override
    public List<EmployeeTrackCo> getRealLocal(EmployeeRealTrackQuery query) {
        List<UserEntity> userEntities = new ArrayList<>();
        List<String> userPins = new ArrayList<>();
        if (StringUtils.isNotEmpty(query.getUserPin())) {
            userPins.add(query.getUserPin());
            userEntities.add(userGateway.getUserByPin(query.getUserPin()));
            log.info("employee pin:{}", query.getUserPin());
        } else {
            // 获取登陆用户关联的代理商下的所有用户
            UserDomainPageQuery entity = new UserDomainPageQuery();
            entity.setPageSize(Integer.MAX_VALUE);
            entity.setPageNum(1);
            PageDTO<UserEntity> pageList = userGateway.getPageList(entity);
            if(pageList != null){
                userEntities = pageList.getList();
                userPins = userEntities.stream().map(u -> u.getPin()).collect(Collectors.toList());
                log.info("employee pin:{}", userPins);
            }
        }
        // 获取最新轨迹id
        if (StringUtils.isEmpty(userPins)) {
            return new ArrayList<>();
        }
        List<EmployeeTrackEntity> employeeTrackEntities = employeeTrackGateway.getByUserPin(userPins);
        if (StringUtils.isEmpty(employeeTrackEntities)) {
            return new ArrayList<>();
        }
        // 获取轨迹
        userPins = employeeTrackEntities.stream().map(e -> e.getUserPin()).collect(Collectors.toList());
        List<Long> ids = employeeTrackEntities.stream().map(e -> e.getId()).collect(Collectors.toList());
        List<EmployeeTrackEntity> result = employeeTrackGateway.getRealLocal(userPins, ids);

        // 拼接姓名和电话
        Map<String, List<UserEntity>> userEntityMap = userEntities.stream().collect(Collectors.groupingBy(UserEntity::getPin));
        result.forEach(c -> {
            c.setName(Optional.ofNullable(userEntityMap.get(c.getUserPin())).map(s -> s.get(0)).map(UserEntity::getName).orElse(null));
            c.setPhone(Optional.ofNullable(userEntityMap.get(c.getUserPin())).map(s -> s.get(0)).map(UserEntity::getPhone).orElse(null));
        });
        return ConvertorHelper.convert(result, EmployeeTrackCo.class);
    }

}
