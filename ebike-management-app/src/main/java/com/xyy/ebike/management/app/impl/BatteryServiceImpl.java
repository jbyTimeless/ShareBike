package com.xyy.ebike.management.app.impl;

import cn.hutool.json.JSONUtil;
import com.alibaba.fastjson.JSONObject;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.xyy.common.utils.ConvertorHelper;
import com.xyy.common.utils.ResultHelper;
import com.xyy.dto.PageDTO;
import com.xyy.dto.Result;
import com.xyy.ebike.management.api.co.BatteryInfoCo;
import com.xyy.ebike.management.api.co.BatteryMapCo;
import com.xyy.ebike.management.api.co.LocationCmd;
import com.xyy.ebike.management.api.co.MemberOfCmd;
import com.xyy.ebike.management.api.dataobject.DeviceBatteryCellVoltageDO;
import com.xyy.ebike.management.api.dataobject.DeviceBatteryDO;
import com.xyy.ebike.management.api.dataobject.DeviceBatterySwapCabinetDO;
import com.xyy.ebike.management.api.dto.*;
import com.xyy.ebike.management.api.query.BatteryDetailPageQuery;
import com.xyy.ebike.management.api.query.BatteryInfoPageQuery;
import com.xyy.ebike.management.api.query.BatteryPageQuery;
import com.xyy.ebike.management.api.vo.BatteryDetailVo;
import com.xyy.ebike.management.app.IDeviceBatteryCellVoltageService;
import com.xyy.ebike.management.app.mapper.BatteryMapper;
import com.xyy.ebike.management.app.utils.DistanceCalculator;
import com.xyy.ebike.management.common.constant.DeviceRedisKey;
import com.xyy.ebike.management.app.BatteryService;

import com.xyy.ebike.management.domain.entity.TenantBatteryServerEntity;
import com.xyy.ebike.management.domain.entity.ZtBatteryInfoDataEntity;
import com.xyy.ebike.management.domain.gateway.BatteryGateway;
import com.xyy.ebike.management.domain.gateway.EntityGateway;
import com.xyy.redis.RedisMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.BeanUtils;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import javax.annotation.Resource;
import java.time.LocalDateTime;
import java.util.*;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.TimeUnit;
import java.util.stream.Collectors;

import static com.xyy.ebike.management.common.constant.DeviceRedisKey.CACHE_EXPIRE_TIME;

/**
 * @author liu'jia'qing
 * @description TODO
 * @date 2022/8/30 15:51
 */
@Service
@Slf4j
@RequiredArgsConstructor
public class BatteryServiceImpl implements BatteryService {

    private final EntityGateway entityGateway;

    @Resource
    private RedisTemplate<String, DeviceBatteryDO> redisTemplate;

    @Resource
    private BatteryMapper batteryMapper;

    @Resource
    private BatteryGateway batteryGateway;

    private final RedisMapper redisMapper;
    private final ObjectMapper objectMapper;

    private final String NULL_MARKER = "NULL_VALUE";

    private final long CACHE_EMPTY_TIME = 15L;

    public static final String ONLINE = "1";
    public static final String OFFLINE = "2";



    private final IDeviceBatteryCellVoltageService deviceBatteryCellVoltageService;


    // 缓存键前缀
//    private static final String CACHE_KEY_PREFIX = "device:battery:";
    // 缓存过期时间（1小时）


    @Override
    public void ztBatteryInfoCallback(ZtBatteryInfoCmd ztBatteryInfoCmd) {
        // 根据appId 获取租户id
//        TenantBatteryServerEntity byAppId = batteryGateway.getByAppId(ztBatteryInfoCmd.getAppId());
//        if (byAppId == null){
//            throw new BizException(ManagementMsgCode.ZT_BATTERY_NOT_FIND_TENANT_ID);
//        }
//        CommandContext commandContext = CommandContextHolder.getCommandContext();
//        commandContext.setTenantId(byAppId.getTenantId());
//        CommandContextHolder.setCommandContext(commandContext);
        // 保存sn相关数据到redis中，30min过期 zt_battery_{tenantId}_{sn}: 电池信息
        batteryGateway.setZtBatteryInfoAll(ConvertorHelper.convert(ztBatteryInfoCmd.getData(), ZtBatteryInfoDataEntity.class));
    }

    @Override
    public void ztBatterySubscribe() {
        List<TenantBatteryServerEntity> allConfig = batteryGateway.getAllConfig();
        batteryGateway.ztBatterySubscribe(allConfig);
    }


