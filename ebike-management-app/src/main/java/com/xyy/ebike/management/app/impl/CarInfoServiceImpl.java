package com.xyy.ebike.management.app.impl;

import com.google.common.collect.Lists;
import com.xyy.common.constant.MsgCodeEnum;
import com.xyy.common.utils.Assert;
import com.xyy.common.utils.CommandContextHolder;
import com.xyy.common.utils.ConvertorHelper;
import com.xyy.dto.CommandContext;
import com.xyy.dto.PageDTO;
import com.xyy.dto.PageQuery;
import com.xyy.ebike.management.api.clientobject.CarDetailCo;
import com.xyy.ebike.management.api.clientobject.CarInfoCo;
import com.xyy.ebike.management.api.clientobject.CarResultCO;
import com.xyy.ebike.management.api.clientobject.CheckCarListInServiceIdCo;
import com.xyy.ebike.management.api.dto.*;
import com.xyy.ebike.management.api.dto.*;
import com.xyy.ebike.management.api.query.CarListQry;
import com.xyy.ebike.management.app.BillRecordService;
import com.xyy.ebike.management.app.CarInfoService;
import com.xyy.ebike.management.app.GfenceUpgradeService;
import com.xyy.ebike.management.app.PermissionService;
import com.xyy.ebike.management.app.utils.ExcelUtils;
import com.xyy.ebike.management.app.utils.LocalIExcelI18nHandler;
import com.xyy.ebike.management.common.constant.ManagementMsgCode;
import com.xyy.ebike.management.common.constant.ManagementRedisKey;
import com.xyy.ebike.management.common.enums.BillRecordTypeEnum;
import com.xyy.ebike.management.common.utils.JsonUtils;
import com.xyy.ebike.management.common.utils.StringUtils;
import com.xyy.ebike.management.domain.entity.CarInfoEntity;
import com.xyy.ebike.management.domain.entity.CarResultEntity;
import com.xyy.ebike.management.domain.entity.FileEntity;
import com.xyy.ebike.management.domain.gateway.CarInfoGateway;
import com.xyy.ebike.management.domain.gateway.CarInfoRoleGateway;
import com.xyy.ebike.management.domain.gateway.FileGateway;
import com.xyy.exception.BizException;
import com.xyy.profile.annotation.JProfiler;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;
import org.springframework.web.multipart.MultipartFile;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletResponse;
import java.io.InputStream;
import java.text.SimpleDateFormat;
import java.util.*;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.Executor;
import java.util.stream.Collectors;

/**
 * 车辆管理
 *
 * @author wxd
 * @date 2021-10-29 11:37
 */
@Service
@Slf4j
public class CarInfoServiceImpl implements CarInfoService {

    private static final String CAR_INFO_TITLE = "excel.CarInfo.title";

    @Resource
    private CarInfoGateway carInfoGateway;

    @Resource
    private CarInfoRoleGateway carInfoRoleGateway;

    @Resource
    private FileGateway fileGateway;

    @Resource
    private BillRecordService billRecordService;

    @Resource
    private Executor taskExecutor;

    @Resource
    private GfenceUpgradeService gfenceUpgradeService;

    @Resource
    private PermissionService permissionService;

    @JProfiler
    @Override
    public Integer add(MultipartFile file) {
        try {
            List<CarInfoCmd> list = ExcelUtils.importExcel(file, 0, 1, true, CarInfoCmd.class);
            return carInfoGateway.add(ConvertorHelper.convert(list, CarInfoEntity.class));
        } catch (Exception e) {
            log.error("车辆信息解析失败：", e);
            throw new BizException(ManagementMsgCode.FILE_PARSE_ERROR);
        }
    }

    @JProfiler
    @Override
    public Boolean update(CarInfoListCmd cmd) {
        return carInfoGateway.update(ConvertorHelper.convert(cmd.getCarInfos(), CarInfoEntity.class));
    }

    @JProfiler
    @Override
    public Integer add(CarInfoCmd carInfoCmd) {
        return carInfoGateway.add(ConvertorHelper.copyProperties(carInfoCmd, CarInfoEntity.class));
    }

    @JProfiler
    @Override
    public Integer batch(CarInfoCmd carInfoCmd) {
        return carInfoGateway.batch(carInfoCmd.getNum(), ConvertorHelper.copyProperties(carInfoCmd, CarInfoEntity.class));
    }

