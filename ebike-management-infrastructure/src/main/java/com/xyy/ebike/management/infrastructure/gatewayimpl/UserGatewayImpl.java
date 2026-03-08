package com.xyy.ebike.management.infrastructure.gatewayimpl;

import cn.hutool.core.date.LocalDateTimeUtil;
import com.alibaba.fastjson.JSONObject;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.core.metadata.OrderItem;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.google.common.base.Charsets;
import com.google.common.hash.Hashing;
import com.xyy.common.constant.MsgCodeEnum;
import com.xyy.common.utils.Assert;
import com.xyy.common.utils.CommandContextHolder;
import com.xyy.common.utils.ConvertorHelper;
import com.xyy.dto.PageDTO;
import com.xyy.ebike.management.common.config.ApplicationProperties;
import com.xyy.ebike.management.common.constant.ManagementMsgCode;
import com.xyy.ebike.management.common.utils.JsonUtils;
import com.xyy.ebike.management.common.utils.StringUtils;
import com.xyy.ebike.management.domain.entity.*;
import com.xyy.ebike.management.domain.gateway.*;
import com.xyy.ebike.management.domain.query.UserDomainPageQuery;
import com.xyy.ebike.management.infrastructure.config.properties.SuperAdminProperties;
import com.xyy.ebike.management.infrastructure.convertor.PageConvertorHelper;
import com.xyy.ebike.management.infrastructure.gatewayimpl.database.dataobject.*;
import com.xyy.ebike.management.infrastructure.gatewayimpl.database.dataobject.*;
import com.xyy.ebike.management.infrastructure.gatewayimpl.database.mapper.ServiceRoleMapper;
import com.xyy.ebike.management.infrastructure.gatewayimpl.database.mapper.UserMapper;
import com.xyy.exception.BizException;
import com.xyy.fastid.core.FastId;
import com.xyy.profile.annotation.JProfiler;
import com.xyy.starter.operationlog.annotation.OptLog;
import com.xyy.starter.operationlog.constant.OperationTypeEnum;
import com.xyy.ebike.management.domain.entity.*;
import com.xyy.ebike.management.domain.gateway.*;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.RandomStringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cloud.context.config.annotation.RefreshScope;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.CollectionUtils;

import javax.annotation.Resource;
import java.time.LocalDateTime;
import java.util.*;
import java.util.stream.Collectors;

/**
 * @author chenll
 * @version 1.0.0
 * @ClassName UserGatewayImpl.java
 * @Description
 * @createTime 2021年11月02日 11:59:00
 */
@Slf4j
@Service
@RefreshScope
public class UserGatewayImpl implements UserGateway {
    @Resource
    private UserMapper userMapper;

    @Resource
    private FastId fastId;

    @Resource
    private ServiceRoleMapper serviceRoleMapper;

    @Resource
    private ServiceRoleGateway serviceRoleGateway;

    @Resource
    private LoginDeviceGateway loginDeviceGateway;
    @Autowired
    private SuperAdminProperties superAdminProperties;

    @Resource
    private RoleGateway roleGateway;

    @Resource
    private TenantGateway tenantGateway;

    @Resource
    private ApplicationProperties applicationProperties;

    @JProfiler
    @Override
    @OptLog(businessType = OperationTypeEnum.BUS_USER_ADD)
    @Transactional
    public Long create(UserEntity entity) {
        UserDO userDO = ConvertorHelper.copyProperties(entity, UserDO.class);
        if (checkUserPhoneUnique(userDO)) {
            throw new BizException(ManagementMsgCode.USER_PHONE_NOT_UNIQUE);
        }
        userDO.setPin("b_" + Long.toHexString(fastId.nextId()));
        // 设置密码盐
        userDO.setPassword("");
//        userDO.setPassword(Hashing.sha256().newHasher().putString("123456", Charsets.UTF_8).hash().toString());
        if (StringUtils.isNotEmpty(entity.getRoleIds())) {
            // 用户的租户根据角色反查，如果用户有总部用户角色，则用户就是总部
            RoleEntity role = roleGateway.select(entity.getRoleIds()[0]);
            userDO.setTenantId(role.getTenantId());
            userDO.setRoleId(role.getId());
        }
        userDO.setId(fastId.nextId());
        userDO.setIzDevice(userDO.getIzDevice() != null && userDO.getIzDevice());
        userDO.setSalt(userDO.getSalt() == null ? "" : userDO.getSalt());
        userDO.setCreatedPin(CommandContextHolder.getPin());
        userDO.setUpdatedPin(CommandContextHolder.getPin());
        userDO.setCreatedAt(LocalDateTime.now());
        userDO.setUpdatedAt(LocalDateTime.now());
        userMapper.insertUser(userDO);
        return userDO.getId();
    }