    /**
     * 1.查询所有的电池（需要具备分页功能，条件：电池电量）
     *
     * @param params 查询参数
     * @return
     */
    @Override
    public PageDTO<DeviceBatteryDO> queryBatteryList(BatteryQueryParams params) {


        PageDTO<DeviceBatteryDO> result = queryFromDatabase(params);

        return result;
    }

    private PageDTO<DeviceBatteryDO> queryFromDatabase(BatteryQueryParams params) {
        // 计算分页参数
        int pageNum = params.getPageNum() != 0 ? params.getPageNum() : 1;
        int pageSize = params.getPageSize() != 0 ? params.getPageSize() : 10;
        params.setOffSet((pageNum - 1) * pageSize);

        // 查询数据库
        List<DeviceBatteryDO> deviceBatteryDO = batteryMapper.selectBatteryList(params);
        Long total = batteryMapper.selectBatteryCount(params);
        // 封装分页结果
        //
        PageDTO<DeviceBatteryDO> pageResult = new PageDTO<>();
        pageResult.setCount(total);
        pageResult.setPageNum(pageNum);
        pageResult.setPageSize(pageSize);
        pageResult.setList(deviceBatteryDO);
        return pageResult;
    }



    //2.查询具体的电池信息（根据设备的编号id去 查询）

    /**
     * @author JIA BOYAN
     * @description: TODO
     */
    @Override
    public DeviceBatteryDO findByDeviceId(String deviceId) {
        String cacheKey = DeviceRedisKey.BATTERYID_DEVID.format(deviceId);

        try {
            // 使用 RedisMapper 读取 Hash 数据
            String jsonStr = redisMapper.get(cacheKey);
            if (jsonStr != null) {
                if (NULL_MARKER.equals(jsonStr)){
                    return null;
                }
                DeviceBatteryDO battery = JSONUtil.toBean(jsonStr, DeviceBatteryDO.class);
                log.info("从缓存获取电池信息, deviceId: {}", deviceId);
                return battery;
            }
        } catch (Exception e) {
            log.warn("Redis查询异常，降级到数据库, deviceId: {}", deviceId, e);
        }

        log.info("缓存未命中，查询数据库, deviceId: {}", deviceId);
        DeviceBatteryDO battery = batteryMapper.selectByDeviceId(deviceId);

        updateCacheAsync(cacheKey, battery);

        return battery;
    }

    /**
     * @author JIA BOYAN666
     * @description: TODO 以后可能DTO转ENTITY或CO什么的，请便。添加其它条件查询请便
     * @param pageQuery
     * @return
     */
    @Override
    public PageDTO<DeviceBatteryDO> pageBatteryList(BatteryPageQuery pageQuery) {

        // 1. 构建分页参数
        Page<DeviceBatteryDO> page = new Page<>(pageQuery.getPageNum(), pageQuery.getPageSize());
        page.setSearchCount(pageQuery.isSearchCount()); // 是否计算总数

        // 2. 构建查询条件
        QueryWrapper<DeviceBatteryDO> queryWrapper = new QueryWrapper<>();
        if (StringUtils.hasText(pageQuery.getDevId())) {
            queryWrapper.eq("dev_id", pageQuery.getDevId()); // 按devId精确查询
        }
        // TODO: 添加其他查询条件（如状态）

        // 3. 添加排序（支持多字段）
        if (pageQuery.getOrders() != null) {
            pageQuery.getOrders().forEach(order -> {
                if (order.isAsc()) {
                    queryWrapper.orderByAsc(order.getColumn());
                } else {
                    queryWrapper.orderByDesc(order.getColumn());
                }
            });
        }

        // 4. 执行分页查询
        Page<DeviceBatteryDO> batteryPage = batteryMapper.selectPage(page, queryWrapper);

        // 5. 转换为DTO
        return ConvertorHelper.convert(batteryPage, DeviceBatteryDO.class);

    }

    /**
 * 异步更新缓存
 */
    private void updateCacheAsync(String cacheKey, DeviceBatteryDO battery) {

        CompletableFuture.runAsync(() -> {
            try {
                if (battery != null) {
                    // 将对象转换为 Map<String, String>
                    redisMapper.set(cacheKey, JSONUtil.toJsonStr(battery));
                    redisMapper.expire(cacheKey, DeviceRedisKey.BATTERYID_DEVID.getTimeout(), TimeUnit.SECONDS);
                } else {
                    // 缓存空对象防止穿透
                    redisMapper.set(cacheKey, NULL_MARKER);
                    redisMapper.expire(cacheKey, CACHE_EMPTY_TIME, TimeUnit.SECONDS);
                }
            } catch (Exception e) {
                log.warn("异步更新缓存失败, cacheKey: {}", cacheKey, e);
            }
        });
    }

