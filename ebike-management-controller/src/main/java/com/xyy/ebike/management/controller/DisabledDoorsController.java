package com.xyy.ebike.management.controller;


import com.xyy.common.utils.ResultHelper;
import com.xyy.dto.Result;
import com.xyy.ebike.management.api.DisabledDoorsApi;
import com.xyy.ebike.management.api.co.CabinetDisabledCmd;
import com.xyy.ebike.management.app.DisabledDoorsService;
import com.xyy.ebike.management.app.IMainboardCabinetBindService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.RestController;


/**
 * @author JIA BOYAN
 * @date 2025/8/22
 */
@Slf4j
@RestController
@RequiredArgsConstructor
public class DisabledDoorsController implements DisabledDoorsApi {

    private final DisabledDoorsService disabledDoorsService;

    private final IMainboardCabinetBindService mainboardCabinetBindService;


    @Override
    public Result<String> saveDisabled(CabinetDisabledCmd cabinetDisabledCmd) {
        if(cabinetDisabledCmd == null){
            return ResultHelper.exception("参数不能为空");
        }
        String cabinetNo = cabinetDisabledCmd.getCabinetNo();
        if(cabinetNo == null || cabinetNo.isEmpty()){
            return ResultHelper.exception("机柜号不能为空");
        }
        Integer doorId = cabinetDisabledCmd.getDoorId();
        if(doorId == null){
            return ResultHelper.exception("门号不能为空");
        }

        Integer isEnabled = cabinetDisabledCmd.getIsEnabled();
        if(isEnabled == null){
            return ResultHelper.exception("是否禁用不能为空");
        }

        String mainboardNo = cabinetDisabledCmd.getMainboardNo();
        if(mainboardNo == null || mainboardNo.isEmpty()){
            return ResultHelper.exception("主板号不能为空");
        }

        String mainboardIdByCabinetNo = mainboardCabinetBindService.getMainboardIdByCabinetNo(cabinetNo);
        if(mainboardIdByCabinetNo == null || mainboardIdByCabinetNo.isEmpty()){
            return ResultHelper.exception("该机柜未绑定主板");
        }

        if(!mainboardNo.equals(mainboardIdByCabinetNo)){
            return ResultHelper.exception("该机柜已绑定其他主板，请先解绑");
        }

        Boolean result = disabledDoorsService.saveDisabled(cabinetDisabledCmd);
        if(!result){
            return ResultHelper.exception("操作失败");
        }
        return ResultHelper.success("操作成功");
    }
}
