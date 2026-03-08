package com.xyy.ebike.management.infrastructure.gatewayimpl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.xyy.common.utils.ConvertorHelper;
import com.xyy.common.utils.MessageUtils;
import com.xyy.dto.PageDTO;
import com.xyy.dto.PageQuery;
import com.xyy.ebike.management.common.constant.ManagementMsgCode;
import com.xyy.ebike.management.common.utils.JsonUtils;
import com.xyy.ebike.management.common.utils.StringUtils;
import com.xyy.ebike.management.domain.entity.DictDataEntity;
import com.xyy.ebike.management.domain.gateway.DictDataGateway;
import com.xyy.ebike.management.infrastructure.gatewayimpl.database.dataobject.DictDataDO;
import com.xyy.ebike.management.infrastructure.convertor.PageConvertorHelper;
import com.xyy.ebike.management.infrastructure.gatewayimpl.database.mapper.DictDataMapper;
import com.xyy.exception.BizException;
import com.xyy.profile.annotation.JProfiler;
import com.xyy.starter.operationlog.annotation.OptLog;
import com.xyy.starter.operationlog.constant.OperationTypeEnum;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

/**
 * @author liu'li'yi
 * @description 字典数DO操作据实现类
 * @date 2021/11/8 11:53
 */
@Component
@Slf4j
public class DictDataGatewayImpl implements DictDataGateway {

    @Autowired
    private DictDataMapper dictDataMapper;

    @JProfiler
    @Override
    @OptLog(businessType = OperationTypeEnum.DICT_DATA_ADD)
    public Integer create(DictDataEntity entity) {
        isHaveTheSameOne(entity.getType(), entity.getValue());
        return dictDataMapper.insert(ConvertorHelper.copyProperties(entity, DictDataDO.class));
    }

    @JProfiler
    @Override
    @OptLog(businessType = OperationTypeEnum.DICT_DATA_UPDATE)
    public Integer update(DictDataEntity entity) {
        isHaveTheSameOne(entity.getType(), entity.getValue());
        return dictDataMapper.updateById(ConvertorHelper.copyProperties(entity, DictDataDO.class));
    }

    @JProfiler
    @Override
    @OptLog(businessType = OperationTypeEnum.DICT_DATA_DELETE)
    public Integer delete(Long id) {
        return dictDataMapper.deleteById(id);
    }

    @JProfiler
    @Override
    @OptLog(businessType = OperationTypeEnum.DICT_DATA_PAGE)
    public PageDTO<DictDataEntity> getPageList(PageQuery pageQuery) {
        DictDataEntity entity = ConvertorHelper.copyProperties(pageQuery, DictDataEntity.class);
        LambdaQueryWrapper<DictDataDO> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(StringUtils.isNotEmpty(entity.getType()), DictDataDO::getType, entity.getType())
                .eq(StringUtils.isNotEmpty(entity.getLabel()), DictDataDO::getLabel, entity.getLabel())
                .eq(StringUtils.isNotNull(entity.getStatus()), DictDataDO::getStatus, entity.getStatus());
        Page page = new Page(pageQuery.getPageNum(), pageQuery.getPageSize());
        Page<DictDataDO> dictDataDOPage = dictDataMapper.selectPage(page, queryWrapper);
        return PageConvertorHelper.convert(dictDataDOPage, DictDataEntity.class);
    }

    public List<DictDataDO> getCommonConfig(String type){
        // 公共数据租户id为0
        List<DictDataDO> result = dictDataMapper.getCommonConfig("0",type);
        log.info("select common dict data:{}", JsonUtils.toJson(result));
        return result;
    }

    @JProfiler
    @Override
    @OptLog(businessType = OperationTypeEnum.DICT_DATA_LIST_BY_TYPE)
    public List<DictDataEntity> getListByType(List<String> types) {
        //获取公共的字典数据
        List<DictDataDO> commonData = new ArrayList<>();
        for (String type:types) {
            commonData.addAll(getCommonConfig(type));
        }
        List<DictDataDO> list = dictDataMapper.selectList(new LambdaQueryWrapper<DictDataDO>().in(DictDataDO::getType, types)
                .orderByAsc(DictDataDO::getSort));
        commonData.forEach(dictDataDO -> {
            dictDataDO.setLabel(MessageUtils.getLocaleMessage(dictDataDO.getLabel()));
            log.info("get dict data i18n :{}-{}",dictDataDO.getLabel(),MessageUtils.getLocaleMessage(dictDataDO.getLabel()));
        });
        list.addAll(commonData);
        log.info("get dict data end");
        return ConvertorHelper.convert(list, DictDataEntity.class);
    }

    /**
     * 查看数据库内是否有与当前类型 相同的字典数据存在
     *
     * @param value 字典数据值
     */
    private void isHaveTheSameOne(String type, Integer value) {
        DictDataDO dictDataDO = dictDataMapper.selectOne(new LambdaQueryWrapper<DictDataDO>().eq(DictDataDO::getType,type)
                .eq(DictDataDO::getValue, value));
        if (StringUtils.isNotNull(dictDataDO)) {
            throw new BizException(ManagementMsgCode.DICT_DATA_ALREADY_EXISTS);
        }
    }
}
