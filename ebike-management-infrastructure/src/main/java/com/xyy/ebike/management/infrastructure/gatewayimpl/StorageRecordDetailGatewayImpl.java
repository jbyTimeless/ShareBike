package com.xyy.ebike.management.infrastructure.gatewayimpl;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.xyy.common.utils.ConvertorHelper;
import com.xyy.dto.PageDTO;
import com.xyy.ebike.management.domain.entity.StorageRecordDetailEntity;
import com.xyy.ebike.management.domain.gateway.StorageRecordDetailGateway;
import com.xyy.ebike.management.domain.query.RecordDetailDomainQuery;
import com.xyy.ebike.management.infrastructure.gatewayimpl.database.dataobject.StorageRecordDetailDO;
import com.xyy.ebike.management.infrastructure.gatewayimpl.database.mapper.StorageRecordDetailMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * @Description 出入库记录信息明细gateway实现
 * @Author 余孛
 * @Date 2022/5/7 14:38
 */
@Service
public class StorageRecordDetailGatewayImpl implements StorageRecordDetailGateway {

    @Autowired
    private StorageRecordDetailMapper storageRecordDetailMapper;

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void bathSave(List<StorageRecordDetailEntity> storageRecordDetailEntityList) {
        List<StorageRecordDetailDO> storageRecordDetailDOList = ConvertorHelper.convert(storageRecordDetailEntityList, StorageRecordDetailDO.class);
        storageRecordDetailMapper.insertBatchSomeColumn(storageRecordDetailDOList);
    }

    @Override
    public PageDTO<StorageRecordDetailEntity> detailList(RecordDetailDomainQuery query) {
        long count = storageRecordDetailMapper.count(query);
        PageDTO<StorageRecordDetailEntity> pageDTO = new PageDTO<>();
        pageDTO.setPageNum(query.getPageNum());
        pageDTO.setPageSize(query.getPageSize());
        pageDTO.setOrders(query.getOrders());
        pageDTO.setCount(count);
        List<StorageRecordDetailEntity> list = storageRecordDetailMapper.pageList(new Page<>(query.getPageNum(), query.getPageSize()), query);
        pageDTO.setList(list);
        return pageDTO;
    }
}
