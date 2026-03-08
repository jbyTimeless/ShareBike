package com.xyy.ebike.management.app.impl;

import cn.hutool.core.util.IdUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.conditions.query.LambdaQueryChainWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.xyy.ebike.management.api.co.CabinetDisabledCmd;
import com.xyy.ebike.management.api.dataobject.DisabledDoorsDO;

import com.xyy.ebike.management.app.DisabledDoorsService;
import com.xyy.ebike.management.app.mapper.DisabledDoorsMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * @author JIA BOYAN
 * @date 2025/8/22
 * 禁用门信息服务实现类
 * 实现禁用门信息的业务逻辑
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class DisabledDoorsServiceImpl extends ServiceImpl<DisabledDoorsMapper, DisabledDoorsDO> implements DisabledDoorsService {

    private final DisabledDoorsMapper disabledDoorsMapper;

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean saveDisabled(CabinetDisabledCmd cabinetDisabledCmd) {

        DisabledDoorsDO disabledDoorsDO = new DisabledDoorsDO();
        BeanUtils.copyProperties(cabinetDisabledCmd, disabledDoorsDO);

        LambdaQueryWrapper<DisabledDoorsDO> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(DisabledDoorsDO::getCabinetNo, disabledDoorsDO.getCabinetNo())
                .eq(DisabledDoorsDO::getMainboardNo, disabledDoorsDO.getMainboardNo())
                .eq(DisabledDoorsDO::getDoorId, disabledDoorsDO.getDoorId());

        DisabledDoorsDO doorsDO = disabledDoorsMapper.selectOne(wrapper);

        if (doorsDO != null) {
            disabledDoorsDO.setId(doorsDO.getId());
            disabledDoorsMapper.updateById(disabledDoorsDO);
        }else {
            disabledDoorsDO.setId(IdUtil.simpleUUID());
            disabledDoorsMapper.insert(disabledDoorsDO);
        }


        return true;
    }

}
