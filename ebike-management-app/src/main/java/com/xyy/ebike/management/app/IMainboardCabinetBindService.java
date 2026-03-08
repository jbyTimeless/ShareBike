package com.xyy.ebike.management.app;

import com.baomidou.mybatisplus.extension.service.IService;
import com.xyy.dto.Result;
import com.xyy.ebike.management.api.co.MainboardRequest;
import com.xyy.ebike.management.api.dataobject.MainboardCabinetBindDO;
import com.xyy.ebike.management.api.vo.BatterySwapCabinetVo;

import java.util.List;

public interface IMainboardCabinetBindService extends IService<MainboardCabinetBindDO> {

    Result<MainboardCabinetBindDO> selectOneByField(MainboardCabinetBindDO mcbd);

    Result<List<MainboardCabinetBindDO>> selectListByField(MainboardCabinetBindDO mcb);

    String getMainboardIdByCabinetNo(String cabinetNo);

    String getCabinetNoByMainboardNo(String mainboardNo);

    Boolean updateByMainboardId(MainboardRequest request);


    Boolean existsByMainboardId(String mainboardId);

    Boolean deleteBind(String mainboardId);

}
