package com.xyy.ebike.management.infrastructure.gatewayimpl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.xyy.common.utils.CommandContextHolder;
import com.xyy.common.utils.ConvertorHelper;
import com.xyy.ebike.management.common.utils.StringUtils;
import com.xyy.ebike.management.domain.entity.AccountEntity;
import com.xyy.ebike.management.domain.gateway.AccountGateway;
import com.xyy.ebike.management.infrastructure.gatewayimpl.database.dataobject.AccountDO;
import com.xyy.ebike.management.infrastructure.gatewayimpl.database.mapper.AccountMapper;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.List;

/**
 * @author wxd
 * @date 2022-07-22 17:41
 */
@Service
@Slf4j
public class AccountGatewayImpl implements AccountGateway {

    @Resource
    private AccountMapper accountMapper;

    @Override
    public AccountEntity info(AccountEntity accountEntity) {
        LambdaQueryWrapper<AccountDO> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(AccountDO::getAgentId, CommandContextHolder.getTenantId());
        wrapper.eq(AccountDO::getLoginNo, accountEntity.getLoginNo());
        wrapper.last("limit 1");
        return ConvertorHelper.copyProperties(accountMapper.selectOne(wrapper), AccountEntity.class);
    }

    @Override
    public AccountEntity getMasterAccount(String phone) {
        LambdaQueryWrapper<AccountDO> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(AccountDO::getLoginNo, phone);
        wrapper.eq(AccountDO::getAgentId, CommandContextHolder.getTenantId());
        wrapper.eq(AccountDO::getAccountLevel, 0);
        wrapper.last("limit 1");
        return ConvertorHelper.copyProperties(accountMapper.selectOne(wrapper), AccountEntity.class);
    }

    @Override
    public AccountEntity getAccountByPhone(String phone) {
        LambdaQueryWrapper<AccountDO> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(AccountDO::getLoginNo, phone);
        wrapper.eq(AccountDO::getAgentId, CommandContextHolder.getTenantId());
        wrapper.last("limit 1");
        return ConvertorHelper.copyProperties(accountMapper.selectOne(wrapper), AccountEntity.class);
    }

    @Override
    public List<AccountEntity> list(AccountEntity entity) {
        LambdaQueryWrapper<AccountDO> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(AccountDO::getAgentId, CommandContextHolder.getTenantId());
        wrapper.eq(StringUtils.isNotNull(entity.getStatus()), AccountDO::getStatus, entity.getStatus());
        return ConvertorHelper.convert(accountMapper.selectList(wrapper), AccountEntity.class);
    }

    /**
     * 获取所有saas的分账客户列表
     * status = 2 注册完成
     * izSaas = 1 saas客户
     *
     * @return
     */
    @Override
    public List<AccountEntity> all() {
        LambdaQueryWrapper<AccountDO> wrapper = new LambdaQueryWrapper<>();
//        wrapper.eq(AccountDO::getStatus, 2);
        wrapper.eq(AccountDO::getIzSaas,1);
        return ConvertorHelper.convert(accountMapper.selectList(wrapper), AccountEntity.class);
    }
}
