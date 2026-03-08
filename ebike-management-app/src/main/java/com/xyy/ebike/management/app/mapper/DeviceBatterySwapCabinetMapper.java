package com.xyy.ebike.management.app.mapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.toolkit.Constants;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.xyy.ebike.management.api.dataobject.DeviceBatterySwapCabinetDO;
import com.xyy.ebike.management.api.vo.BatterySwapCabinetVo;
import com.xyy.ebike.management.api.vo.CabMapVo;
import com.xyy.ebike.management.api.vo.UniSwapCabinetVo;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;


@Mapper
public interface DeviceBatterySwapCabinetMapper extends BaseMapper<DeviceBatterySwapCabinetDO> {
    void saveOrUpdateByDevId(DeviceBatterySwapCabinetDO cabinetDO);

    int updateByDevId(DeviceBatterySwapCabinetDO cabinetDO);

    @Select("SELECT " +
            "c.id AS id, " +
            "c.dev_id AS mainBoardNo, " +
            "b.cabinet_no AS cabinetNo, " +
            "c.csq AS csq, " +
            "c.iccid AS iccid, " +
            "c.imei AS imei, " +
            "c.longitude AS longitude, " +
            "c.latitude AS latitude, " +
            "c.cabStatus AS cabStatus, " +
            "c.cabVoltage AS cabVoltage, " +
            "c.cabCurrent AS cabCurrent, " +
            "c.cabPower AS cabPower, " +
            "c.cabElectricity AS cabElectricity, " +
            "c.cabIsEnable AS cabIsEnable, " +
            "c.cabDoorNum AS cabDoorNum, " +
            "c.availableEmptyDoorNum AS availableEmptyDoorNum, " +
            "c.availableBatNum_48v AS availableBatNum48v, " +
            "c.availableBatNum_60v AS availableBatNum60v, " +
            "c.availableBatNum_72v AS availableBatNum72v, " +
            "c.maxChgCurrent AS maxChgCurrent, " +
            "c.isWaterFP AS isWaterFP, " +
            "c.fireProtecSta AS fireProtecSta, " +
            "c.fireFightBatVoltage AS fireFightBatVoltage, " +
            "c.fireFightBatCurrent AS fireFightBatCurrent, " +
            "c.fireFightPumpCurrent AS fireFightPumpCurrent, " +
            "c.smokeSta AS smokeSta, " +
            "c.waterSta AS waterSta, " +
            "c.cabTemperature AS cabTemperature, " +
            "c.fanSta AS fanSta, " +
            "c.ledSta AS ledSta, " +
            "c.mainSwVer AS mainSwVer, " +
            "c.mainHwVer AS mainHwVer, " +
            "c.upsFwVer AS upsFwVer, " +
            "c.CabTmpThreshold AS cabTmpThreshold, " +
            "c.CabVolum AS cabVolum, " +
            "c.CabReboot AS cabReboot, " +
            "c.SocThreshold AS socThreshold, " +
            "c.qrCode AS qrCode, " +
            "c.site_id AS siteId," +
            "c.rumTime AS rumTime, " +
            "c.txn_no AS txnNo, " +
            "ec.name AS memberOf, " +
            "c.create_time AS createTime, " +
            "c.update_time AS updateTime, " +
            "c.operate_time AS operateTime " +
            "FROM ebike_management.t_management_device_batteryswapcabinet c " +
            "LEFT JOIN ebike_management.t_management_mainboard_cabinet_bind b " +
            "ON c.dev_id = b.mainboard_id " +
            "LEFT JOIN ebike_user.entity_config ec " +
            "ON ec.code = c.member_of COLLATE utf8mb4_unicode_ci " +
            "${ew.customSqlSegment}")
    Page<BatterySwapCabinetVo> selectPageWithBind(
            Page<BatterySwapCabinetVo> page,
            @Param(Constants.WRAPPER) QueryWrapper<BatterySwapCabinetVo> queryWrapper
    );


    @Select("SELECT " +
            "c.id AS id, " +
            "c.dev_id AS mainBoardNo, " +
            "b.cabinet_no AS cabinetNo, " +
            "c.csq AS csq, " +
            "c.iccid AS iccid, " +
            "c.imei AS imei, " +
            "c.longitude AS longitude, " +
            "c.latitude AS latitude, " +
            "c.cabStatus AS cabStatus, " +
            "c.cabVoltage AS cabVoltage, " +
            "c.cabCurrent AS cabCurrent, " +
            "c.cabPower AS cabPower, " +
            "c.cabElectricity AS cabElectricity, " +
            "c.cabIsEnable AS cabIsEnable, " +
            "c.cabDoorNum AS cabDoorNum, " +
            "c.availableEmptyDoorNum AS availableEmptyDoorNum, " +
            "c.availableBatNum_48v AS availableBatNum48v, " +
            "c.availableBatNum_60v AS availableBatNum60v, " +
            "c.availableBatNum_72v AS availableBatNum72v, " +
            "c.maxChgCurrent AS maxChgCurrent, " +
            "c.isWaterFP AS isWaterFP, " +
            "c.fireProtecSta AS fireProtecSta, " +
            "c.fireFightBatVoltage AS fireFightBatVoltage, " +
            "c.fireFightBatCurrent AS fireFightBatCurrent, " +
            "c.fireFightPumpCurrent AS fireFightPumpCurrent, " +
            "c.smokeSta AS smokeSta, " +
            "c.waterSta AS waterSta, " +
            "c.cabTemperature AS cabTemperature, " +
            "c.fanSta AS fanSta, " +
            "c.ledSta AS ledSta, " +
            "c.mainSwVer AS mainSwVer, " +
            "c.mainHwVer AS mainHwVer, " +
            "c.upsFwVer AS upsFwVer, " +
            "c.CabTmpThreshold AS cabTmpThreshold, " +
            "c.CabVolum AS cabVolum, " +
            "c.CabReboot AS cabReboot, " +
            "c.SocThreshold AS socThreshold, " +
            "c.qrCode AS qrCode, " +
            "c.rumTime AS rumTime, " +
            "c.site_id AS siteId," +
            "c.member_of AS memberOf, " +
            "c.txn_no AS txnNo, " +
            "c.create_time AS createTime, " +  // 注意这里的逗号后有空格
            "c.update_time AS updateTime " +    // 关键：在末尾添加空格，与FROM分隔
            "FROM t_management_device_batteryswapcabinet c " +
            "LEFT JOIN t_management_mainboard_cabinet_bind b " +
            "ON c.dev_id = b.mainboard_id " +
            "${ew.customSqlSegment}")
    Page<UniSwapCabinetVo> selectUniPageWithBind(Page<UniSwapCabinetVo> page,@Param(Constants.WRAPPER) QueryWrapper<UniSwapCabinetVo> queryWrapper);




    List<CabMapVo> cabMap();


}
