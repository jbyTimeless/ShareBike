package com.xyy.ebike.management.controller;

import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.xyy.common.constant.MsgCodeEnum;
import com.xyy.common.utils.ResultHelper;
import com.xyy.dto.Result;
import com.xyy.ebike.management.api.MainboardCabinetBindApi;
import com.xyy.ebike.management.api.co.MainboardCabinetBindCmd;
import com.xyy.ebike.management.api.co.MainboardRequest;
import com.xyy.ebike.management.api.dataobject.MainboardCabinetBindDO;
import com.xyy.ebike.management.api.validation.CreateGroup;
import com.xyy.ebike.management.api.validation.UpdateGroup;
import com.xyy.ebike.management.app.IMainboardCabinetBindService;
import com.xyy.ebike.management.common.utils.StringUtils;
import org.apache.poi.ss.formula.functions.T;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RestController;

import javax.validation.ConstraintViolation;
import javax.validation.constraints.NotNull;
import java.nio.charset.MalformedInputException;
import java.time.LocalDateTime;
import java.util.*;
import java.util.stream.Collectors;

@RestController
public class MainboardCabinetBindController implements MainboardCabinetBindApi {

    @Autowired
    private IMainboardCabinetBindService mainboardCabinetBindService;
    @Autowired
    private javax.validation.Validator validator;


    @Override
    public Result<Boolean> save(MainboardCabinetBindCmd mcb) {
        String mainboardId = mcb.getMainboardId();
        if(mainboardId.isEmpty()){
            return ResultHelper.exception("主板ID不能为空");
        }
        Boolean b = mainboardCabinetBindService.existsByMainboardId(mainboardId);
        if(b){
            return ResultHelper.exception("该主板id已存在");
        }


        MainboardCabinetBindDO mcbDO = new MainboardCabinetBindDO();
        BeanUtils.copyProperties(mcb, mcbDO);
        mcbDO.setCreateTime(LocalDateTime.now());
        mcbDO.setUpdateTime(LocalDateTime.now());
        boolean save = mainboardCabinetBindService.save(mcbDO);
        if(!save){
            return ResultHelper.exception("保存失败");
        }

        return ResultHelper.success(true);
    }

    @Override
    public Result<Boolean> update(MainboardRequest request) {
        String cabinetNo = request.getCabinetNo();
        if(cabinetNo == null || cabinetNo.trim().isEmpty()){
            return ResultHelper.exception("机柜号不能为空");
        }
        if(!mainboardCabinetBindService.getMainboardIdByCabinetNo(cabinetNo).isEmpty()){
            return ResultHelper.exception("该机柜已绑定其他主板，请先解绑");
        }

        String mainboardId = request.getMainboardId();
        if(mainboardId == null || mainboardId.trim().isEmpty()){
            return ResultHelper.exception("主板ID不能为空");
        }
        Boolean bool = mainboardCabinetBindService.updateByMainboardId(request);
        if(!bool){
            return ResultHelper.exception("更新失败");
        }

        return ResultHelper.success(true);
    }

    @Override
    public Result<Boolean> saveOrUpdate(MainboardCabinetBindCmd mcb) {
        String mainboardId = mcb.getMainboardId();
        if(mainboardId == null || mainboardId.trim().isEmpty()){
            return ResultHelper.exception("主板ID不能为空");
        }
        String cabinetNo = mcb.getCabinetNo();
        if(cabinetNo == null || cabinetNo.trim().isEmpty()){
            return ResultHelper.exception("机柜号不能为空");
        }

        String mainboardIdByCabinetNo = mainboardCabinetBindService.getMainboardIdByCabinetNo(cabinetNo);
        if(!( mainboardIdByCabinetNo == null||mainboardIdByCabinetNo.isEmpty())){
            if(!mainboardIdByCabinetNo.equals(mainboardId)){
                return ResultHelper.exception("该机柜已绑定其他主板，请先解绑");
            }
        }

        Boolean b = mainboardCabinetBindService.existsByMainboardId(mainboardId);
        if(!b){
            MainboardCabinetBindDO mcbDO = new MainboardCabinetBindDO();
            BeanUtils.copyProperties(mcb, mcbDO);
            mainboardCabinetBindService.save(mcbDO);
        }
        MainboardRequest request = new MainboardRequest();
        BeanUtils.copyProperties(mcb, request);
        Boolean bool = mainboardCabinetBindService.updateByMainboardId(request);
        if(!bool){
            return ResultHelper.exception("更新失败");
        }

        return ResultHelper.success(true);
    }

    @Override
    public Result<Boolean> deleteBind(MainboardCabinetBindCmd mcb) {
        if(mcb == null){
            return ResultHelper.exception("参数不能为空");
        }
        String mainboardId = mcb.getMainboardId();
        if(mainboardId == null || mainboardId.trim().isEmpty()){
            return ResultHelper.exception("主板ID不能为空");
        }
        Boolean bool = mainboardCabinetBindService.deleteBind(mainboardId);
        if(!bool){
            return ResultHelper.exception("删除失败");
        }
        return ResultHelper.success(bool);
    }


    @Override
    public Result<Boolean> deleteByIds(String ids) {
        if (StrUtil.isEmpty(ids)) {
            return ResultHelper.exception("ID列表不能为空");
        }
        try {
            List<Long> idList = Arrays.stream(ids.split(","))
                    .map(String::trim)
                    .map(Long::valueOf)
                    .collect(Collectors.toList());
            return ResultHelper.success(mainboardCabinetBindService.removeByIds(idList));
        } catch (NumberFormatException e) {
            return ResultHelper.exception("ID列表格式错误");
        }
    }

    @Override
    public Result<List<MainboardCabinetBindDO>> selectListByField(MainboardCabinetBindDO mcb) {
        if(mcb == null)
            return ResultHelper.exception("查询条件不能为空");
        return mainboardCabinetBindService.selectListByField(mcb);
    }


    @Override
    public Result<MainboardCabinetBindDO> selectOneByField(MainboardCabinetBindDO mcb) {
        if(mcb == null)
            return ResultHelper.exception("查询条件不能为空");
        return mainboardCabinetBindService.selectOneByField(mcb);
    }

}