    @JProfiler
    @Override
    public void export(String time, HttpServletResponse response) {
        CarInfoEntity carInfoEntity = new CarInfoEntity();
        carInfoEntity.setCreateTime(time);
        List<CarInfoEntity> list = carInfoGateway.list(carInfoEntity);
        if (StringUtils.isNull(list)) {
            throw new BizException(ManagementMsgCode.NO_CAR_INFO_AT_PRESENT);
        }
        try {
            // 获取国际化文件名
            LocalIExcelI18nHandler handler = new LocalIExcelI18nHandler();
            String fileName = handler.getLocaleName(CAR_INFO_TITLE);
            ExcelUtils.exportExcel(ConvertorHelper.convert(list, CarDetailCo.class), null, "", CarDetailCo.class, fileName, response);
        } catch (Exception e) {
            log.error("车辆信息导出失败：{}", e);
            throw new BizException(ManagementMsgCode.FILE_PARSE_ERROR);
        }

    }

    @JProfiler
    @Override
    public List<CarResultCO> batchOnline(CarInfoListCmd cmd) {
        List<CarResultEntity> carResultEntities = carInfoGateway.batchOnline(cmd.getServiceId(), ConvertorHelper.convert(cmd.getCarInfos(), CarInfoEntity.class), cmd.getLng(), cmd.getLat());
        List<String> collect = carResultEntities.stream().filter(CarResultEntity::getSuccess).map(CarResultEntity::getImei).collect(Collectors.toList());
        gfenceUpgradeService.gfenceUpgradeList(cmd.getServiceId(), collect);
        return ConvertorHelper.convert(carResultEntities, CarResultCO.class);
    }

    @JProfiler
    @Override
    public List<CarResultCO> batchOffline(CarInfoListCmd cmd) {
        List<CarResultEntity> carResultEntities = carInfoGateway.batchOffline(ConvertorHelper.convert(cmd.getCarInfos(), CarInfoEntity.class), cmd.getLng(), cmd.getLat());
        List<String> collect = carResultEntities.stream().filter(CarResultEntity::getSuccess).map(CarResultEntity::getImei).collect(Collectors.toList());
        gfenceUpgradeService.closeGfence(collect);
        return ConvertorHelper.convert(carResultEntities, CarResultCO.class);
    }

    @JProfiler
    @Override
    public void bind(CarBindDeviceCmd carBindDeviceCmd) {
        CarInfoEntity carInfoEntity = ConvertorHelper.copyProperties(carBindDeviceCmd, CarInfoEntity.class);
        if (StringUtils.isNotEmpty(carBindDeviceCmd.getImei())) {
            carInfoGateway.bindImei(carInfoEntity);
        }
        if (StringUtils.isNotEmpty(carBindDeviceCmd.getHelmet())) {
            carInfoGateway.bindHelmet(carInfoEntity);
        }
    }

    @JProfiler
    @Override
    public void bindBatch(CarBindDeviceListCmd carBindDeviceListCmd) {
        List<CarBindDeviceCmd> list = carBindDeviceListCmd.getList();
        log.info("batch bind start={}", list.size());
        // 每20辆为一组
        List<List<CarBindDeviceCmd>> partition = Lists.partition(list, 20);
        ArrayList<CompletableFuture> futureList = new ArrayList<>();
        CommandContext commandContext = CommandContextHolder.getCommandContext();
        partition.forEach(subList -> {
            CompletableFuture<Void> future = CompletableFuture.runAsync(() -> {
                CommandContextHolder.setCommandContext(commandContext);
                subList.forEach(cmd -> {
                    try {
                        bind(cmd);
                    } catch (BizException e) {
                        log.error("batch bind error carId={},result={}", cmd.getCarId(), JsonUtils.toJson(e));
                    }
                });
            }, taskExecutor);
            futureList.add(future);
            CommandContextHolder.clearContext();
        });
        futureList.forEach(future -> {
            try {
                future.get();
            } catch (Exception e) {
                log.error("batch bind get future error", e);
            }
        });
        log.info("batch bind end");
    }

    @JProfiler
    @Override
    public CarInfoCo getBind(CarBindDeviceCmd carBindDeviceCmd) {
        return ConvertorHelper.copyProperties(carInfoGateway.getBind(ConvertorHelper.copyProperties(carBindDeviceCmd, CarInfoEntity.class)), CarInfoCo.class);
    }

    @JProfiler
    @Override
    public PageDTO<CarDetailCo> page(PageQuery pageQuery) {
        PageDTO<CarDetailCo> coPageDTO = ConvertorHelper.convert(carInfoGateway.page(pageQuery), CarDetailCo.class);
        return coPageDTO;
    }

    @JProfiler
    @Override
    public Boolean update(List<CarInfoUpdateCmd> list) {
        return carInfoGateway.update(ConvertorHelper.convert(list, CarInfoEntity.class));
    }

