package com.xyy.ebike.management.app.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.xyy.ebike.management.api.dataobject.DisabledDoorsDO;
import org.apache.ibatis.annotations.Mapper;

/**
 * @author JIA BOYAN
 * @date 2025/8/22
 * 禁用门信息Mapper接口
 * 继承BaseMapper获得基本CRUD操作
 */
@Mapper
public interface DisabledDoorsMapper extends BaseMapper<DisabledDoorsDO> {

}