    /**
     * 根据设备Id获取电池信息
     * @param deviceId 传入参数，电池的设备id dev_id字段
     * @return 设备信息多字段
     */

    @Override
    public JSONObject getBatteryData(String deviceId) {
        DeviceBatteryDO deviceBatteryDO = findByDeviceId(deviceId);
        //todo
        List<DeviceBatteryCellVoltageDO> deviceBatteryCellVoltageDO =deviceBatteryCellVoltageService.selectCellByDevId(deviceId);
        // 计算单体电池电压极值
        DoubleSummaryStatistics voltageStats = deviceBatteryCellVoltageDO.stream()
                .map(DeviceBatteryCellVoltageDO::getCellVoltage)
                .mapToDouble(Double::parseDouble)
                .summaryStatistics();

        JSONObject jsonObject = new JSONObject();
        jsonObject.put("battery_type",1);
        jsonObject.put("bms_ts","N/A");
        jsonObject.put("city_id","N/A");
        jsonObject.put("dev_ts", deviceBatteryDO.getTxnNo());
        jsonObject.put("device_name", deviceBatteryDO.getDevId());
        jsonObject.put("fixed_capacity", deviceBatteryDO.getRemainingCapacity());
        jsonObject.put("fixed_voltage", deviceBatteryDO.getTotalVoltage().doubleValue()/100);
        jsonObject.put("format_ts", deviceBatteryDO.getUpdateTime().toString());
        jsonObject.put("lat", deviceBatteryDO.getLatitude());
        jsonObject.put("lon", deviceBatteryDO.getLongitude());
        jsonObject.put("soc", deviceBatteryDO.getSoc());
        jsonObject.put("soh","N/A");
        jsonObject.put("ts", deviceBatteryDO.getTxnNo());
        jsonObject.put("v_cell_max", voltageStats.getCount() > 0 ? voltageStats.getMax() : "N/A");
        jsonObject.put("v_cell_min", voltageStats.getCount() > 0 ? voltageStats.getMin() : "N/A");
        jsonObject.put("veh_ts", deviceBatteryDO.getTxnNo());


        return jsonObject;
    }

    /**
     * @auther JIA BOYAN
     * @data 2025.7.4
     */
    @Override
    public IPageDTO<BatteryInfoCo> pageBatteryInfoList(BatteryInfoPageQuery batteryInfoPageQuery) {

        Page<DeviceBatteryDO> page = new Page<>(batteryInfoPageQuery.getPn(), batteryInfoPageQuery.getPs());


        QueryWrapper<DeviceBatteryDO> queryWrapper = new QueryWrapper<>();
        if (StringUtils.hasText(batteryInfoPageQuery.getBatId())) {
            queryWrapper.eq("dev_id", batteryInfoPageQuery.getBatId());
        }
        if (StringUtils.hasText(batteryInfoPageQuery.getStatus())) {
            queryWrapper.eq("battery_status", batteryInfoPageQuery.getStatus());
        }
        if(StringUtils.hasText(batteryInfoPageQuery.getMemberOf())){
            queryWrapper.eq("member_of", batteryInfoPageQuery.getMemberOf());
        }

        if (batteryInfoPageQuery.getCity()!= null) {
            //TODO
        }


        Page<DeviceBatteryDO> batteryPage = batteryMapper.selectPage(page, queryWrapper);

        IPage<BatteryInfoCo> converted = batteryPage.convert(deviceBattery -> {
            BatteryInfoCo co = new BatteryInfoCo();
            // 基础字段映射
            co.setBat_id(deviceBattery.getDevId());
            co.setSoc(deviceBattery.getSoc() != null ? deviceBattery.getSoc().intValue() : null);
            co.setLat(deviceBattery.getLatitude() != null ? deviceBattery.getLatitude().doubleValue() : null);
            co.setLon(deviceBattery.getLongitude() != null ? deviceBattery.getLongitude().doubleValue() : null);
            co.setStatus(deviceBattery.getBatteryStatus()!=null?deviceBattery.getBatteryStatus():"N/A");
            co.setBatteryType(deviceBattery.getBatteryType()!=null?deviceBattery.getBatteryType():0);

            co.setMemberOf(Optional.ofNullable(deviceBattery.getMemberOf()).orElse("N/A"));

            // 时间相关字段
            co.setTs(deviceBattery.getTxnNo());
            co.setDev_ts(deviceBattery.getTxnNo());
            co.setVeh_ts(deviceBattery.getTxnNo());
            co.setFormat_ts(deviceBattery.getUpdateTime() != null ?
                    deviceBattery.getUpdateTime().toString() : "N/A");

            // 新增默认值设置 ↓
            co.setBms_id("N/A");
            co.setSoh(null);
            co.setBms_ts(null);
            co.setFaultCode("N/A");
            co.setName("N/A");
            co.setLevel("N/A");
            co.setCreatedAt("N/A");
            co.setCreatedBy("N/A");
            co.setMaintenedAt("N/A");
            co.setMaintenedType("N/A");
            co.setMaintenedBy("N/A");
            co.setSubFlowStatus("N/A");
            co.setLocation("N/A");
            co.setFlowStatus("N/A");

            // 电压相关字段保持null ↓
            co.setV_cell_max(null);
            co.setV_cell_min(null);

            return co;
        });

        IPageDTO<BatteryInfoCo> result = new IPageDTO<>();
        result.setList(converted.getRecords());
        result.setTotal(converted.getTotal());  // 注意long到int的潜在精度问题

        // 转换核心逻辑 ↓
        return result;
    }

