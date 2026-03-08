package com.xyy.ebike.management.controller;

import com.alibaba.fastjson.JSONObject;
import com.xyy.common.utils.Assert;
import com.xyy.common.utils.ResultHelper;
import com.xyy.dto.PageDTO;
import com.xyy.dto.Result;
import com.xyy.ebike.management.api.BatteryApi;
import com.xyy.ebike.management.api.co.*;
import com.xyy.ebike.management.api.dataobject.DeviceBatteryDO;
import com.xyy.ebike.management.api.dto.*;
import com.xyy.ebike.management.api.excel.BatteryDetailExportVo;
import com.xyy.ebike.management.api.query.*;
import com.xyy.ebike.management.api.vo.BatteryDetailVo;
import com.xyy.ebike.management.api.vo.DeviceBatteryWithRecordsVo;
import com.xyy.ebike.management.api.vo.EsSocHistoryVo;
import com.xyy.ebike.management.app.BatteryService;

import com.xyy.ebike.management.app.es.dto.DeviceBatteryES;
import com.xyy.ebike.management.app.es.service.EsQueryService;
import com.xyy.ebike.management.app.netty.ServerIpAddress;
import com.xyy.ebike.management.app.utils.ExcelUtils;
import com.xyy.ebike.management.common.enums.*;
import com.xyy.redis.RedisMapper;
import org.apache.commons.lang3.StringUtils;
import org.dromara.easyes.core.biz.EsPageInfo;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletResponse;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.*;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import java.util.stream.Collectors;

/**
 * @author liu'jia'qing
 * @description TODO
 * @date 2022/8/30 15:22
 */
@RestController
public class BatteryController implements BatteryApi {


    @Resource
    private BatteryService batteryService;

    @Autowired
    private RedisMapper redisMapper;

    @Autowired
    private ServerIpAddress serverIpAddress;

    @Autowired
    private EsQueryService esQueryService;

    @Override
    public Result<Integer> ztBatteryInfoCallback(ZtBatteryInfoCmd ztBatteryInfoCmd) {
        batteryService.ztBatteryInfoCallback(ztBatteryInfoCmd);
        return ResultHelper.success(1);
    }

    //1.查询所有的电池（需要具备分页功能，条件：电池电量）
    @Override
    public Result<PageDTO<DeviceBatteryDO>> listBatteries(BatteryQueryParams queryParams) {
        PageDTO<DeviceBatteryDO> pageResult= batteryService.queryBatteryList(queryParams);
        return ResultHelper.success(pageResult);
    }


    @Override
    public Result getBatteryByDeviceId(DeviceIdRequest deviceID) {
        String devIdStr = deviceID.getDeviceId();
        if (StringUtils.isBlank(devIdStr)) {
            return ResultHelper.exception("设备ID不能为空");
        }

        List<String> devIds = Arrays.stream(devIdStr.split(","))
                .map(String::trim)
                .filter(StringUtils::isNotBlank)
                .distinct()
                .collect(Collectors.toList());

        if (devIds.isEmpty()) {
            return ResultHelper.exception("设备ID不能为空");
        }

        List<DeviceBatteryDO> result;
        if (devIds.size() == 1) {
            DeviceBatteryDO battery = batteryService.findByDeviceId(devIds.get(0));
            result = battery != null ? Collections.singletonList(battery) : Collections.emptyList();
        } else {
            result = batteryService.findByDeviceIds(devIds);
        }

        if (result.isEmpty()) {
            return ResultHelper.exception("未找到设备ID对应的电池信息");
        }

        return ResultHelper.success(
                devIds.size() == 1 ? result.get(0) : result
        );
    }


    @Override
    public Result<PageDTO<DeviceBatteryDO>> pageBatteryList(BatteryPageQuery pageQuery) {
        PageDTO<DeviceBatteryDO> pageResult= batteryService.pageBatteryList(pageQuery);
        return ResultHelper.success(pageResult);
    }

    @Override
    public Result<JSONObject> getBatteryData(String devId) {
        JSONObject batteryInfoCO = batteryService.getBatteryData(devId);
        return ResultHelper.success(batteryInfoCO);
    }

    @Override
    public Result<IPageDTO<BatteryInfoCo>> pageBatteryStatusList(BatteryInfoPageQuery batteryInfoPageQuery) {
        IPageDTO<BatteryInfoCo> pageResult= batteryService.pageBatteryInfoList(batteryInfoPageQuery);
        return ResultHelper.success(pageResult);
    }

    @Override
    public List<BatteryMapCo> pageBatteryMapList() {
        return batteryService.pageBatteryMapList();
    }

    @Override
    public Result<String> heartbeat() {
        return ResultHelper.success("心跳检测成功");
    }


    @Override
    public Result<String> getPubIp() {
        return ResultHelper.success(serverIpAddress.getIpAddress());
    }