    @JProfiler
    @Override
    @OptLog(businessType = OperationTypeEnum.BUS_USER_UPDATE)
    public Integer update(UserEntity entity) {
        log.info("entity:{}", JSONObject.toJSONString(entity));
        UserDO userDO = ConvertorHelper.copyProperties(entity, UserDO.class);
        if (checkUserPhoneUnique(userDO)) {
            throw new BizException(ManagementMsgCode.USER_PHONE_NOT_UNIQUE);
        }
        log.info("userDo:{}", JSONObject.toJSONString(userDO));
        if (StringUtils.isNotEmpty(entity.getRoleIds())) {
            // 用户的租户根据角色反查，如果用户有总部用户角色，则用户就是总部
            RoleEntity role = roleGateway.select(entity.getRoleIds()[0]);
            userDO.setTenantId(role.getTenantId());
            userDO.setRoleId(role.getId());
        }
        int count = userMapper.updateById(userDO);
        loginDeviceGateway.clean(userDO.getId());
        return count;
    }

    @Override
    public Integer batchUpdate(List<String> pins, Integer type) {
        if (CollectionUtils.isEmpty(pins)) {
            return 0;
        }
        // 1 启用   2 禁用  3 删除
        if (Objects.equals(type, 1)) {
            userMapper.update(new UserDO(), new LambdaUpdateWrapper<UserDO>().in(UserDO::getPin, pins).set(UserDO::getStatus, 1).last(" limit " + pins.size()));
        } else if (Objects.equals(type, 2)) {
            userMapper.update(new UserDO(), new LambdaUpdateWrapper<UserDO>().in(UserDO::getPin, pins).set(UserDO::getStatus, 0).last(" limit " + pins.size()));
            // 清除登录态
            loginDeviceGateway.cleanBatch(pins);
        } else if (Objects.equals(type, 3)) {
            batchDeleteUser(pins);
        } else {
            throw new BizException(ManagementMsgCode.PARAM_ERROR);
        }
        return 1;
    }

    private void batchDeleteUser(List<String> pins) {
        if (pins.isEmpty()) {
            return;
        }
        pins.forEach(pin -> {
            UserDO userDO = userMapper.selectOne(new LambdaQueryWrapper<UserDO>().eq(UserDO::getPin, pin).select(UserDO::getId).last("limit 1"));
            this.delete(userDO.getId());
        });
    }

    @JProfiler
    @Override
    public Integer updateByPhone(String phone, UserEntity entity) {
        UserDO userDO = ConvertorHelper.copyProperties(entity, UserDO.class);
        return userMapper.update(userDO, new LambdaQueryWrapper<UserDO>().eq(UserDO::getPhone, phone));
    }

    @JProfiler
    @Override
    @OptLog(businessType = OperationTypeEnum.BUS_USER_DELETE)
    @Transactional
    public Integer delete(Long id) {
        UserDO userDO = new UserDO();
        userDO.setId(id);
        String random = RandomStringUtils.randomAlphanumeric(15);
        userDO.setPhone(random);
        userDO.setIzDel(false);
        userMapper.updateById(userDO);
        loginDeviceGateway.clean(id);
        return userMapper.deleteById(id);
    }

    @JProfiler
    @Override
    @OptLog(businessType = OperationTypeEnum.BUS_USER_PAGE)
    public PageDTO<UserEntity> getPageList(UserDomainPageQuery query) {
        LambdaQueryWrapper<UserDO> queryWrapper = getUserWrapper(query);
        Page<UserDO> queryPage = new Page<>(query.getPageNum(), query.getPageSize());
        queryPage.setOrders(ConvertorHelper.convert(query.getOrders(), OrderItem.class));
        PageDTO<UserEntity> page = PageConvertorHelper.convert(userMapper.selectPage(queryPage, queryWrapper), UserEntity.class);
        if (StringUtils.isNull(query.getServiceId())) {
            Map<String, String> tenantMap = tenantGateway.selectTenant();
            List<UserEntity> users = page.getList().stream().filter(user -> {
                user.setRoleName(String.join(",", roleGateway.selectRoleNameByUserId(user.getId())));
                user.setTenantName(tenantMap.get(user.getTenantId()));
                return true;
            }).collect(Collectors.toList());
            page.setList(users);
        }
        return page;
    }