    @Override
    public List<BatteryMapCo> pageBatteryMapList() {
        String cacheKey = DeviceRedisKey.BATTERY_MAP_LIST.format();
        try {
            String cachedData = redisMapper.get(cacheKey);
            if (cachedData != null) {
                return JSONUtil.toList(cachedData, BatteryMapCo.class);
            }
        } catch (Exception e) {
            log.warn("获取地图列表缓存失败", e);
        }


        // 缓存未命中则查询数据库
        List<DeviceBatteryDO> dtos = batteryMapper.selectList(null);

        List<BatteryMapCo> result = dtos.stream().map(dto -> {
            BatteryMapCo co = new BatteryMapCo();
            // 基础字段映射
            co.setBattery_sn(dto.getDevId());
            co.setStatus(dto.getBatteryStatus()); // 添加状态转换

            // 创建嵌套状态对象
            BatteryMapCo.BatteryStatus status = new BatteryMapCo.BatteryStatus();
            status.setLat(dto.getLatitude() != null ? dto.getLatitude().doubleValue() : null);
            status.setLng(dto.getLongitude() != null ? dto.getLongitude().doubleValue() : null);
            status.setSoc(dto.getSoc() != null ? dto.getSoc().intValue() : null);
            status.setSoh("N/A");
            status.setTs(dto.getTxnNo());
            co.setBattery_status(status);

            // 设置固定值字段
            co.setUser_id(null);
            co.setSite_id(null);
            co.setArea("N/A");
            co.setSite_name("N/A");
            return co;
        }).collect(Collectors.toList());

        CompletableFuture.runAsync(() -> {
            try {
                redisMapper.set(cacheKey, JSONUtil.toJsonStr(result));
                redisMapper.expire(cacheKey, CACHE_EXPIRE_TIME, TimeUnit.SECONDS);
                log.info("异步缓存电池地图数据成功，数量：{}", result.size());
            } catch (Exception e) {
                log.warn("异步存储地图列表缓存失败", e);
            }
        });

        return result;
    }

    @Override
    public PageDTO<BatteryDetailVo> pageBatteryDetailList(BatteryDetailPageQuery batteryDetailPageQuery) {

        Page<DeviceBatteryDO> page = new Page<>(batteryDetailPageQuery.getPageNum(), batteryDetailPageQuery.getPageSize());

        page.setSearchCount(Optional.ofNullable(batteryDetailPageQuery.getSearchCount()).orElse(true));

        page.setOrders(batteryDetailPageQuery.getOrders());

        QueryWrapper<DeviceBatteryDO> queryWrapper = new QueryWrapper<>();
        if (StringUtils.hasText(batteryDetailPageQuery.getDevId())) {
            queryWrapper.like("dev_id", batteryDetailPageQuery.getDevId());
        }

        if (batteryDetailPageQuery.getBatteryStatus() != null) {
            queryWrapper.eq("battery_status", String.valueOf(batteryDetailPageQuery.getBatteryStatus()));
        }

        if(StringUtils.hasText(batteryDetailPageQuery.getMemberOf())){
            queryWrapper.eq("member_of", batteryDetailPageQuery.getMemberOf());
        }

        if(!StringUtils.isEmpty(batteryDetailPageQuery.getIsBatteryOnline())){
            LocalDateTime threshold = LocalDateTime.now().minusMinutes(15);
            if (ONLINE.equals(batteryDetailPageQuery.getIsBatteryOnline())) {
                queryWrapper.gt("update_time", threshold);
            } else if (OFFLINE.equals(batteryDetailPageQuery.getIsBatteryOnline())) {
                queryWrapper.le("update_time", threshold);
            }
        }

        Page<DeviceBatteryDO> batteryPage = batteryMapper.selectPageWithBind(page, queryWrapper);

        return ConvertorHelper.convert(batteryPage,BatteryDetailVo.class);
    }

