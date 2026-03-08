package com.xyy.ebike.management.app.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.xyy.common.utils.ResultHelper;
import com.xyy.dto.Result;
import com.xyy.ebike.management.api.co.MainboardRequest;
import com.xyy.ebike.management.api.dataobject.MainboardCabinetBindDO;
import com.xyy.ebike.management.app.IMainboardCabinetBindService;
import com.xyy.ebike.management.app.mapper.MainboardCabinetBindMapper;
import com.xyy.ebike.management.common.constant.DeviceRedisKey;
import com.xyy.redis.RedisMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.lang.reflect.Field;
import java.time.LocalDateTime;
import java.util.List;
import java.util.concurrent.TimeUnit;

@Service
public class MainboardCabinetBindServiceImpl extends ServiceImpl<MainboardCabinetBindMapper, MainboardCabinetBindDO> implements IMainboardCabinetBindService {


    @Autowired
    private MainboardCabinetBindMapper mainboardCabinetBindMapper;

    @Autowired
    private RedisMapper redisMapper;

    @Override
    public Result<MainboardCabinetBindDO> selectOneByField(MainboardCabinetBindDO mcbd) {
        if(allFieldsAreNull(mcbd))
            return ResultHelper.exception("查询条件不能为空");
        return ResultHelper.success(mainboardCabinetBindMapper.selectOneByField(mcbd));
    }

    @Override
    public Result<List<MainboardCabinetBindDO>> selectListByField(MainboardCabinetBindDO mcbd) {
        if(allFieldsAreNull(mcbd))
            return ResultHelper.exception("查询条件不能为空");
        return ResultHelper.success(mainboardCabinetBindMapper.selectListByField(mcbd));
    }

    /**
     * 根据柜子编号获取主板编号
     * @author JIA BOYAN
     * @param cabinetNo
     * @return
     */
    @Override
    public String getMainboardIdByCabinetNo(String cabinetNo) {
        if (cabinetNo == null || cabinetNo.isEmpty()) {
            return null;
        }

//        String key = DeviceRedisKey.CABINET_NO_MAINBOARD_ID.format(cabinetNo);
//        String mainboardId = redisMapper.get(key);
//        if (mainboardId != null) {
//            return mainboardId;
//        }

        LambdaQueryWrapper<MainboardCabinetBindDO> queryWrapper = Wrappers.lambdaQuery();
        queryWrapper.select(MainboardCabinetBindDO::getMainboardId)
                .eq(MainboardCabinetBindDO::getCabinetNo, cabinetNo)
                .last("LIMIT 1");

        // 直接查询字段值，无需实例化实体
        String mainboardId = baseMapper.selectObjs(queryWrapper).stream()
                .findFirst()
                .map(Object::toString)
                .orElse(null);

//        // 将数据库查询结果写入Redis缓存（如果结果不为空）
//        if (mainboardId != null) {
//            redisMapper.set(key, mainboardId,
//                    DeviceRedisKey.CABINET_NO_MAINBOARD_ID.getTimeout(), TimeUnit.SECONDS);
//        }

        return mainboardId;
    }

    @Override
    public String getCabinetNoByMainboardNo(String mainboardNo) {
        if (mainboardNo == null || mainboardNo.isEmpty()) {
            return null;
        }

//        String key = DeviceRedisKey.MAINBOARD_ID_CABINET_NO.format(mainboardNo);
//        String cabinetNo = redisMapper.get(key);
//        if (cabinetNo != null) {
//            return cabinetNo;
//        }

        LambdaQueryWrapper<MainboardCabinetBindDO> queryWrapper = Wrappers.lambdaQuery();
        queryWrapper.select(MainboardCabinetBindDO::getCabinetNo)
                .eq(MainboardCabinetBindDO::getMainboardId, mainboardNo)
                .last("LIMIT 1");

        String cabinetNo= baseMapper.selectObjs(queryWrapper).stream()
                .findFirst()
                .map(Object::toString)
                .orElse(null);


//        if (cabinetNo != null) {
//            redisMapper.set(key, cabinetNo,
//                    DeviceRedisKey.MAINBOARD_ID_CABINET_NO.getTimeout(), TimeUnit.SECONDS);
//        }
        return cabinetNo;
    }

    @Override
    public Boolean updateByMainboardId(MainboardRequest request) {

        UpdateWrapper<MainboardCabinetBindDO> updateWrapper = new UpdateWrapper<>();

        updateWrapper.eq("mainboard_id", request.getMainboardId());

        MainboardCabinetBindDO updateDO = new MainboardCabinetBindDO();

        updateDO.setCabinetNo(request.getCabinetNo());

        updateDO.setUpdateTime(LocalDateTime.now());

        return baseMapper.update(updateDO, updateWrapper) > 0;
    }

    @Override
    public Boolean existsByMainboardId(String mainboardId) {

        if (mainboardId == null || mainboardId.trim().isEmpty()) {
            return false;
        }

        LambdaQueryWrapper<MainboardCabinetBindDO> queryWrapper = Wrappers.lambdaQuery();
        queryWrapper.eq(MainboardCabinetBindDO::getMainboardId, mainboardId);

        long count = baseMapper.selectCount(queryWrapper);
        return count > 0;
    }

    @Override
    public Boolean deleteBind(String mainboardId) {
        if (mainboardId == null || mainboardId.trim().isEmpty()) {
            return false;
        }
        LambdaQueryWrapper<MainboardCabinetBindDO> queryWrapper = Wrappers.lambdaQuery();
        queryWrapper.eq(MainboardCabinetBindDO::getMainboardId, mainboardId);
        MainboardCabinetBindDO mainboardCabinetBindDO = mainboardCabinetBindMapper.selectOne(queryWrapper);
        mainboardCabinetBindDO.setCabinetNo( "");
        return mainboardCabinetBindMapper.update(mainboardCabinetBindDO, queryWrapper) > 0;
    }


    private boolean allFieldsAreNull(Object obj) {
        if (obj == null) return true;

        for (Field field : obj.getClass().getDeclaredFields()) {
            field.setAccessible(true);
            try {
                if (field.get(obj) != null) return false;
            } catch (IllegalAccessException ignored) {}
        }
        return true;
    }
}