    private LambdaQueryWrapper<UserDO> getUserWrapper(UserDomainPageQuery query) {
        LambdaQueryWrapper<UserDO> queryWrapper = new LambdaQueryWrapper();
        if (StringUtils.isNotNull(query.getServiceId())) {
            // 通过服务区查询用户分页列表，用于员工轨迹页面
            Long[] userIds = serviceRoleGateway.getUserByServiceId(query.getServiceId());
            if (StringUtils.isEmpty(userIds)) {
                queryWrapper.isNull(UserDO::getId);
            } else {
                queryWrapper.in(UserDO::getId, userIds);
            }
        } else {
            queryWrapper.like(StringUtils.isNotBlank(query.getName()), UserDO::getName, query.getName());
            queryWrapper.eq(StringUtils.isNotNull(query.getStatus()), UserDO::getStatus, query.getStatus());
            queryWrapper.like(StringUtils.isNotEmpty(query.getPhone()), UserDO::getPhone, query.getPhone());
            queryWrapper.like(StringUtils.isNotEmpty(query.getProfession()), UserDO::getProfession, query.getProfession());
            if (StringUtils.isNotEmpty(query.getNameOrPhone())) {
                queryWrapper.and(wrapper -> wrapper.like(UserDO::getName, query.getNameOrPhone()).or(wrapper2 -> wrapper2.like(UserDO::getPhone, query.getNameOrPhone())));
            }
            // 角色列表，通过分部筛选
            if (StringUtils.isNotEmpty(query.getSubTenantId())) {
                List<Long> roleIds = roleGateway.list(new RoleEntity().setSubTenantId(query.getSubTenantId())).stream().map(RoleEntity::getId).collect(Collectors.toList());
                Long[] userIds = null;
                if (StringUtils.isNotEmpty(roleIds)) {
                    userIds = getUserByRoleIds(roleIds.toArray(new Long[roleIds.size()]));
                }
                getWrapper(queryWrapper, userIds);
            }
            if (StringUtils.isNotEmpty(query.getRoleIds())) {
                getWrapper(queryWrapper, getUserByRoleIds(query.getRoleIds()));
            }
            if (StringUtils.isNotEmpty(query.getStart()) && StringUtils.isNotEmpty(query.getEnd())) {
                queryWrapper.between(UserDO::getCreatedAt, LocalDateTimeUtil.parse(query.getStart(), "yyyyMMddHHmmss"), LocalDateTimeUtil.parse(query.getEnd(), "yyyyMMddHHmmss"));
            }
            // 总部查所有，分部根据租户id查
            boolean root = isRoot(CommandContextHolder.getPin());
            if (!root) {
                queryWrapper.eq(UserDO::getTenantId, CommandContextHolder.getTenantId());
            } else {
                // 总部用户 需要排除隐藏的租户
                if (!isSuperRoot(CommandContextHolder.getPin())) {
                    List<TenantEntity> entityList = tenantGateway.selectHideShare();
                    if (!CollectionUtils.isEmpty(entityList)) {
                        List<String> tenantList = entityList.stream().map(TenantEntity::getTenantId).collect(Collectors.toList());
                        queryWrapper.notIn(UserDO::getTenantId, tenantList);
                    }
                }
            }
            // 分部筛选查询
            queryWrapper.eq(StringUtils.isNotEmpty(query.getSubTenantId()), UserDO::getTenantId, query.getSubTenantId());
        }
        queryWrapper.orderByDesc(UserDO::getId);
        return queryWrapper;
    }

    private void getWrapper(LambdaQueryWrapper<UserDO> queryWrapper, Long[] userIds) {
        if (StringUtils.isNotEmpty(userIds)) {
            queryWrapper.in(UserDO::getId, userIds);
        } else {
            queryWrapper.eq(UserDO::getId, null);
        }
    }

    private Long[] getUserByRoleIds(Long[] roleIds) {
        return userMapper.selectList(new LambdaQueryWrapper<UserDO>().in(UserDO::getRoleId, roleIds)).stream().map(UserDO::getId).toArray(Long[]::new);
    }

    @JProfiler
    @Override
    @OptLog(businessType = OperationTypeEnum.BUS_USER_DETAILS_BY_ID)
    public UserEntity getUserById(Long id) {
        return ConvertorHelper.copyProperties(userMapper.selectById(id), UserEntity.class);
    }