    @Override
    public BatteryDetailVo getBatteryDetailByDevId(String devId) {
        String cacheKey = DeviceRedisKey.BATTERYID_DEVID.format(devId);
        String cachedData = redisMapper.get(cacheKey);

        // 缓存存在时的处理逻辑
        if (cachedData != null) {
            // 如果是特殊标记，说明是不存在的数据，直接返回null
            if (NULL_MARKER.equals(cachedData)) {
                return null;
            }
            // 正常数据，解析并返回
            DeviceBatteryDO battery = JSONObject.parseObject(cachedData, DeviceBatteryDO.class);
            BatteryDetailVo vo = new BatteryDetailVo();
            BeanUtils.copyProperties(battery, vo);
            return vo;
        }

        // 缓存未命中，查询数据库
        DeviceBatteryDO battery = batteryMapper.selectOne(new QueryWrapper<DeviceBatteryDO>().eq("dev_id", devId));

        // 异步更新缓存，无论是否查询到数据
        CompletableFuture.runAsync(() -> {
            try {
                if (battery != null) {
                    // 有数据，正常缓存
                    redisMapper.set(cacheKey, JSONUtil.toJsonStr(battery));
                    redisMapper.expire(cacheKey, DeviceRedisKey.BATTERYID_DEVID.getTimeout(), TimeUnit.SECONDS);
                } else {
                    // 无数据，缓存特殊标记，设置较短过期时间
                    redisMapper.set(cacheKey, NULL_MARKER);
                    redisMapper.expire(cacheKey, CACHE_EMPTY_TIME, TimeUnit.SECONDS); // 空值缓存时间可以短一些
                }
            } catch (Exception e) {
                log.warn("异步存储电池详情缓存失败", e);
            }
        });

        // 组装并返回结果
        if (battery != null) {
            BatteryDetailVo vo = new BatteryDetailVo();
            BeanUtils.copyProperties(battery, vo);
            return vo;
        }

        return null;
    }



    @Override
    public List<BatterySimpleDTO> getBatterySimpleList() {
        List<DeviceBatteryDO> list = batteryMapper.selectSimpleList();
        return list.stream().map(battery -> {
            BatterySimpleDTO dto = new BatterySimpleDTO();
            BeanUtils.copyProperties(battery, dto);
            return dto;
        }).collect(Collectors.toList());
    }

    @Override
    public BatteryDetailVo getBatteryByCmd(MemberOfCmd cmd) {
        String devId = cmd.getDevId();

        String memberOf = cmd.getMemberOf();

        QueryWrapper<DeviceBatteryDO> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("dev_id", devId);

        if(memberOf != null){
            queryWrapper.eq("member_of", memberOf);
        }

        String cacheKey = DeviceRedisKey.BATTERYID_DEVID.format(devId);
        String cachedData = redisMapper.get(cacheKey);

        // 缓存存在时的处理逻辑
        if (cachedData != null) {
            // 如果是特殊标记，说明是不存在的数据，直接返回null
            if (NULL_MARKER.equals(cachedData)) {
                return null;
            }
            // 正常数据，解析并返回
            DeviceBatteryDO battery = JSONObject.parseObject(cachedData, DeviceBatteryDO.class);
            if(memberOf != null){
                if(battery.getMemberOf() == null ||!battery.getMemberOf().equals(memberOf)){
                    return null;
                }
            }

            BatteryDetailVo vo = new BatteryDetailVo();
            BeanUtils.copyProperties(battery, vo);
            return vo;
        }


        // 缓存未命中，查询数据库
        DeviceBatteryDO battery = batteryMapper.selectOne(queryWrapper);

        // 异步更新缓存，无论是否查询到数据
        CompletableFuture.runAsync(() -> {
            try {
                if (battery != null) {
                    // 有数据，正常缓存
                    redisMapper.set(cacheKey, JSONUtil.toJsonStr(battery));
                    redisMapper.expire(cacheKey, DeviceRedisKey.BATTERYID_DEVID.getTimeout(), TimeUnit.SECONDS);
                } else {
                    // 无数据，缓存特殊标记，设置较短过期时间
                    redisMapper.set(cacheKey, NULL_MARKER);
                    redisMapper.expire(cacheKey, CACHE_EMPTY_TIME, TimeUnit.SECONDS); // 空值缓存时间可以短一些
                }
            } catch (Exception e) {
                log.warn("异步存储电池详情缓存失败", e);
            }
        });

        // 组装并返回结果
        if (battery != null) {
            BatteryDetailVo vo = new BatteryDetailVo();
            BeanUtils.copyProperties(battery, vo);
            return vo;
        }

        return null;
    }

