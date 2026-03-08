package com.xyy.ebike.management.app;

import com.baomidou.mybatisplus.extension.service.IService;
import com.xyy.ebike.management.api.co.CabinetDisabledCmd;
import com.xyy.ebike.management.api.dataobject.DisabledDoorsDO;

/**
 * @author JIA BOYAN
 * @date 2025/8/22
 * 禁用门信息服务接口
 * 定义禁用门信息相关的业务操作
 */
public interface DisabledDoorsService extends IService<DisabledDoorsDO> {


    Boolean saveDisabled(CabinetDisabledCmd cabinetDisabledCmd);
}