    @JProfiler
    @Override
    @OptLog(businessType = OperationTypeEnum.BUS_USER_DETAILS_BY_PHONE)
    public UserEntity getUserByPhone(String phone) {
        return ConvertorHelper.copyProperties(userMapper.selectOne(new LambdaQueryWrapper<UserDO>().eq(UserDO::getPhone, phone)), UserEntity.class);
    }

    @JProfiler
    @Override
    @OptLog(businessType = OperationTypeEnum.BUS_USER_DETAILS_BY_EMAIL)
    public UserEntity getUserByEmail(String email) {
        return ConvertorHelper.copyProperties(userMapper.selectOne(new LambdaQueryWrapper<UserDO>().eq(UserDO::getEmail, email)), UserEntity.class);
    }

    @Override
    public UserEntity getUserByPin(String pin) {
        UserDO userDO = userMapper.selectOne(new LambdaQueryWrapper<UserDO>().eq(UserDO::getPin, pin));
        if (userDO != null) {
            UserEntity userEntity = ConvertorHelper.copyProperties(userDO, UserEntity.class);
            Map<String, String> tenantMap = tenantGateway.selectTenant();
            userEntity.setTenantName(tenantMap.get(userDO.getTenantId()));
            return userEntity;
        }
        return null;
    }

    @JProfiler
    @Override
    @OptLog(businessType = OperationTypeEnum.BUS_USER_LIST_BY_ROLEID)
    public List<UserEntity> getUserByRoleId(Long id) {
        return ConvertorHelper.convert(userMapper.selectList(new LambdaQueryWrapper<UserDO>().in(UserDO::getRoleId, id)), UserEntity.class);
    }

    @JProfiler
    @Override
    @OptLog(businessType = OperationTypeEnum.BUS_USER_DETAILS_BY_PHONE)
    public UserEntity getUser(String phone) {
        return ConvertorHelper.copyProperties(userMapper.selectOne(new LambdaQueryWrapper<UserDO>().eq(UserDO::getPhone, phone)), UserEntity.class);
    }

    @JProfiler
    @Override
    public List<UserEntity> getUserListByPin(String[] pins) {
        LambdaQueryWrapper<UserDO> wrapper = new LambdaQueryWrapper<>();
        return ConvertorHelper.convert(userMapper.selectList(wrapper.in(UserDO::getPin, pins)), UserEntity.class);
    }

    public boolean checkUserPhoneUnique(UserDO userDO) {
        Long userId = StringUtils.isNull(userDO.getId()) ? -1L : userDO.getId();
        UserDO user = userMapper.selectOne(new LambdaQueryWrapper<UserDO>().eq(UserDO::getPhone, userDO.getPhone()));
        if (StringUtils.isNotNull(user) && user.getId().longValue() != userId.longValue()) {
            // 手机号已存在
            return true;
        }
        return false;
    }

    @JProfiler
    @Override
    public List<UserEntity> listByIds(List<Long> ids) {
        return ConvertorHelper.convert(userMapper.selectList(new LambdaQueryWrapper<UserDO>().in(UserDO::getId, ids)), UserEntity.class);
    }

    @JProfiler
    @Override
    public List<UserEntity> getList() {
        List<UserDO> userDOS = userMapper.selectList(null);
        return ConvertorHelper.convert(userDOS, UserEntity.class);
    }


    @JProfiler
    @Override
    public Long[] getRoleIds(String pin) {
        UserEntity user = getUserByPin(pin);
        if (user == null) {
            throw new BizException(ManagementMsgCode.USER_NOT_FOUND);
        }
        return new Long[]{user.getRoleId()};
    }

    @Override
    public List<UserEntity> getByName(String name) {
        List<UserDO> list = userMapper.selectList(new LambdaQueryWrapper<UserDO>().like(StringUtils.isNotEmpty(name), UserDO::getName, name));
        return ConvertorHelper.convert(list, UserEntity.class);
    }

    @Override
    public List<UserEntity> getByNameAndPhone(String name, String phone) {
        List<UserDO> list = userMapper.selectList(new LambdaQueryWrapper<UserDO>().eq(StringUtils.isNotEmpty(name), UserDO::getName, name).eq(StringUtils.isNotEmpty(phone), UserDO::getPhone, phone));
        return ConvertorHelper.convert(list, UserEntity.class);
    }

    @Override
    public Integer status(Long id) {
        UserDO user = userMapper.selectById(id);
        log.info("update status: {}", JSONObject.toJSONString(user));
        if (StringUtils.isNotNull(user)) {
            user.setStatus(!user.getStatus());
            userMapper.updateById(user);
            loginDeviceGateway.clean(id);
        }
        return 0;
    }