    @Override
    public List<BatteryDetailVo> getBatteryMemList(String memberOf) {

        QueryWrapper<DeviceBatteryDO> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("member_of", memberOf);

        List<DeviceBatteryDO> deviceBatteryDOS = batteryMapper.selectList(queryWrapper);

        return deviceBatteryDOS.stream().map(battery -> {
            BatteryDetailVo vo = new BatteryDetailVo();
            BeanUtils.copyProperties(battery, vo);
            return vo;
        }).collect(Collectors.toList());
    }

    @Override
    public List<DeviceBatteryDO> findByDeviceIds(List<String> devIds) {
        QueryWrapper<DeviceBatteryDO> queryWrapper = new QueryWrapper<>();
        queryWrapper.in("dev_id", devIds);
        return batteryMapper.selectList(queryWrapper);
    }

    @Override
    public List<BatteryDetailVo> location(LocationCmd locationCmd) {

        LocalDateTime threshold = LocalDateTime.now().minusMinutes(15);
        return batteryMapper.selectNearby(locationCmd)
                .stream().map(battery -> {
                    BatteryDetailVo vo = new BatteryDetailVo();
                    BeanUtils.copyProperties(battery, vo);
                    // 设置是否在线
                    LocalDateTime lastUpdate = battery.getUpdateTime();
                    vo.setIsOffline(lastUpdate == null || lastUpdate.isBefore(threshold));
                    return vo;
        }).collect(Collectors.toList());
    }

    @Override
    public Result<String> setTenantCode(TenantCodeCmd tenantCodeCmd) {
        // 校验 devId 是否存在
        DeviceBatteryDO db = batteryMapper.selectOne(
                new LambdaQueryWrapper<DeviceBatteryDO>().eq(DeviceBatteryDO::getDevId, tenantCodeCmd.getDevId())
        );

        if(db == null){
            return ResultHelper.exception("设置租户编码失败，设备不存在");
        }
        // 校验 code 是否存在
        if(!entityGateway.checkTenantCodeExists(tenantCodeCmd.getTenantCode())){
            return ResultHelper.exception("设置租户编码失败，租户编码不存在");
        }

        DeviceBatteryDO save = new DeviceBatteryDO();
        save.setId(db.getId());
        save.setTenantCode(tenantCodeCmd.getTenantCode());
        batteryMapper.updateById(save);
        return ResultHelper.success();
    }

    @Override
    public Boolean setMem(String devId, String memberOf) {
        UpdateWrapper<DeviceBatteryDO> updateWrapper = new UpdateWrapper<>();
        updateWrapper.eq("dev_id", devId);
        updateWrapper.set("member_of", memberOf);
        return batteryMapper.update(null, updateWrapper) > 0;
    }

    @Override
    public int setMemList(List<String> devIds, String memberOf) {
        UpdateWrapper<DeviceBatteryDO> updateWrapper = new UpdateWrapper<>();
        updateWrapper.set("member_of", memberOf)
                .in("dev_id", devIds);

        return batteryMapper.update(null, updateWrapper);
    }


    @Override
    public double getDistance(Location newLocation, List<Location> locationHistory) {
        if (newLocation == null) {
            return 0;
        }
        double totalMileage = 0;

        // 如果有历史位置，计算距离
        if (!locationHistory.isEmpty()) {
            Location lastLocation = locationHistory.get(locationHistory.size() - 1);
            totalMileage = DistanceCalculator.calculateDistance(lastLocation, newLocation);
        }

        // 添加到历史记录
        locationHistory.add(newLocation);

        // 可以根据需要限制历史记录数量，防止内存溢出
        if (locationHistory.size() > 10000) {
            locationHistory.remove(0);
        }
        return totalMileage;
    }

}

