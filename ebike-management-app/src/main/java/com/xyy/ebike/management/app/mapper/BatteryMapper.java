package com.xyy.ebike.management.app.mapper;
// 位于 infrastructure/mapper 包

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;

import com.baomidou.mybatisplus.core.toolkit.Constants;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.xyy.ebike.management.api.co.LocationCmd;
import com.xyy.ebike.management.api.dataobject.ServiceSitesDO;
import com.xyy.ebike.management.api.dto.BatteryQueryParams;
import com.xyy.ebike.management.api.dataobject.DeviceBatteryDO;
import com.xyy.ebike.management.api.vo.BatteryDetailVo;
import com.xyy.ebike.management.api.vo.ServiceSitesVo;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.math.BigDecimal;
import java.util.List;

@Mapper
public interface BatteryMapper extends BaseMapper<DeviceBatteryDO> {

    /**
     * 分页查询电池列表
     * @param page 分页参数
     * @param params 查询条件
     * @return 分页结果
     */

    /**
     * 分页查询电池列表
     */
    @Select("<script>" +
            "SELECT " +
            "  b.id, " +
            "  b.battery_status AS status, " + // 注意：映射到DTO中的status字段
            "  b.total_voltage AS voltage, " +
            "  b.cell_temperature AS temperature, " +
            "  b.create_time " +
            "FROM t_management_device_battery_record b " +
            "WHERE 1=1 " +
            "ORDER BY b.create_time DESC " +
            "LIMIT #{params.pageNum}, #{params.pageSize}" + //
            "</script>")
    List<DeviceBatteryDO> selectBatteryList(@Param("params") BatteryQueryParams params);


    /**
     * 分页总数信息
     * @param params
     * @return
     */
    @Select("<script>" +
            "SELECT COUNT(1) " +
            "FROM t_management_device_battery_record b " +
            "WHERE 1=1 " +
            "<if test=\"params.batteryStatus != null\">AND b.battery_status = #{params.batteryStatus}</if> " +
            "</script>")
    Long selectBatteryCount(@Param("params") BatteryQueryParams params);


    /**
     * 根据设备ID查询电池
     * @param dev_id
     * @return
     */
    @Select("SELECT * FROM t_management_device_battery_record WHERE dev_id = #{dev_id}")
    DeviceBatteryDO selectByDeviceId(@Param("dev_id") String dev_id);


    void updateBattery(DeviceBatteryDO battery);

    @Select("SELECT * FROM ebike_management.t_management_device_battery_record")
    List<DeviceBatteryDO> selectAll();


    @Select("SELECT dev_id, battery_status, soc, create_time, update_time FROM ebike_management.t_management_device_battery_record")
    List<DeviceBatteryDO> selectSimpleList();

    List<DeviceBatteryDO> selectNearby(@Param("cmd") LocationCmd cmd);

    @Select("SELECT " +
            "b.id AS id, " +
            "b.dev_id AS devId, " +
            "b.txn_no AS txnNo, " +
            "b.location_type AS locationType, " +
            "b.longitude AS longitude, " +
            "b.latitude AS latitude, " +
            "b.gsm_cell_info AS gsmCellInfo, " +
            "b.gsm_signal_strength AS gsmSignalStrength, " +
            "b.battery_status AS batteryStatus, " +
            "b.speed_info AS speedInfo, " +
            "b.driving_mileage AS drivingMileage, " +
            "b.total_voltage AS totalVoltage, " +
            "b.total_current AS totalCurrent, " +
            "b.soc AS soc, " +
            "b.remaining_capacity AS remainingCapacity, " +
            "b.battery_cell_voltage_series_count AS batteryCellVoltageSeriesCount, " +
            "b.power_temperature AS powerTemperature, " +
            "b.cell_temperature AS cellTemperature, " +
            "b.ambient_temperature AS ambientTemperature, " +
            "b.battery_control AS batteryControl, " +
            "b.balance_flag AS balanceFlag, " +
            "b.total_discharge AS totalDischarge, " +
            "b.total_charge AS totalCharge, " +
            "b.estimated_discharge_time AS estimatedDischargeTime, " +
            "b.cycle_count AS cycleCount, " +
            "b.device_reset AS deviceReset, " +
            "b.motion_report_frequency AS motionReportFrequency, " +
            "b.static_report_frequency AS staticReportFrequency, " +
            "b.storage_report_frequency AS storageReportFrequency, " +
            "b.config_report_service AS configReportService, " +
            "b.cabinet_door_id AS cabinetDoorId, " +
            "b.swap_cabinet_device_id AS swapCabinetDeviceId, " +
            "b.bms_switch_c_fet_status AS bmsSwitchCFetStatus, " +
            "b.bms_switch_d_fet_status AS bmsSwitchDFetStatus, " +
            "b.bms_switch_setting AS bmsSwitchSetting, " +
            "b.battery_offline AS batteryOffline, " +
            "b.dtu_fault AS dtuFault, " +
            "b.bms_fault AS bmsFault, " +
            "b.bms_alarm AS bmsAlarm, " +
            "b.battery_type AS batteryType, " +
            "b.tenant_code AS tenantCode, " +
            "b.create_time AS createTime, " +
            "b.update_time AS updateTime, " +
            "ec.name AS memberOf " +
            "FROM ebike_management.t_management_device_battery_record b " +
            "LEFT JOIN ebike_user.entity_config ec " +
            "ON ec.code = b.member_of COLLATE utf8mb4_unicode_ci " +
            "${ew.customSqlSegment}")
    Page<DeviceBatteryDO> selectPageWithBind(Page<DeviceBatteryDO> page, @Param(Constants.WRAPPER) QueryWrapper<DeviceBatteryDO> queryWrapper);
}