    @Override
    public List<UserEntity> getUserByServiceId(Long serviceId) {
        Long[] userIds = serviceRoleGateway.getUserByServiceId(serviceId);
        if (StringUtils.isNotEmpty(userIds)) {
            return ConvertorHelper.convert(userMapper.selectList(new LambdaQueryWrapper<UserDO>().in(UserDO::getId, userIds)), UserEntity.class);
        }
        return new ArrayList<>();
    }

    @Override
    public Boolean izServicePermission(String pin, Long serviceId) {
        UserEntity user = getUserByPin(pin);
        if (user == null) {
            return false;
        }
        // 获取用户角色
        if (StringUtils.isNull(user.getRoleId())) {
            return false;
        }
        ServiceRoleDO serviceRole = serviceRoleMapper.selectOne(new LambdaQueryWrapper<ServiceRoleDO>().eq(ServiceRoleDO::getServiceId, serviceId).in(ServiceRoleDO::getRoleId, new Long[]{user.getRoleId()}).last("limit 1"));
        if (serviceRole == null) {
            return false;
        }
        return true;
    }

    @Override
    public List<UserEntity> getUserList(UserEntity userEntity) {
        LambdaQueryWrapper<UserDO> queryWrapper = new LambdaQueryWrapper();
        //用户状态设值
        if (null != userEntity.getStatus()) {
            queryWrapper.eq(UserDO::getStatus, userEntity.getStatus());
        }
        if (StringUtils.isNotNull(userEntity.getServiceId())) {
            // 获取服务区列表
            Long[] userIds = serviceRoleGateway.getUserByServiceId(userEntity.getServiceId());
            if (StringUtils.isEmpty(userIds)) {
                return new ArrayList<>();
            } else {
                queryWrapper.in(UserDO::getId, userIds);
            }
        }
        queryWrapper.eq(UserDO::getTenantId, CommandContextHolder.getTenantId());
        // 获取服务区对应所有用户的ID
        List<UserEntity> list = ConvertorHelper.convert(userMapper.selectList(queryWrapper), UserEntity.class);
        Map<String, String> tenantMap = tenantGateway.selectTenant();
        list.forEach(user -> {
            user.setRoleName(String.join(",", roleGateway.selectRoleNameByUserId(user.getId())));
            user.setTenantName(tenantMap.get(user.getTenantId()));
        });
        return list;
    }

    @Override
    public List<PhoneTenantEntity> selectPhoneTenants(String phone, String password) {
        if (StringUtils.isEmpty(phone)) {
            return null;
        }
        List<PhoneTenantDO> phoneTenantList = userMapper.selectPhoneTenants(phone);

        if (log.isInfoEnabled()) {
            log.info("查询手机号关联的租户列表 phone={}, tenantList", phone, JsonUtils.toJson(phoneTenantList));
        }

        if (phoneTenantList == null || phoneTenantList.isEmpty()) {
            return null;
        }
        List<PhoneTenantEntity> list = ConvertorHelper.convert(phoneTenantList, PhoneTenantEntity.class);
        return list;
    }

    @Override
    public List<UserEntity> listByServiceIds(List<Long> ids) {
        // 获取服务区对应的角色列表
        Long[] userIds = serviceRoleGateway.getUserByServiceIds(ids);
        if (StringUtils.isEmpty(userIds)) {
            return new ArrayList<>();
        }
        LambdaQueryWrapper<UserDO> wrapper = new LambdaQueryWrapper<>();
        return ConvertorHelper.convert(userMapper.selectList(wrapper.in(UserDO::getId, userIds).eq(UserDO::getStatus, 1)), UserEntity.class);
    }

    @Override
    public void updateLastLogin(String pin) {
        userMapper.update(new UserDO(), new LambdaUpdateWrapper<UserDO>().set(UserDO::getLastLogin, LocalDateTime.now()).eq(UserDO::getPin, pin));
    }

    @Override
    public PageDTO<UserEntity> stationPage(int pageNum, int pageSize) {
        List<UserEntity> userEntities = userMapper.stationPage((pageNum - 1) * pageSize, pageSize, CommandContextHolder.getTenantId());
        long count = userMapper.selectCount(new LambdaQueryWrapper<UserDO>().eq(UserDO::getTenantId, CommandContextHolder.getTenantId()));
        PageDTO<UserEntity> pageDTO = new PageDTO<UserEntity>();
        pageDTO.setPageSize(pageSize);
        pageDTO.setPageNum(pageNum);
        pageDTO.setCount(count);
        pageDTO.setList(userEntities);
        return pageDTO;
    }

