package com.xyy.ebike.management.infrastructure.gatewayimpl.database.mapper;


import com.xyy.ebike.management.infrastructure.config.mybatisplus.mapper.MyBaseMapper;
import com.xyy.ebike.management.infrastructure.gatewayimpl.database.dataobject.StorageComponentConfigurationDO;
import org.apache.ibatis.annotations.Mapper;

/**
 * @Description 配件配置信息mapper接口
 * @Author 余孛
 * @Date 2022/5/5 11:22
 */
@Mapper
public interface StorageComponentConfigurationMapper extends MyBaseMapper<StorageComponentConfigurationDO> {
}
