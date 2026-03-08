package com.xyy.ebike.management.infrastructure.gatewayimpl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.xyy.common.utils.CommandContextHolder;
import com.xyy.common.utils.ConvertorHelper;
import com.xyy.common.utils.ResultHelper;
import com.xyy.dto.Result;
import com.xyy.ebike.device.paas.api.EcuCommandApi;
import com.xyy.ebike.device.paas.api.dto.cmd.ScanBleHelmetCmd;
import com.xyy.ebike.device.paas.api.dto.co.CommandResult;
import com.xyy.ebike.device.paas.api.dto.co.ScanBleHelmetCo;
import com.xyy.ebike.management.common.constant.ManagementMsgCode;
import com.xyy.ebike.management.common.utils.StringUtils;
import com.xyy.ebike.management.domain.entity.DeviceEntity;
import com.xyy.ebike.management.domain.gateway.DeviceGateway;
import com.xyy.ebike.management.infrastructure.gatewayimpl.database.dataobject.CarInfoDO;
import com.xyy.ebike.management.infrastructure.gatewayimpl.database.dataobject.DeviceDO;
import com.xyy.ebike.management.infrastructure.gatewayimpl.database.mapper.CarInfoMapper;
import com.xyy.ebike.management.infrastructure.gatewayimpl.database.mapper.DeviceMapper;
import com.xyy.exception.BizException;
import com.xyy.fastid.core.FastId;
import com.xyy.profile.annotation.JProfiler;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

/**
 * @author wxd
 * @date 2021-11-18 15:03
 */
@Slf4j
@Service
public class DeviceGatewayImpl implements DeviceGateway {

    @Resource
    private DeviceMapper deviceMapper;

    @Resource
    private EcuCommandApi ecuCommandApi;

    @Resource
    private CarInfoMapper carInfoMapper;

    @Resource
    private FastId fastId;

    @JProfiler
    @Override
    public Boolean saveOrUpdate(DeviceEntity deviceEntity) {
        DeviceDO deviceDO = ConvertorHelper.copyProperties(deviceEntity, DeviceDO.class);
        DeviceDO oldDevice = deviceMapper.selectOne(new LambdaQueryWrapper<DeviceDO>().eq(DeviceDO::getImei, deviceEntity.getImei()));
        if (StringUtils.isNotNull(oldDevice)) {
            deviceDO.setId(oldDevice.getId());
            deviceMapper.updateById(deviceDO);
        } else {
            deviceMapper.insert(deviceDO);
        }
        return true;
    }

    @JProfiler
    @Override
    public List<String> getImeiBydVersion(Long dVersion) {
        Long version = dVersion << 0;
        List<DeviceDO> doList = deviceMapper.selectList(new LambdaQueryWrapper<DeviceDO>().eq(DeviceDO::getDVersion, version));
        return doList.stream().map(d -> d.getImei()).collect(Collectors.toList());
    }

    @JProfiler
    @Override
    public List<String> getImeiList() {
        List<DeviceDO> doList = deviceMapper.selectList(null);
        return doList.stream().map(d -> d.getImei()).collect(Collectors.toList());
    }

    @JProfiler
    @Override
    public List<String> getImeiBydVersionAndServiceId(Long dVersion, Long serviceId) {
        String tenantId = CommandContextHolder.getTenantId();
        return deviceMapper.getImeiBydVersionAndServiceId(dVersion, serviceId, tenantId);
    }

    @JProfiler
    @Override
    public List<String> getImeiBydServiceId(Long serviceId) {
        List<CarInfoDO> carInfoDOS = carInfoMapper.selectList(new LambdaQueryWrapper<CarInfoDO>().eq(CarInfoDO::getServiceId, serviceId));
        return carInfoDOS.stream().map(d -> d.getImei()).collect(Collectors.toList());
    }

    @JProfiler
    @Override
    public List<DeviceEntity> countImeiVersion() {
        String tenantId = CommandContextHolder.getTenantId();
        List<DeviceDO> deviceDO = deviceMapper.countImeiVersion(tenantId);
        return ConvertorHelper.convert(deviceDO, DeviceEntity.class);
    }

    @JProfiler
    @Override
    public List<DeviceEntity> getImeiListByVersion(Long version) {
        List<DeviceDO> doList = deviceMapper.selectList(new LambdaQueryWrapper<DeviceDO>().eq(DeviceDO::getDVersion, version));
        return ConvertorHelper.convert(doList, DeviceEntity.class);
    }

    @JProfiler
    @Override
    public Boolean deviceBindHelmet(String imei, String helmet) {
        helmet = helmetMacConvertor(helmet);
        ScanBleHelmetCmd cmd = CommandContextHolder.genParam(ScanBleHelmetCmd.class);
        cmd.setIsUnbound(0);
        cmd.setImei(imei);
        cmd.setMac(helmet);
        Result<CommandResult<ScanBleHelmetCo>> result = ecuCommandApi.scanBleHelmet(cmd);
        log.info("绑定头盔 ecuCommandApi.scanBleHelmet()={}", ResultHelper.getResultData(result));
        return result.isSuccess();
    }

    @JProfiler
    @Override
    public Boolean deviceUnbindHelmet(String imei, String helmet) {
        helmet = helmetMacConvertor(helmet);
        ScanBleHelmetCmd cmd = CommandContextHolder.genParam(ScanBleHelmetCmd.class);
        cmd.setIsUnbound(1);
        cmd.setImei(imei);
        cmd.setMac(helmet);
        Result<CommandResult<ScanBleHelmetCo>> result = ecuCommandApi.scanBleHelmet(cmd);
        log.info("解绑头盔 ecuCommandApi.scanBleHelmet()={}", ResultHelper.getResultData(result));
        return result.isSuccess();
    }

    @Override
    public Boolean saveOrUpdateBatch(List<DeviceEntity> collect) {
        collect.forEach(n ->{
            n.setId(fastId.nextId());
        });
        Integer count = deviceMapper.saveOrUpdateBatch(collect);
        return count > 0;
    }

    private static String helmetMacConvertor(String helmet) {
        try {
            helmet = Optional.ofNullable(helmet).orElse("");
            StringBuilder before = new StringBuilder(helmet);
            StringBuilder after = new StringBuilder();
            while (before.length() > 1) {
                after.append(before.substring(before.length() - 2, before.length()));
                before.delete(before.length() - 2, before.length());
            }
            after.append(before);
            return String.valueOf(after);
        }catch (Exception e){
            log.error("error: {}",e);
            log.info("蓝牙头盔绑定失败 头盔号格式化错误");
            throw new BizException(ManagementMsgCode.HELMET_MAC_ERROR);
        }
    }
}