    @Override
    public List<UserEntity> list(UserEntity userEntity) {
        LambdaQueryWrapper<UserDO> wrapper = getUserWrapper(new UserDomainPageQuery());
        return ConvertorHelper.convert(userMapper.selectList(wrapper), UserEntity.class);
    }

    @Override
    public Boolean isSuperAdmin(String phone) {
        List<String> superPhones = superAdminProperties.getPhoneList();
        return Optional.ofNullable(superPhones).orElse(new ArrayList<>()).contains(phone);
    }

    @Override
    public Boolean noPassword(String pin) {
        UserEntity entity = detail(pin);
        if (entity != null && StringUtils.isNotEmpty(entity.getPassword())) {
            return false;
        }
        return true;
    }

    @Override
    public Boolean updatePassword(UserPwdEntity entity) {
        LambdaUpdateWrapper<UserDO> wrapper = new LambdaUpdateWrapper<>();
        wrapper.set(UserDO::getPassword, secretPwd(entity.getNewPwd()));
        if (StringUtils.isEmpty(entity.getPin()) && StringUtils.isEmpty(entity.getPhone())) {
            throw new BizException(MsgCodeEnum.EXCEPTION, "手机号和pin不能同时为空");
        }
        wrapper.eq(StringUtils.isNotEmpty(entity.getPhone()), UserDO::getPhone, entity.getPhone());
        wrapper.eq(StringUtils.isNotEmpty(entity.getPin()), UserDO::getPin, entity.getPin());
        wrapper.last("limit 1");
        userMapper.update(null, wrapper);
        return true;
    }

    @Override
    public String secretPwd(String pwd) {
        return Hashing.sha256().newHasher().putString(pwd, Charsets.UTF_8).hash().toString();
    }

    @Override
    public UserEntity detail(String pin) {
        UserDO userDO = userMapper.selectOne(new LambdaQueryWrapper<UserDO>().eq(UserDO::getPin, pin));
        return ConvertorHelper.copyProperties(userDO, UserEntity.class);
    }

    @Override
    public List<UserEntity> listByRoleIds(List<Long> roleIds) {
        return ConvertorHelper.convert(userMapper.selectList(new LambdaQueryWrapper<UserDO>().in(UserDO::getRoleId, roleIds)), UserEntity.class);
    }

    /**
     * 修改为是否总部用户
     *
     * @param userId
     * @return
     */
    @Override
    public boolean isRoot(Long userId) {
        UserEntity user = getUserById(userId);
        return user != null && applicationProperties.isRootTenant(user.getTenantId());
    }

    @Override
    public boolean isRoot(UserEntity user) {
        Assert.notNull(user, MsgCodeEnum.EXCEPTION, "用户不存在");
        return isRoot(user.getId());
    }

    @Override
    public boolean isRoot(String pin) {
        UserEntity userEntity = getUserByPin(pin);
        return isRoot(userEntity);
    }

    @Override
    public void updateTenantId(List<Long> ids, String tenantId) {
        userMapper.update(new UserDO(), new LambdaUpdateWrapper<UserDO>().set(UserDO::getTenantId, tenantId).in(UserDO::getId, ids).last(" limit " + ids.size()));
    }

    @Override
    public Map<String, Integer> getCountByTenantId() {
        List<TenantCountDO> countDOList = userMapper.getCountByTenantId();
        return countDOList.stream().collect(Collectors.toMap(TenantCountDO::getTenantId, TenantCountDO::getCount, (k, v) -> k));
    }

    @Override
    public Map<Long, Integer> getCountByRoleId() {
        List<RoleCountDO> countDOList = userMapper.getCountByRoleId();
        return countDOList.stream().collect(Collectors.toMap(RoleCountDO::getRoleId, RoleCountDO::getCount, (k, v) -> k));
    }

    @Override
    public Boolean isSuperRoot(String pin) {
        if (StringUtils.isNotBlank(CommandContextHolder.getPin()) && CommandContextHolder.getPin().startsWith("b_")) {
            LambdaQueryWrapper<UserDO> wrapper = new LambdaQueryWrapper<>();
            wrapper.eq(UserDO::getPin, pin).last("limit 1");
            UserDO userDO = userMapper.selectOne(wrapper);
            if (Objects.nonNull(userDO)) {
                return isSuperAdmin(userDO.getPhone());
            } else {
                return false;
            }
        }
        return true;
    }
}
