package com.xyy.ebike.management.infrastructure.gatewayimpl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.xyy.common.utils.ConvertorHelper;
import com.xyy.dto.PageDTO;
import com.xyy.dto.PageQuery;
import com.xyy.ebike.management.common.constant.ManagementMsgCode;
import com.xyy.ebike.management.common.utils.StringUtils;
import com.xyy.ebike.management.domain.entity.DictTypeEntity;
import com.xyy.ebike.management.domain.gateway.DictTypeGateway;
import com.xyy.ebike.management.infrastructure.gatewayimpl.database.dataobject.DictTypeDO;
import com.xyy.ebike.management.infrastructure.gatewayimpl.database.mapper.DictTypeMapper;
import com.xyy.exception.BizException;
import com.xyy.profile.annotation.JProfiler;
import com.xyy.starter.operationlog.annotation.OptLog;
import com.xyy.starter.operationlog.constant.OperationTypeEnum;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;
import java.util.List;

/**
 * @author liu'li'yi
 * @description
 * @date 2021/11/5 17:16
 */
@Component
public class DictTypeGatewayImpl implements DictTypeGateway {

    @Resource
    private DictTypeMapper dictTypeMapper;

    @JProfiler
    @Override
    @OptLog(businessType = OperationTypeEnum.DICT_TYPE_ADD)
    public Integer create(DictTypeEntity entity) {
        isHaveTheSameOne(entity.getType());
        return dictTypeMapper.insert(ConvertorHelper.copyProperties(entity, DictTypeDO.class));
    }

    @JProfiler
    @Override
    @OptLog(businessType = OperationTypeEnum.DICT_TYPE_UPDATE)
    public Integer update(DictTypeEntity entity) {
        isHaveTheSameOne(entity.getType());
        return dictTypeMapper.updateById(ConvertorHelper.copyProperties(entity, DictTypeDO.class));
    }

    @JProfiler
    @Override
    @OptLog(businessType = OperationTypeEnum.DICT_TYPE_DELETE)
    public Integer delete(Long id) {
        return dictTypeMapper.deleteById(id);
    }

    @JProfiler
    @Override
    @OptLog(businessType = OperationTypeEnum.DICT_TYPE_PAGE)
    public PageDTO<DictTypeEntity> getPageList(PageQuery query) {
        DictTypeEntity entity = ConvertorHelper.copyProperties(query, DictTypeEntity.class);
        LambdaQueryWrapper<DictTypeDO> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(StringUtils.isNotEmpty(entity.getType()), DictTypeDO::getType, entity.getType())
                .eq(StringUtils.isNotEmpty(entity.getName()), DictTypeDO::getName, entity.getName())
                .eq(StringUtils.isNotNull(entity.getStatus()), DictTypeDO::getStatus, entity.getStatus());
        Page page = new Page(query.getPageNum(), query.getPageSize());
        Page<DictTypeDO> doPage = dictTypeMapper.selectPage(page, queryWrapper);
        return ConvertorHelper.convert(doPage, DictTypeEntity.class);
    }

    @JProfiler
    @Override
    @OptLog(businessType = OperationTypeEnum.DICT_TYPE_LIST)
    public List<DictTypeEntity> getList() {
        return ConvertorHelper.convert(dictTypeMapper.selectList(null), DictTypeEntity.class);
    }

    /**
     * 查看数据库内是否有与当前类型 相同的字典类型存在
     *
     * @param type 字典类型名称
     */
    private void isHaveTheSameOne(String type) {
        DictTypeDO dictTypeDO = dictTypeMapper.selectOne(new LambdaQueryWrapper<DictTypeDO>()
                .eq(DictTypeDO::getType, type));
        if (StringUtils.isNotNull(dictTypeDO)) {
            throw new BizException(ManagementMsgCode.DICT_TYPE_ALREADY_EXISTS);
        }
    }
}
