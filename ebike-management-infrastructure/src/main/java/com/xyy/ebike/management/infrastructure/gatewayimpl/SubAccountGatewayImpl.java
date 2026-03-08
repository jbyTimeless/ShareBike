package com.xyy.ebike.management.infrastructure.gatewayimpl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.xyy.common.utils.CommandContextHolder;
import com.xyy.common.utils.ConvertorHelper;
import com.xyy.ebike.management.common.utils.StringUtils;
import com.xyy.ebike.management.domain.entity.SubAccountEntity;
import com.xyy.ebike.management.domain.gateway.SubAccountGateway;
import com.xyy.ebike.management.domain.gateway.refresh.SubAccountManager;
import com.xyy.ebike.management.infrastructure.gatewayimpl.database.dataobject.SubAccountDO;
import com.xyy.ebike.management.infrastructure.gatewayimpl.database.mapper.SubAccountMapper;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.List;
import java.util.stream.Collectors;

/**
 * @author wxd
 * @date 2022-07-25 09:19
 */
@Service
public class SubAccountGatewayImpl implements SubAccountGateway {

    @Resource
    private SubAccountMapper subAccountMapper;

    @Resource
    private SubAccountManager subAccountManager;

    @Override
    public List<SubAccountEntity> list(String phone) {
        LambdaQueryWrapper<SubAccountDO> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(StringUtils.isNotEmpty(phone), SubAccountDO::getLoginNo, phone);
        wrapper.eq(SubAccountDO::getAgentId, CommandContextHolder.getTenantId());
        return ConvertorHelper.convert(subAccountMapper.selectList(wrapper), SubAccountEntity.class);
    }

    @Override
    public void add(SubAccountEntity subAccountEntity) {
        subAccountMapper.insert(ConvertorHelper.copyProperties(subAccountEntity, SubAccountDO.class));
    }

    @Override
    public SubAccountEntity info(String loginNo) {
        List<SubAccountEntity> accountList = subAccountManager.getAccountList(CommandContextHolder.getTenantId());
        if(accountList == null){
            return null;
        }
        List<SubAccountEntity> subAccountList = accountList.stream().filter(info -> loginNo.equals(info.getLoginNo())).collect(Collectors.toList());
        if(subAccountList != null && subAccountList.size() > 0){
            return subAccountList.get(0);
        }else{
            return null;
        }
    }

    @Override
    public List<SubAccountEntity> all() {
        return ConvertorHelper.convert(subAccountMapper.selectList(new LambdaQueryWrapper<>()), SubAccountEntity.class);
    }
}