    @Override
    public Result<PageDTO<BatteryDetailVo>> pageBatteryDetailList(BatteryDetailPageQuery batteryDetailPageQuery) {

        PageDTO<BatteryDetailVo> batteryDetailVoPageDTO = batteryService.pageBatteryDetailList(batteryDetailPageQuery);

        for (BatteryDetailVo batteryDetailVo : batteryDetailVoPageDTO.getList()) {
            if(batteryDetailVo.getUpdateTime().isBefore(LocalDateTime.now().minusMinutes(15))){
                batteryDetailVo.setIsOffline(true);
            }else{
                batteryDetailVo.setIsOffline(false);
            }
        }

        return ResultHelper.success(batteryDetailVoPageDTO);
    }

    @Override
    public Result<DeviceBatteryWithRecordsVo> getBatteryInfo(EsPageQuery query) {
        DeviceBatteryWithRecordsVo vo = new DeviceBatteryWithRecordsVo();
        DeviceBatteryDO battery = batteryService.findByDeviceId(query.getDevId());
        if (battery == null) {
            return ResultHelper.exception("未找到设备ID对应的电池信息");
        }
        vo.setBatteryDetail(battery);

        // 获取原始数据
        EsPageInfo<DeviceBatteryES> originalResult = esQueryService.getSOCRecords(query);

        AtomicReference<Double> totalDistance = new AtomicReference<>(0.0);
        List<Location> locationHistory = new ArrayList<>(); // 保持这个列表用于记录历史位置

        // 1. 转换为 BatteryEsRecord 列表并保持原始顺序
        List<BatteryEsRecord> originalList = originalResult.getList().stream()
                .map(item -> {
                    BatteryEsRecord record = new BatteryEsRecord();
                    BeanUtils.copyProperties(item, record);
                    return record;
                })
                .collect(Collectors.toList());

        // 2. 创建一个按时间升序排列的列表用于计算距离
        List<BatteryEsRecord> sortedList = originalList.stream()
                .sorted(Comparator.comparing(BatteryEsRecord::getUpdateTime))
                .collect(Collectors.toList());

        // 3. 按时间升序计算距离
        for (BatteryEsRecord record : sortedList) {
            double distance = 0.0;
            if (record.getLatitude() != null && record.getLongitude() != null) {
                LocalDateTime updateTime = record.getUpdateTime();
                // updateTime转换成long类型时间戳
                long timeStamp = updateTime.atZone(ZoneId.systemDefault()).toInstant().toEpochMilli();
                Location location = new Location(record.getLatitude().doubleValue(), record.getLongitude().doubleValue(), timeStamp);
                distance = batteryService.getDistance(location, locationHistory);
            }
            record.setDistance(formatDistance(distance));
            totalDistance.set(totalDistance.get() + distance);
        }

        // 4. 创建最终结果并复制分页信息
        EsPageResult<Object> finalResult = new EsPageResult<>();
        finalResult.setPageSize(originalResult.getPageSize());
        finalResult.setTotal(originalResult.getTotal());
        finalResult.setList(new ArrayList<>(originalList)); // 保持原始顺序

        vo.setBatteryEsRecords(finalResult);

        // 将查找到的数据求出总行驶距离,保留2位小数
        Double v = totalDistance.get();
        vo.setTotalDistance(formatDistance(v));
        return ResultHelper.success(vo);
    }

    // 格式化距离显示的辅助方法
    private String formatDistance(double distance) {
        if (distance == 0.0) {
            // 如果是0.00/0.0返回0
            return "0";
        } else if (distance < 1) {
            double meters = distance * 1000;
            if (meters >= 0.01) {
                return String.format("%.2f米", meters);
            } else {
                return ""; // 小于0.01米时不显示
            }
        } else {
            return String.format("%.3f千米", distance);
        }
    }

    @Override
    public Result<List<EsSocHistoryVo>> getSocHistory(EsPageQuery query) {
        return ResultHelper.success(esQueryService.getSocHistory(query));
    }

    @Override
    public Result<BatteryDetailVo> getBatteryDetailByDevId(DevIdCmd cmd) {
        if(cmd.getDevId() == null || cmd.getDevId().isEmpty()){
            return ResultHelper.exception("设备ID不能为空");
        }
        BatteryDetailVo result = batteryService.getBatteryDetailByDevId(cmd.getDevId());
        if(result == null){
            return ResultHelper.exception("未找到设备ID对应的电池信息");
        }
        return ResultHelper.success(result);
    }

    @Override
    public Result<BatteryDetailVo> getBatteryByCmd(MemberOfCmd cmd) {
        if(cmd.getDevId() == null || cmd.getDevId().isEmpty()){
            return ResultHelper.exception("设备ID不能为空");
        }
        BatteryDetailVo result = batteryService.getBatteryByCmd(cmd);
        if(result == null){
            return ResultHelper.exception("未找到设备ID对应的电池信息");
        }
        return ResultHelper.success(result);
    }

