package com.xyy.ebike.management.app.impl;

import com.xyy.common.utils.CommandContextHolder;
import com.xyy.common.utils.ConvertorHelper;
import com.xyy.ebike.management.api.clientobject.AccountCO;
import com.xyy.ebike.management.api.dto.BaseCmd;
import com.xyy.ebike.management.api.dto.SubAccountCmd;
import com.xyy.ebike.management.app.AccountService;
import com.xyy.ebike.management.common.constant.ManagementMsgCode;
import com.xyy.ebike.management.common.enums.AccountStatusEnum;
import com.xyy.ebike.management.common.enums.AuthStatusEnum;
import com.xyy.ebike.management.domain.entity.AccountEntity;
import com.xyy.ebike.management.domain.entity.SubAccountEntity;
import com.xyy.ebike.management.domain.entity.UserEntity;
import com.xyy.ebike.management.domain.gateway.AccountGateway;
import com.xyy.ebike.management.domain.gateway.SubAccountGateway;
import com.xyy.ebike.management.domain.gateway.UserGateway;
import com.xyy.ebike.management.domain.gateway.refresh.TenantSplitConfigManager;
import com.xyy.exception.BizException;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.collections4.CollectionUtils;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

/**
 * @author wxd
 * @date 2022-07-22 17:40
 */
@Service
@Slf4j
public class AccountServiceImpl implements AccountService {
    @Resource
    private AccountGateway accountGateway;

    @Resource
    private UserGateway userGateway;

    @Resource
    private SubAccountGateway subAccountGateway;

    @Resource
    private TenantSplitConfigManager tenantSplitConfigManager;

    @Override
    public AccountCO info(BaseCmd cmd) {
        AccountEntity accountEntity = new AccountEntity().setAgentId(CommandContextHolder.getTenantId());
        UserEntity user = userGateway.getUserByPin(CommandContextHolder.getPin());
        if (user == null) {
            throw new BizException(ManagementMsgCode.USER_NOT_FOUND);
        }
        accountEntity.setLoginNo(user.getPhone().substring(user.getPhone().indexOf("-") + 1));
        List<AccountCO> list = ConvertorHelper.convert(tenantSplitConfigManager.getAccountList(CommandContextHolder.getTenantId()), AccountCO.class);
        log.info("getAccountInfo list from cache => {}", list);
        if (CollectionUtils.isEmpty(list)) {
            return new AccountCO();
        } else {
            List<AccountCO> filterAccount = list.stream().filter(info -> accountEntity.getLoginNo().equals(info.getLoginNo())).collect(Collectors.toList());
            if (CollectionUtils.isEmpty(filterAccount)) {
                return new AccountCO();
            } else {
                AccountCO account = filterAccount.get(0);
                String loginNo = account.getLoginNo();
                List<AccountCO> masterAccounts = list.stream().filter(info -> info.getAccountLevel() == 0).collect(Collectors.toList());
                AccountCO masterAccount = null;
                if(masterAccounts != null && masterAccounts.size() > 0){
                    masterAccount = masterAccounts.get(0);
                }
                if (masterAccount == null) {
                    account.setAuthStatus(AuthStatusEnum.UN_REGISTER.getCode());
                    return account;
                } else {
                    account.setAuthStatus(AuthStatusEnum.REGISTER.getCode());
                }
                if (loginNo.equals(masterAccount.getLoginNo())) {
                    account.setAuthStatus(AuthStatusEnum.AUTHENTICATION.getCode());
                } else {
                    SubAccountEntity subAccountManage = subAccountGateway.info(loginNo);
                    if (subAccountManage == null) {
                        account.setAuthStatus(AuthStatusEnum.ILLEGAL_SUB_ACCOUNT.getCode());
                    } else {
                        account.setAuthStatus(AuthStatusEnum.LEGAL_SUB_ACCOUNT.getCode());
                        if (AccountStatusEnum.SUCCESS.getCode().equals(account.getStatus())) {
                            account.setAuthStatus(AuthStatusEnum.SUB_ACCOUNT_REGISTER.getCode());
                        } else {
                            account.setAuthStatus(AuthStatusEnum.SUB_ACCOUNT_UN_REGISTER.getCode());
                        }
                    }
                }
                return account;
            }
        }
    }

    @Override
    public List<AccountCO> list(BaseCmd cmd) {
        ArrayList<AccountCO> list = new ArrayList<>();
        UserEntity user = userGateway.getUserByPin(CommandContextHolder.getPin());
        if (user == null) {
            throw new BizException(ManagementMsgCode.USER_NOT_FOUND);
        }
        // 获取主账户
        AccountEntity account = accountGateway.getAccountByPhone(user.getPhone());
        if (account != null) {
            List<SubAccountEntity> subAccountList;
            if (0 == account.getAccountLevel()) {
                // 主账户 查所有
                subAccountList = subAccountGateway.list("");
            } else {
                // 子账户 查自己
                subAccountList = subAccountGateway.list(user.getPhone().substring(user.getPhone().indexOf("-") + 1));
            }
            if (!subAccountList.isEmpty()) {
                // 数据处理
                subAccountList.forEach(subAccount -> {
                    AccountEntity info = accountGateway.info(new AccountEntity().setLoginNo(subAccount.getLoginNo()));
                    if (info == null) {
                        AccountCO accountCO = new AccountCO().setLoginNo(subAccount.getLoginNo()).setAgentId(CommandContextHolder.getTenantId()).setStatus(0);
                        list.add(accountCO);
                    } else {
                        list.add(ConvertorHelper.copyProperties(info, AccountCO.class));
                    }
                });
            }
        } else {
            throw new BizException(ManagementMsgCode.NO_PERMISSION);
        }
        return list;

    }

    @Override
    public Boolean addSub(SubAccountCmd cmd) {
        // 判断手机号是否存在
        SubAccountEntity entity = subAccountGateway.info(cmd.getLoginNo());
        if (entity != null) {
            throw new BizException(ManagementMsgCode.COMPONENT_NAME_EXISTS);
        }
        SubAccountEntity subAccountEntity = new SubAccountEntity().setAgentId(CommandContextHolder.getTenantId())
                .setLoginNo(cmd.getLoginNo()).setCreateTime(LocalDateTime.now()).setUpdateTime(LocalDateTime.now())
                .setApplyUnBindCardFlag(0);
        subAccountGateway.add(subAccountEntity);
        return true;
    }

    @Override
    public List<AccountCO> listByTenant(BaseCmd cmd) {
        return ConvertorHelper.convert(tenantSplitConfigManager.getAccountList(CommandContextHolder.getTenantId()), AccountCO.class);
    }
}
