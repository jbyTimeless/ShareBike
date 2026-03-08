package com.xyy.ebike.management;

import com.xyy.common.utils.ResultHelper;
import com.xyy.dto.Result;
import com.xyy.ebike.management.api.TcpChannelApi;
import com.xyy.ebike.management.api.co.DevIdCmd;
import com.xyy.ebike.management.app.TcpChannelService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.web.bind.annotation.RestController;


@Slf4j
@RestController
@RequiredArgsConstructor
public class TcpChannelController implements TcpChannelApi {

    private final TcpChannelService tcpChannelService;



    @Override
    public Result<String> deleteMainMap(DevIdCmd cmd) {
        if(cmd == null){
            return ResultHelper.exception("参数不能为空");
        }
        String devId = cmd.getDevId();
        if(StringUtils.isEmpty(devId)){
            return ResultHelper.exception("设备ID不能为空");
        }
        Boolean result = tcpChannelService.deleteMainMap(devId);
        return result ? ResultHelper.success("主通道删除成功") : ResultHelper.exception("删除失败");
    }

    @Override
    public Result<String> deleteBackupMap(DevIdCmd cmd) {
        if(cmd == null){
            return ResultHelper.exception("参数不能为空");
        }
        String devId = cmd.getDevId();
        if(StringUtils.isEmpty(devId)){
            return ResultHelper.exception("设备ID不能为空");
        }
        Boolean result = tcpChannelService.deleteBackupMap(devId);
        return result ? ResultHelper.success("备份通道删除成功") : ResultHelper.exception("删除失败");
    }
}