    @Override
    public Result<List<BatteryDetailVo>> getBatteryMemList(MemCmd cmd) {
        String memberOf = cmd.getMemberOf();
        if(memberOf == null){
            return ResultHelper.exception("member_id不能为空");
        }
        List<BatteryDetailVo>list = batteryService.getBatteryMemList(memberOf);
        if(list == null){
            return ResultHelper.exception("未找到member_id对应的电池信息");
        }
        return ResultHelper.success(list);
    }



    @Override
    public Result<List<BatteryDetailVo>> location(LocationCmd locationCmd) {
        Assert.notNull(locationCmd);
        Assert.notNull(locationCmd.getLongitude(), null, "经度不能为空");
        Assert.notNull(locationCmd.getLatitude(), null, "纬度不能为空");
        Assert.notNull(locationCmd.getRadius(), null, "查询半径不能为空");
        return ResultHelper.success(batteryService.location(locationCmd));
    }

    @Override
    public Result<String> setTenantCode(TenantCodeCmd tenantCodeCmd) {
        Assert.notNull(tenantCodeCmd);
        Assert.notNull(tenantCodeCmd.getDevId(), null, "电池编号不能为空");
        Assert.notNull(tenantCodeCmd.getTenantCode(), null, "租户编码不能为空");
        return batteryService.setTenantCode(tenantCodeCmd);
    }

    @Override
    public Result<String> setMem(MemberOfCmd memberOfCmd) {
        if(memberOfCmd == null){
            return ResultHelper.exception("参数不能为空");
        }
        String devId = memberOfCmd.getDevId();
        if(StringUtils.isEmpty(devId)){
            return ResultHelper.exception("设备ID不能为空");
        }
        String memberOf = memberOfCmd.getMemberOf();
        if(StringUtils.isEmpty(memberOf)){
            return ResultHelper.exception("member_of不能为空");
        }
        Boolean result = batteryService.setMem(devId, memberOf);
        return result ? ResultHelper.success("member_of设置成功") : ResultHelper.exception("member_of设置失败");

    }

    @Override
    public Result<String> setMemList(MemOfListCmd memOfListCmd) {
        if(memOfListCmd == null){
            return ResultHelper.exception("参数不能为空");
        }
        List<String> devIds = memOfListCmd.getDevIds();
        if(devIds == null || devIds.isEmpty()){
            return ResultHelper.exception("设备ID不能为空");
        }
        String memberOf = memOfListCmd.getMemberOf();
        if(StringUtils.isEmpty(memberOf)){
            return ResultHelper.exception("member_of不能为空");
        }
        int result = batteryService.setMemList(devIds, memberOf);
        return result > 0 ? ResultHelper.success("member_of设置成功，更新了"+result+"个电池的memberOf") : ResultHelper.exception("member_of设置失败");

    }


    @PostMapping("/mgt/battery/detail/export")
    public Result<String> export(@RequestBody BatteryDetailPageQuery pageQuery, HttpServletResponse response) {
        Result<PageDTO<BatteryDetailVo>> pageDTOResult = pageBatteryDetailList(pageQuery);
        AtomicLong index = new AtomicLong(1);
        List<BatteryDetailExportVo> targetList = Optional.ofNullable(pageDTOResult.getData().getList())
                .map(list ->
                        list.stream().map(item -> {
                            BatteryDetailExportVo vo = new BatteryDetailExportVo();
                            // 拷贝属性
                            BeanUtils.copyProperties(item, vo);
                            // 设置字段映射
                            vo.setIndex(index.getAndIncrement());
                            vo.setBatteryControlStr(BatteryControlEnum.getDescriptionByCode(item.getBatteryControl()));
                            vo.setBmsFaultStr(BmsFaultCodeEnum.getDescriptionByCode(item.getBmsFault()));
                            vo.setBatteryTypeStr(BatteryTypeEnum.getTypeByCode(item.getBatteryType()));
                            vo.setBatteryStatusStr(BatteryStatusEnum.getStatusByCode(item.getBatteryStatus()));
                            vo.setOffline(item.getIsOffline() ? "离线" : "在线");
                            vo.setLocationTypeStr(LocationTypeEnum.getDescriptionByCode(item.getLocationType()));
                            return vo;
                        }).collect(Collectors.toList()))
                .orElse(Collections.emptyList());
        try {
            ExcelUtils.exportExcel(targetList,  "电池列表", "Sheet1", BatteryDetailExportVo.class, "BatteryDetailExport", true, response);
        } catch (Exception e) {
            return ResultHelper.exception(e.getMessage());
        }
        return ResultHelper.success();
    }


}
