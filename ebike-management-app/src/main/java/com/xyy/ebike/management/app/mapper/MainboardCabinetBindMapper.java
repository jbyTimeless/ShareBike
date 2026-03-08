package com.xyy.ebike.management.app.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.xyy.ebike.management.api.dataobject.MainboardCabinetBindDO;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface MainboardCabinetBindMapper extends BaseMapper<MainboardCabinetBindDO> {
    MainboardCabinetBindDO selectOneByField(MainboardCabinetBindDO mcbd);
    List<MainboardCabinetBindDO> selectListByField(MainboardCabinetBindDO mcb);
}
