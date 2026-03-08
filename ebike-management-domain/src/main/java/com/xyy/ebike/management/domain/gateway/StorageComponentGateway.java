package com.xyy.ebike.management.domain.gateway;

import com.xyy.dto.PageDTO;
import com.xyy.ebike.management.domain.entity.StorageBatteryEntity;
import com.xyy.ebike.management.domain.entity.StorageComponentAppEntity;
import com.xyy.ebike.management.domain.entity.StorageComponentEntity;
import com.xyy.ebike.management.domain.entity.StorageComponentNoEntity;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

/**
 * @Description TODO
 * @Author 余孛
 * @Date 2022/5/6 11:52
 */
public interface StorageComponentGateway {

    /**
     * 根据Rfid 获取fenceId 和 info 的映射
     * @param rfids
     * @return
     */
    Map<String,String> queryFendInfoByRfids(List<String> rfids);

    Integer saveOrUpdateFenceRfid(    Long fenceNo,String rfidNo);

    Integer batchInset(List<StorageComponentEntity> list);

    List<StorageComponentEntity> selectByComponentNo(String componentNo);

    Integer insert(StorageComponentEntity entity);

    StorageComponentAppEntity queryByComponentNo(StorageComponentNoEntity entity);

    PageDTO<StorageComponentEntity> pageList(Integer pageNum, Integer pageSize, StorageComponentEntity entity, LocalDateTime warehousingTimeStart, LocalDateTime warehousingTimeEnd);

    Integer edit(StorageComponentEntity entity);

    List<StorageComponentEntity> selectByComponentNoList(List<String> componentNoList);

    void batchUpdate(List<StorageComponentEntity> storageComponentEntityList);

    StorageBatteryEntity info(String componentNo);


}