    @JProfiler
    @Override
    public Boolean export(CarDetailCmd cmd) {
        String key = ManagementRedisKey.CAR_LIST_EXPORT_LOCK.format(CommandContextHolder.getTenantId());
        boolean flag = carInfoGateway.isExportExist(key, ManagementRedisKey.CAR_LIST_EXPORT_LOCK.getTimeout());
        if (!flag) {
            throw new BizException(ManagementMsgCode.CAR_EXPORT_EXIST);
        }
        // 添加导出记录
        Long recordId;
        String name = "车辆信息报表-" + new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new Date());
        String fileName = name.replaceAll(":", "_").replaceAll(" ", "_") + ".xlsx";
        try {
            recordId = billRecordService.addAndUpdate(new BillRecordAddCmd().setName(fileName).setFileType(BillRecordTypeEnum.CAR.getCode()).setServiceId(cmd.getServiceId())).getId();
        } catch (Exception e) {
            carInfoGateway.delExportKey(key);
            throw new BizException(ManagementMsgCode.FILE_EXPORT_ERROR);
        }
        // 异步生成文件并上传至OSS
        CommandContext context = CommandContextHolder.getCommandContext();
        taskExecutor.execute(() -> {
            try {
                CommandContextHolder.setCommandContext(context);
                List<CarInfoEntity> list = carInfoGateway.exportList(ConvertorHelper.copyProperties(cmd, CarInfoEntity.class));
                InputStream inputStream = ExcelUtils.exportExcel(ConvertorHelper.convert(list, CarDetailCo.class), null, "车辆信息报表", CarDetailCo.class);
                FileEntity fileEntity = ConvertorHelper.copyProperties(cmd, FileEntity.class);
                fileEntity.setInputStream(inputStream);
                fileEntity.setName(fileName);
                fileEntity.setFileType(BillRecordTypeEnum.CAR.getCode());
                fileEntity.setServiceId(cmd.getServiceId());
                fileEntity.setId(recordId);
                fileGateway.uploadAsync(fileEntity);
            } catch (Exception e) {
                log.error("car list export failed", e);
                BillRecordAddCmd b = new BillRecordAddCmd();
                b.setId(recordId);
                b.setStatus(2);  // 导出失败
                b.setCommandContext(CommandContextHolder.getCommandContext());
                billRecordService.addAndUpdate(b);
            } finally {
                log.info(" export delExportKey {} : ", CommandContextHolder.getTenantId());
                carInfoGateway.delExportKey(key);
            }
        });
        return true;
    }

    @JProfiler
    @Override
    public void unbind(CarBindDeviceCmd carBindDeviceCmd) {
        CarInfoEntity carInfoEntity = ConvertorHelper.copyProperties(carBindDeviceCmd, CarInfoEntity.class);
        if (StringUtils.isNotEmpty(carBindDeviceCmd.getImei())) {
            carInfoGateway.unbindImei(carInfoEntity);
        }
        if (StringUtils.isNotEmpty(carBindDeviceCmd.getHelmet())) {
            carInfoGateway.unbindHelmet(carInfoEntity);
        }
    }

    @Override
    public CarInfoCo getCar(CarInfoCmd cmd) {
        if (StringUtils.isNull(cmd.getCarId()) && StringUtils.isNull(cmd.getImei()) && StringUtils.isNull(cmd.getBatterySn())) {
            throw new BizException(ManagementMsgCode.PARAM_MISS);
        }
        CarInfoCo carInfoCo = ConvertorHelper.copyProperties(carInfoGateway.getCar(ConvertorHelper.copyProperties(cmd, CarInfoEntity.class)), CarInfoCo.class);
        Map<String, String> partsInfo = new HashMap<>();
        // 头盔
        if (StringUtils.isNotEmpty(carInfoCo.getHelmet()) && !carInfoCo.getHelmet().equals("0")) {
            partsInfo.put("helmet", carInfoCo.getHelmet());
        }
        // 摄像头
        if (StringUtils.isNotEmpty(carInfoCo.getCamera()) && !carInfoCo.getCamera().equals("0")) {
            partsInfo.put("camera", carInfoCo.getCamera());
        }
        // 道钉
        if (StringUtils.isNotEmpty(carInfoCo.getBeacon()) && !carInfoCo.getBeacon().equals("0")) {
            partsInfo.put("beacon", carInfoCo.getBeacon());
        }
        // 定向
        if (StringUtils.isNotEmpty(carInfoCo.getDirection()) && !carInfoCo.getDirection().equals("0")) {
            partsInfo.put("direction", carInfoCo.getDirection());
        }
        // 脚撑
        if (StringUtils.isNotEmpty(carInfoCo.getKickstand()) && !carInfoCo.getKickstand().equals("0")) {
            partsInfo.put("kickstand", carInfoCo.getKickstand());
        }
        // rfid
        if (StringUtils.isNotEmpty(carInfoCo.getRfid()) && !carInfoCo.getRfid().equals("0")) {
            partsInfo.put("rfid", carInfoCo.getRfid());
        }
        // 超载
        if (carInfoCo.getOverload() != null && !Objects.equals(carInfoCo.getOverload(), 0)) {
            partsInfo.put("overload", carInfoCo.getOverload().toString());
        }
        carInfoCo.setAvailableParts(partsInfo);
        return carInfoCo;
    }

    @Override
    public List<CarInfoCo> getListByImei(CarImeiCmd cmd) {
        List<CarInfoCo> carInfoCoList = new ArrayList<>();
        for (String imei : cmd.getImeiList()) {
            CarInfoCo carInfoCo = ConvertorHelper.copyProperties(carInfoGateway.getCar(new CarInfoEntity().setImei(imei)), CarInfoCo.class);
            carInfoCoList.add(carInfoCo);
        }
        return carInfoCoList;
    }

    @JProfiler
    @Override
    public List<CarDetailCo> list(CarDetailCmd cmd) {
        return ConvertorHelper.convert(carInfoGateway.list(ConvertorHelper.copyProperties(cmd, CarInfoEntity.class)), CarDetailCo.class);
    }

    @JProfiler
    @Override
    public Map<String, String> getAvailableParts(CarInfoCmd cmd) {
        CarInfoCo carInfoCo = getCar(cmd);
        Map<String, String> partsInfo = new HashMap<>();
        // 头盔
        if (StringUtils.isNotEmpty(carInfoCo.getHelmet()) && !carInfoCo.getHelmet().equals("0")) {
            partsInfo.put("helmet", carInfoCo.getHelmet());
        }
        // 摄像头
        if (StringUtils.isNotEmpty(carInfoCo.getCamera()) && !carInfoCo.getCamera().equals("0")) {
            partsInfo.put("camera", carInfoCo.getCamera());
        }
        // 道钉
        if (StringUtils.isNotEmpty(carInfoCo.getBeacon()) && !carInfoCo.getBeacon().equals("0")) {
            partsInfo.put("beacon", carInfoCo.getBeacon());
        }
        // 定向
        if (StringUtils.isNotEmpty(carInfoCo.getDirection()) && !carInfoCo.getDirection().equals("0")) {
            partsInfo.put("direction", carInfoCo.getDirection());
        }
        // 脚撑
        if (StringUtils.isNotEmpty(carInfoCo.getKickstand()) && !carInfoCo.getKickstand().equals("0")) {
            partsInfo.put("kickstand", carInfoCo.getKickstand());
        }
        // rfid
        if (StringUtils.isNotEmpty(carInfoCo.getRfid()) && !carInfoCo.getRfid().equals("0")) {
            partsInfo.put("rfid", carInfoCo.getRfid());
        }
        // 超载
        if (carInfoCo.getOverload() != null && !Objects.equals(carInfoCo.getOverload(), 0)) {
            partsInfo.put("overload", carInfoCo.getOverload().toString());
        }
        return partsInfo;
    }

    @Override
    public CarInfoCo onlineCheck(CarInfoCheckCmd cmd) {
        return ConvertorHelper.copyProperties(carInfoGateway.onlineCheck(cmd.getCarId()), CarInfoCo.class);
    }

    @Override
    public CarInfoCo offlineCheck(CarInfoCheckCmd cmd) {
        return ConvertorHelper.copyProperties(carInfoGateway.offlineCheck(cmd.getCarId()), CarInfoCo.class);
    }

    @Override
    public Boolean addCarInfoRole(CarInfoListCmd cmd) {
        Set<String> carIdSet = cmd.getCarInfos().stream().filter(info -> StringUtils.isNotEmpty(info.getCarId())).map(carinfo -> carinfo.getCarId()).collect(Collectors.toSet());
        if (carIdSet.isEmpty()) {
            throw new BizException(MsgCodeEnum.EXCEPTION, "车辆编号不能为空");
        }
        return carInfoRoleGateway.add(carIdSet, cmd.getRoleId());
    }

    @Override
    public List<CarResultCO> changeServerAndOnline(OnlineCarInfoCmd cmd) {
        return ConvertorHelper.convert(carInfoGateway.changeServerAndOnline(cmd.getServiceId(), cmd.getCarIds(), cmd.getNodeUrl()), CarResultCO.class);
    }

    @Override
    public Integer bindBatterySn(BindBatteryCmd cmd) {
        CarInfoEntity carInfoEntity = new CarInfoEntity();
        carInfoEntity.setCarId(cmd.getCarId());
        carInfoEntity.setImei(cmd.getImei());
        CarInfoEntity car = carInfoGateway.getCar(carInfoEntity);
        if (Objects.equals(cmd.getBatterySn(), car.getBatterySn())) {
            return 0;
        }
        if (StringUtils.isNotEmpty(cmd.getBatterySn())) {
            CarInfoEntity carCheckBatterySn = carInfoGateway.getCarByBatterySn(cmd.getBatterySn());
            if (carCheckBatterySn != null) {
                throw new BizException(ManagementMsgCode.ZT_BATTERY_HAVE_BIND);
            }
        }
        car.setBatterySn(cmd.getBatterySn());
        return carInfoGateway.bindBatterySn(car);
    }

    @Override
    public CarInfoCo getCarByBatterySn(CarInfoCmd cmd) {
        if (cmd.getBatterySn() == null) {
            throw new BizException(ManagementMsgCode.ZT_BATTERY_SN_NOT_NULL);
        }
        return ConvertorHelper.copyProperties(carInfoGateway.getCarByBatterySn(cmd.getBatterySn()), CarInfoCo.class);
    }

    @Override
    public List<CarInfoCo> listBy(CarListQry qry) {
        if (CollectionUtils.isEmpty(qry.getCarIds()) && CollectionUtils.isEmpty(qry.getImeis())) {
            throw new BizException(ManagementMsgCode.PARAM_MISS);
        }
        List<CarInfoEntity> carInfoEntities = null;
        if (!CollectionUtils.isEmpty(qry.getCarIds())) {
            carInfoEntities = carInfoGateway.listByCarIds(qry.getCarIds());
        }
        if (!CollectionUtils.isEmpty(qry.getImeis())) {
            carInfoEntities = carInfoGateway.listByImeis(qry.getImeis());
        }
        return ConvertorHelper.convert(carInfoEntities, CarInfoCo.class);
    }

    @JProfiler
    @Override
    public CarInfoCo carPermissionCheck(CarPermissionCheckCmd cmd) {
        CarInfoEntity carInfoEntity = carInfoGateway.getCarById(cmd.getCarId());
        List<Long> serviceRoleByPin = permissionService.getServiceRoleByPin(CommandContextHolder.genParam(BaseCmd.class));
        if (carInfoEntity.getServiceId() != null) {
            Assert.isTrue(serviceRoleByPin.contains(carInfoEntity.getServiceId()), ManagementMsgCode.CAR_NOT_BELONG_AREA);
        } else {
            Assert.isTrue(serviceRoleByPin.contains(carInfoEntity.getOldServiceId()), ManagementMsgCode.CAR_NOT_BELONG_AREA);
        }
        return ConvertorHelper.copyProperties(carInfoEntity, CarInfoCo.class);
    }

    @JProfiler
    @Override
    public CheckCarListInServiceIdCo checkCarListInServiceId(CheckCarListInServiceIdCmd cmd) {
        List<CarInfoEntity> carInfoEntities = carInfoGateway.checkCarListInServiceId(cmd.getCarIdList(), cmd.getServiceId());
        List<String> collect = carInfoEntities.stream().map(CarInfoEntity::getCarId).collect(Collectors.toList());
        List<String> inServiceCar = cmd.getCarIdList().stream().filter(collect::contains).collect(Collectors.toList());
        List<String> notInServiceCar = cmd.getCarIdList().stream().filter(n -> !collect.contains(n)).collect(Collectors.toList());
        return new CheckCarListInServiceIdCo(inServiceCar, notInServiceCar);
    }

    @Override
    public Boolean createRadPacketCar(RedPackageCarCmd cmd) {
        CarInfoEntity entity = ConvertorHelper.copyProperties(cmd, CarInfoEntity.class);
        return carInfoGateway.createRadPacketCar(entity);
    }

    @Override
    public Boolean createRadPacketCars(CreateRadPacketCmd cmd) {
        cmd.getList().forEach(redPackageCarCmd -> {
            CarInfoEntity entity = ConvertorHelper.copyProperties(redPackageCarCmd, CarInfoEntity.class);
            carInfoGateway.createRadPacketCar(entity);
        });
        return true;
    }

    @Override
    public Boolean updateExpirationTime(UpdateExpirationTime cmd) {
        return carInfoGateway.updateExpirationTime(cmd.getCarId(),cmd.getEndTime());
    }
}
