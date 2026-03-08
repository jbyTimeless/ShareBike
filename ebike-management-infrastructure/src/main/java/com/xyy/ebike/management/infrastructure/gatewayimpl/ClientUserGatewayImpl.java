package com.xyy.ebike.management.infrastructure.gatewayimpl;

import com.xyy.common.utils.CommandContextHolder;
import com.xyy.common.utils.ConvertorHelper;
import com.xyy.common.utils.ResultHelper;
import com.xyy.ebike.management.domain.entity.ClientUserEntity;
import com.xyy.ebike.management.domain.gateway.ClientUserGateway;
import com.xyy.ebike.user.api.UserApi;
import com.xyy.ebike.user.api.dto.user.UserListQuery;
import com.xyy.ebike.user.api.dto.user.UserSearchCmd;
import com.xyy.profile.annotation.JProfiler;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.List;

/**
 * @author wxd
 * @date 2021-12-22 14:01
 */
@Service
public class ClientUserGatewayImpl implements ClientUserGateway {

    @Resource
    private UserApi userApi;

    @JProfiler
    @Override
    public List<ClientUserEntity> getByPins(List<String> pins) {
        UserListQuery query = CommandContextHolder.genParam(UserListQuery.class);
        query.setPins(pins);
        return ConvertorHelper.convert(ResultHelper.getResultData(userApi.getUserList(query)), ClientUserEntity.class);
    }

    @Override
    public ClientUserEntity getByPhone(String phone) {
        UserSearchCmd cmd = CommandContextHolder.genParam(UserSearchCmd.class);
        cmd.setType(1);
        cmd.setPhone(phone);
        return ConvertorHelper.copyProperties(ResultHelper.getResultData(userApi.search(cmd)), ClientUserEntity.class);
    }
}
