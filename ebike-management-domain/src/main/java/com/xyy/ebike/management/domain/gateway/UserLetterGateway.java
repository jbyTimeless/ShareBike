package com.xyy.ebike.management.domain.gateway;

import com.xyy.ebike.management.domain.entity.UserLetterEntity;

import java.util.List;

/**
 * <p>
 * 站内信模板表 服务类
 * </p>
 *
 * @author liu'li'yi
 * @since 2022-02-21
 */
public interface UserLetterGateway {

    Integer create(UserLetterEntity entity);

    List<UserLetterEntity> countByRecordId(List<Long> recordIds);

    List<UserLetterEntity> listByRecordId(Long recordId);
}
