package com.xyy.ebike.management.domain.gateway;

import com.xyy.dto.PageDTO;
import com.xyy.ebike.management.domain.entity.PhoneTenantEntity;
import com.xyy.ebike.management.domain.entity.UserEntity;
import com.xyy.ebike.management.domain.entity.UserPwdEntity;
import com.xyy.ebike.management.domain.query.UserDomainPageQuery;

import java.util.List;
import java.util.Map;

/**
 * @author chenll
 * @version 1.0.0
 * @ClassName UserGateway.java
 * @Description
 * @createTime 2021年11月02日 11:58:00
 */
public interface UserGateway {
    Long create(UserEntity entity);

    Integer update(UserEntity entity);

    Integer batchUpdate(List<String> pins, Integer type);

    Integer updateByPhone(String phone, UserEntity entity);

    Integer delete(Long id);

    PageDTO<UserEntity> getPageList(UserDomainPageQuery query);

    UserEntity getUserById(Long id);

    UserEntity getUser(String phone);

    List<UserEntity> getUserListByPin(String[] pins);

    /**
     * 根据手机号获取用户
     *
     * @param phone 手机号
     * @return
     */
    UserEntity getUserByPhone(String phone);

    UserEntity getUserByEmail(String email);

    UserEntity getUserByPin(String pin);

    List<UserEntity> getUserByRoleId(Long id);

    List<UserEntity> listByIds(List<Long> ids);

    List<UserEntity> getList();

    Long[] getRoleIds(String pin);

    List<UserEntity> getByName(String name);

    List<UserEntity> getByNameAndPhone(String name, String phone);

    Integer status(Long id);

    List<UserEntity> getUserList(UserEntity copyProperties);

    Boolean izServicePermission(String pin, Long serviceId);

    List<UserEntity> getUserByServiceId(Long serviceId);

    List<PhoneTenantEntity> selectPhoneTenants(String phone, String password);

    List<UserEntity> listByServiceIds(List<Long> ids);

    void updateLastLogin(String pin);

    PageDTO<UserEntity> stationPage(int pageNum, int pageSize);

    List<UserEntity> list(UserEntity userEntity);

    Boolean isSuperAdmin(String phone);

    Boolean noPassword(String pin);

    Boolean updatePassword(UserPwdEntity entity);

    String secretPwd(String pwd);

    UserEntity detail(String pin);

    List<UserEntity> listByRoleIds(List<Long> roleIds);

    boolean isRoot(Long userId);

    boolean isRoot(UserEntity user);

    boolean isRoot(String pin);

    void updateTenantId(List<Long> ids, String tenantId);

    Map<String,Integer> getCountByTenantId();

    Map<Long,Integer> getCountByRoleId();

    Boolean isSuperRoot(String pin);
}
