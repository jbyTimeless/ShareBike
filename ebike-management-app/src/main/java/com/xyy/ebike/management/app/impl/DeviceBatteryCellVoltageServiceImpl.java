package com.xyy.ebike.management.app.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.CollectionUtils;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.xyy.ebike.management.api.dataobject.DeviceBatteryCellVoltageDO;
import com.xyy.ebike.management.app.IDeviceBatteryCellVoltageService;
import com.xyy.ebike.management.app.mapper.DeviceBatteryCellVoltageMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;


@Service
@RequiredArgsConstructor
public class DeviceBatteryCellVoltageServiceImpl extends ServiceImpl<DeviceBatteryCellVoltageMapper, DeviceBatteryCellVoltageDO> implements IDeviceBatteryCellVoltageService {

    private final DeviceBatteryCellVoltageMapper deviceBatteryCellVoltageMapper;

    @Override
    public void saveBatchByMap(String devId, Map<String, Object> cellStorage, Long txnNo) {
        // 添加空值检查
        if (cellStorage == null || cellStorage.isEmpty()) return;

        List<DeviceBatteryCellVoltageDO> dtos = new ArrayList<>();
        cellStorage.forEach((key, value) -> {
            DeviceBatteryCellVoltageDO dto = new DeviceBatteryCellVoltageDO();
            dto.setDevId(devId);
            dto.setCellName(key);
            dto.setCellVoltage(String.valueOf(value));
            dto.setTxnNo(txnNo);
            dtos.add(dto);
        });

        this.saveBatch(dtos);
    }

    @Override
    public void deleteAllCellByDevId(String devId) {
        QueryWrapper<DeviceBatteryCellVoltageDO> wrapper = new QueryWrapper<>();
        wrapper.eq("dev_id", devId);
        this.baseMapper.delete(wrapper);
    }

    @Override
    public boolean selectByDevId(String devId) {
        return this.count(new QueryWrapper<DeviceBatteryCellVoltageDO>()
                .select("dev_id")
                .eq("dev_id", devId)) > 0;
    }

    @Override
    public List<DeviceBatteryCellVoltageDO> selectCellByDevId(String devId) {

        QueryWrapper<DeviceBatteryCellVoltageDO> wrapper = new QueryWrapper<>();
        wrapper.eq("dev_id", devId);
        return this.baseMapper.selectList(wrapper);
    }

    @Override
    public void saveIfNotExist(String devId, Set<String> cellNames) {
        if (CollectionUtils.isEmpty(cellNames)) return;

        List<DeviceBatteryCellVoltageDO> batteryCellsList = cellNames.stream()
                .map(cellName -> {
                    DeviceBatteryCellVoltageDO dto = new DeviceBatteryCellVoltageDO();
                    dto.setDevId(devId);
                    dto.setCellName(cellName);
                    return dto;
                })
                .collect(Collectors.toList());
        Map<String, DeviceBatteryCellVoltageDO> existingMap = getExistingRecords(batteryCellsList);
        List<DeviceBatteryCellVoltageDO>saveList = batteryCellsList.stream()
                .filter(dto -> !existingMap.containsKey(compositeKey(dto.getDevId(), dto.getCellName())))
                .collect(Collectors.toList());

        this.saveBatch(saveList);

    }

    @Override
    public void saveCellVoltage(String devId, Map<String, Object> cellStorage, Long txnNo) {
        if (CollectionUtils.isEmpty(cellStorage)) return;

        List<DeviceBatteryCellVoltageDO> cellVoltageList = cellStorage.entrySet().stream()
                .map(entry -> {
                    DeviceBatteryCellVoltageDO dto = new DeviceBatteryCellVoltageDO();
                    dto.setDevId(devId);
                    dto.setCellName(entry.getKey());
                    dto.setCellVoltage(String.valueOf(entry.getValue()));
                    dto.setTxnNo(txnNo);
                    return dto;
                })
                .collect(Collectors.toList());

        deviceBatteryCellVoltageMapper.batchUpdate(cellVoltageList);
    }

    private Map<String, DeviceBatteryCellVoltageDO> getExistingRecords(List<DeviceBatteryCellVoltageDO> dtoList) {
        LambdaQueryWrapper<DeviceBatteryCellVoltageDO> queryWrapper = Wrappers.lambdaQuery();

        // 构建OR条件查询已存在的记录
        dtoList.forEach(dto ->
                queryWrapper.or(wrapper ->
                        wrapper.eq(DeviceBatteryCellVoltageDO::getDevId, dto.getDevId())
                                .eq(DeviceBatteryCellVoltageDO::getCellName, dto.getCellName())
                )
        );

        return list(queryWrapper).stream()
                .collect(Collectors.toMap(
                        dto -> compositeKey(dto.getDevId(), dto.getCellName()),
                        dto -> dto
                ));
    }

    private String compositeKey(String devId, String cellName) {
        return devId + "_" + cellName;
    }
}
