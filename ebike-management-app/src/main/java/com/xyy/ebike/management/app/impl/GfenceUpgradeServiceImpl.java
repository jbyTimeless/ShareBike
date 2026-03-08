package com.xyy.ebike.management.app.impl;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.google.common.collect.Lists;
import com.xyy.common.utils.CommandContextHolder;
import com.xyy.common.utils.ConvertorHelper;
import com.xyy.dto.CommandContext;
import com.xyy.ebike.management.api.clientobject.GfenceUpgradeCO;
import com.xyy.ebike.management.api.dto.GfenceUpgradeCmd;
import com.xyy.ebike.management.api.dto.GfenceUpgradeServiceIdCmd;
import com.xyy.ebike.management.api.dto.GfenceUpgradeVersionResCmd;
import com.xyy.ebike.management.api.dto.SendUpgradeCmdResCmd;
import com.xyy.ebike.management.app.GfenceUpgradeService;
import com.xyy.ebike.management.app.utils.gfence.CrcUtil;
import com.xyy.ebike.management.app.utils.gfence.FenceJsonEntity;
import com.xyy.ebike.management.app.utils.gfence.GeoTransferUtils;
import com.xyy.ebike.management.app.utils.gfence.Gps;
import com.xyy.ebike.management.common.enums.DeviceUpgradeStatusEnum;
import com.xyy.ebike.management.common.utils.StringUtils;
import com.xyy.ebike.management.domain.entity.FileEntity;
import com.xyy.ebike.management.domain.entity.GfenceUpgradeConfigEntity;
import com.xyy.ebike.management.domain.entity.GfenceUpgradeRecordEntity;
import com.xyy.ebike.management.domain.gateway.DeviceGateway;
import com.xyy.ebike.management.domain.gateway.FileGateway;
import com.xyy.ebike.management.domain.gateway.GfenceUpgradeConfigGateway;
import com.xyy.ebike.management.domain.gateway.GfenceUpgradeRecordGateway;
import com.xyy.profile.annotation.JProfiler;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;

import javax.annotation.Resource;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executor;

/**
 * @author liu'jia'qing
 * @description 1、提交 --
 * @date 2021/12/13 15:59
 */
@Service
@Slf4j
public class GfenceUpgradeServiceImpl implements GfenceUpgradeService {

    @Resource
    private GfenceUpgradeConfigGateway configGateway;

    @Resource
    private GfenceUpgradeRecordGateway recordGateway;

    @Resource
    private DeviceGateway deviceGateway;

    @Resource
    private FileGateway fileGateway;

    @Resource(name = "upgradeExecutor")
    private Executor upgradeExecutor;


    @JProfiler
    @Override
    public void gfenceUpgradeScheduler() {
        // 1、获取 所有配置 围栏信息
        List<GfenceUpgradeConfigEntity> configEntityList = configGateway.getAllConfig();
        for (GfenceUpgradeConfigEntity configEntity : configEntityList) {
            // 判断是否定时触发
            if (!configEntity.getIzTimerEnable()) {
                continue;
            }
            createRecord(configEntity);
        }
    }

    @Override
    public void gfenceUpgradeList(Long serviceId,List<String> imeiList){
        if (CollectionUtils.isEmpty(imeiList)){
            return;
        }
        GfenceUpgradeConfigEntity configEntity = configGateway.getConfigByServiceId(serviceId);
        if (configEntity == null){
            return;
        }
        if (!configEntity.compareFenceVersion()) {
            // 上传url
            configEntity = updateConfigUrl(configEntity);
        }
        createUpgradeFenceVersionRecordAsync(configEntity,imeiList);
    }

    @Override
    public void closeGfence(List<String> imeiList){
        for (String imei : imeiList) {
            recordGateway.upgradeFenceEnable(imei,false);
        }
    }

    @JProfiler
    @Override
    public Boolean createTask(GfenceUpgradeCmd cmd) {
        GfenceUpgradeConfigEntity configEntity = new GfenceUpgradeConfigEntity();
        for (Long serviceId : cmd.getServiceId()) {
            // 创建配置
            GfenceUpgradeConfigEntity entity = ConvertorHelper.copyProperties(cmd, GfenceUpgradeConfigEntity.class);
            entity.setServiceId(serviceId);
            configEntity = creatConfig(entity);
            //立即更新
            if (cmd.getUpdateNow()) {
                gfenceUpgradeNow(serviceId);
            }
        }
        return StringUtils.isNotNull(configEntity);
    }

    /**
     * 立即更新
     *
     * @param ServiceId
     */
    @JProfiler
    @Override
    public void gfenceUpgradeNow(Long ServiceId) {
        GfenceUpgradeConfigEntity configEntity = configGateway.getConfigByServiceId(ServiceId);
        this.createRecord(configEntity);
    }

    @Override
    public GfenceUpgradeCO getConfig(GfenceUpgradeServiceIdCmd cmd) {
        GfenceUpgradeConfigEntity entity = configGateway.getByServiceId(cmd.getServiceId());
        if (entity == null){
            entity = new GfenceUpgradeConfigEntity();
            entity.setServiceId(cmd.getServiceId()).setIzFenceEnable(false).setIzTimerEnable(false).setIzCreateRecord(false);
            configGateway.create(entity);
        }
        return ConvertorHelper.copyProperties(entity, GfenceUpgradeCO.class);
    }

    /**
     * 创建任务记录表
     *
     * @param configEntity
     */
    private void createRecord(GfenceUpgradeConfigEntity configEntity) {
        // 2、对比配置信息和围栏中的版本号
        if (configEntity.compareFenceEnable() && configEntity.compareFenceVersion()) {
            return;
        }
        if (!configEntity.compareFenceVersion()) {
            // 上传url
            configEntity = updateConfigUrl(configEntity);
            createUpgradeFenceVersionRecordAsync(configEntity,null);
        } else if (!configEntity.compareFenceEnable()) {
            configEntity.setOldIzFenceEnable(configEntity.getIzFenceEnable());
            configEntity.setIzCreateRecord(true);
            configGateway.updateById(configEntity);
            createUpgradeFenceEnableRecordAsync(configEntity);
        }
    }

    private void createUpgradeFenceVersionRecordAsync(GfenceUpgradeConfigEntity configEntity,List<String> imeiList) {
        CommandContext commandContext = CommandContextHolder.getCommandContext();
        if (CollectionUtils.isEmpty(imeiList)){
            imeiList = deviceGateway.getImeiBydServiceId(configEntity.getServiceId());
        }
        List<List<String>> partition = Lists.partition(imeiList, 5);
        for (List<String> imeiListFive : partition) {
            try {
                upgradeExecutor.execute(new Runnable() {
                    @JProfiler
                    @Override
                    public void run() {
                        try {
                            CommandContextHolder.setCommandContext(commandContext);
                            createUpgradeFenceVersionRecordAsyncExecute(imeiListFive, configEntity);
                        } finally {
                            CommandContextHolder.clearContext();
                        }
                    }
                });
            } catch (Exception e) {
                //createUpgradeFenceVersionRecordAsyncException(configEntity, imeiListFive);
            }
        }
    }

    private void createUpgradeFenceEnableRecordAsync(GfenceUpgradeConfigEntity configEntity) {
        CommandContext commandContext = CommandContextHolder.getCommandContext();
        List<String> imeiList = deviceGateway.getImeiBydServiceId(configEntity.getServiceId());
        List<List<String>> partition = Lists.partition(imeiList, 5);
        for (List<String> imeiListFive : partition) {
            try {
                upgradeExecutor.execute(new Runnable() {
                    @JProfiler
                    @Override
                    public void run() {
                        try {
                            CommandContextHolder.setCommandContext(commandContext);
                            createUpgradeFenceEnableRecordAsyncExecute(imeiListFive, configEntity);
                        } finally {
                            CommandContextHolder.clearContext();
                        }
                    }
                });
            } catch (Exception e) {
                //createUpgradeFenceEnableRecordAsyncException(configEntity, imeiListFive);
            }
        }
    }

    private void createUpgradeFenceEnableRecordAsyncException(GfenceUpgradeConfigEntity configEntity, List<String> imeiListFive) {
        List<GfenceUpgradeRecordEntity> createRecordList = new ArrayList<>();
        for (String imei : imeiListFive) {
            GfenceUpgradeRecordEntity gfenceUpgradeRecordEntity = new GfenceUpgradeRecordEntity();
            gfenceUpgradeRecordEntity.add(imei, configEntity.getId());
            recordGateway.create(gfenceUpgradeRecordEntity);
        }
        recordGateway.insertBatch(createRecordList);
    }

    private void createUpgradeFenceEnableRecordAsyncExecute(List<String> imeiListFive, GfenceUpgradeConfigEntity configEntity) {
        List<GfenceUpgradeRecordEntity> createRecordList = new ArrayList<>();
        for (String imei : imeiListFive) {
            String jobId = recordGateway.upgradeFenceEnable(imei, configEntity.getIzFenceEnable());
            GfenceUpgradeRecordEntity gfenceUpgradeRecordEntity = new GfenceUpgradeRecordEntity();
            gfenceUpgradeRecordEntity.add(imei, configEntity.getId(), jobId);
            createRecordList.add(gfenceUpgradeRecordEntity);
        }
//        recordGateway.insertBatch(createRecordList);
    }


    private void createUpgradeFenceVersionRecordAsyncException(GfenceUpgradeConfigEntity configEntity, List<String> imeiListFive) {
        List<GfenceUpgradeRecordEntity> createRecordList = new ArrayList<>();
        for (String imei : imeiListFive) {
            GfenceUpgradeRecordEntity gfenceUpgradeRecordEntity = new GfenceUpgradeRecordEntity();
            gfenceUpgradeRecordEntity.add(imei, configEntity.getId());
            createRecordList.add(gfenceUpgradeRecordEntity);
        }
        recordGateway.insertBatch(createRecordList);
    }

    private void createUpgradeFenceVersionRecordAsyncExecute(List<String> imeiListFive, GfenceUpgradeConfigEntity configEntity) {
        List<GfenceUpgradeRecordEntity> createRecordList = new ArrayList<>();
        for (String imei : imeiListFive) {
            String jobId = recordGateway.upgradeFence(imei, configEntity.getUrl(), configEntity.getCrc(), configEntity.getIzFenceEnable());
            GfenceUpgradeRecordEntity gfenceUpgradeRecordEntity = new GfenceUpgradeRecordEntity();
            gfenceUpgradeRecordEntity.add(imei, configEntity.getId(), jobId);
            createRecordList.add(gfenceUpgradeRecordEntity);
        }
//        recordGateway.insertBatch(createRecordList);
    }


    /**
     * 服务区围栏的点，转成json格式
     *
     * @param pointLL 围栏点
     * @param version 版本
     * @return
     */
    private FenceJsonEntity pointLL2Json(String pointLL, Long version) {
        JSONArray tfPointLL = JSON.parseArray(pointLL);
        List<Gps> nodes = new ArrayList<>();
        for (int i = 0; i < tfPointLL.size(); i++) {
            JSONArray point = JSONObject.parseArray(tfPointLL.get(i).toString());
            Gps gps = GeoTransferUtils.gcj_To_Gps84(Double.valueOf(point.get(0).toString()), Double.valueOf(point.get(1).toString()));
            //Gps gps = new Gps(Double.valueOf(point.get(1).toString()), Double.valueOf(point.get(0).toString()));
            nodes.add(gps);
        }
        FenceJsonEntity fenceJsonEntity = new FenceJsonEntity();
        FenceJsonEntity.Fence fence = fenceJsonEntity.new Fence();
        fence.setMode(0).setNodeNum(nodes.size()).setNodes(nodes);
        List<FenceJsonEntity.Fence> fenceList = new ArrayList<>();
        fenceList.add(fence);
        fenceJsonEntity.setFence(fenceList);
        fenceJsonEntity.setVersion(version);
        return fenceJsonEntity;
    }

    /**
     * 本地围栏json格式转化成conf，二进制协议文件
     *
     * @param json json字符串
     * @return 二进制字符串
     */
    private ByteBuffer gfenceJson2Conf(FenceJsonEntity json) {
        byte[] signatureBytes = new byte[]{0x58, 0x69, 0x61, 0x6f, 0x61, 0x6e, 0x54, 0x65, 0x63, 0x68};
        ByteBuffer signatureBuf = ByteBuffer.wrap(signatureBytes);

        ByteBuffer versionBuf = ByteBuffer.allocate(4);
        byte[] versionUint32 = longToByte(json.getVersion());
        for (int i = 0; i <= versionUint32.length - 5; i++) {
            versionBuf.put(versionUint32[i]);
        }

        byte[] fenceNumUint8 = intToByteArray(json.getFence().size());
        ByteBuffer fenceNumBuf = ByteBuffer.allocate(1);
        fenceNumBuf.order(ByteOrder.LITTLE_ENDIAN);
        fenceNumBuf.put(fenceNumUint8[3]);
        ByteBuffer confBuf = concat(new ByteBuffer[]{signatureBuf, versionBuf, fenceNumBuf});

        for (FenceJsonEntity.Fence fence : json.getFence()) {
            // mode 0:服务区围栏 1:禁行区围栏
            ByteBuffer modeBuf = ByteBuffer.allocate(1);
            ByteBuffer nodeNumBuf = ByteBuffer.allocate(2);
            byte[] nodeNumUint16 = intToByteArray(fence.getNodeNum());
            nodeNumBuf.order(ByteOrder.LITTLE_ENDIAN);
            nodeNumBuf.put(nodeNumUint16[3]);
            // 保留
            ByteBuffer reserveBuf = ByteBuffer.allocate(4);
            confBuf = concat(new ByteBuffer[]{confBuf, modeBuf, nodeNumBuf, reserveBuf});
        }
        // 补齐16个围栏头部
        if (json.getFence().size() < 16) {
            ByteBuffer leaveHeader = ByteBuffer.allocate(7 * (16 - json.getFence().size()));
            confBuf = concat(new ByteBuffer[]{confBuf, leaveHeader});
        }
        for (FenceJsonEntity.Fence fence : json.getFence()) {
            for (Gps gps : fence.getNodes()) {
                // 实际的围栏的依次坐标
                ByteBuffer longitudeBuf = ByteBuffer.allocate(4);
                longitudeBuf.order(ByteOrder.LITTLE_ENDIAN);
                longitudeBuf.putFloat(gps.getLon().floatValue());
                ByteBuffer latitudeBuf = ByteBuffer.allocate(4);
                latitudeBuf.order(ByteOrder.LITTLE_ENDIAN);
                latitudeBuf.putFloat(gps.getLat().floatValue());
                confBuf = concat(new ByteBuffer[]{confBuf, longitudeBuf, latitudeBuf});
            }
        }
        return confBuf;
    }

    private String ossPutStream(ByteBuffer buffer, Long version, Integer crc) {
        FileEntity fileEntity = new FileEntity();
        fileEntity.setName("fence_" + version + "_" + crc + ".conf");
        InputStream inputStream = new ByteArrayInputStream(buffer.array());
        fileEntity.setInputStream(inputStream);
        // 传给设备的url 需要是 http 格式
        String upload = fileGateway.upload(fileEntity);
        String url = StringUtils.substringAfter(upload, "://");
        return "http://"+url;
    }

    /**
     * 合并buffer
     *
     * @param buffers
     * @return
     */
    private static ByteBuffer concat(ByteBuffer[] buffers) {
        int cap = 0;
        for (ByteBuffer buffer : buffers) {
            cap += buffer.capacity();
        }
        ByteBuffer result = ByteBuffer.allocate(cap);
        for (int i = 0; i < buffers.length; i++) {
            buffers[i].flip();
            result.put(buffers[i].array());
        }
        return result;
    }

    public static byte[] intToByteArray(int i) {
        byte[] result = new byte[4];
        //由高位到低位
        result[0] = (byte) ((i >> 24) & 0xFF);
        result[1] = (byte) ((i >> 16) & 0xFF);
        result[2] = (byte) ((i >> 8) & 0xFF);
        result[3] = (byte) (i & 0xFF);
        return result;
    }

    //long类型转成byte数组
    public static byte[] longToByte(long number) {
        long temp = number;
        byte[] b = new byte[8];
        for (int i = 0; i < b.length; i++) {
            b[i] = new Long(temp & 0xff).byteValue();
            // 将最低位保存在最低位
            temp = temp >> 8;
            // 向右移8位
        }
        return b;
    }

    @JProfiler
    @Override
    public void fenceSendCmdRes(SendUpgradeCmdResCmd cmd) {
        GfenceUpgradeRecordEntity records = recordGateway.getRecordByJobId(cmd.getJobId());
        // jobId没有对应记录 或 该记录已被取消（不做操作）
        if (records == null || records.getStatus().equals(DeviceUpgradeStatusEnum.CANCELED.getCode())) {
            return;
        }
        records.updateSendCmdStatus(cmd.getCode());
        recordGateway.updateById(records);
    }

    @JProfiler
    @Override
    public void fenceVersionRes(GfenceUpgradeVersionResCmd cmd) {
        GfenceUpgradeRecordEntity recordEntity = recordGateway.getNoSucRecordByImei(cmd.getImei());
        if (recordEntity == null) {
            return;
        }
        recordEntity.setGfenceVersion(cmd.getFenceVersion());
        GfenceUpgradeConfigEntity configById = configGateway.getConfigById(recordEntity.getConfigId());
        if (configById == null) {
            return;
        }
        if (cmd.getFenceVersion().equals(configById.getGfenceVersion()) && cmd.getIzFenceEnable().equals(configById.getIzFenceEnable() ? 1 : 0)) {
            recordEntity.setStatus(DeviceUpgradeStatusEnum.SUCCESS.getCode());
        } else {
            recordEntity.setStatus(DeviceUpgradeStatusEnum.FAIL.getCode());
        }
        recordGateway.updateById(recordEntity);
    }

    /**
     * 创建配置
     *
     * @param entity
     * @return
     */
    private GfenceUpgradeConfigEntity creatConfig(GfenceUpgradeConfigEntity entity) {
        // 1、配置是否存在
        GfenceUpgradeConfigEntity oldConfigEntity = configGateway.getConfigByServiceId(entity.getServiceId());
        // 2、存在 比对修改的信息
        if (StringUtils.isNotNull(oldConfigEntity)) {
            if (entity.equals(oldConfigEntity)) {
                // 信息一致 return
                return oldConfigEntity;
            } else {
                // 3、不一致 删除上一条 保存旧纪录的izFenceEnable、url等信息
                configGateway.delete(oldConfigEntity.getId());
                entity.setOldIzFenceEnable(oldConfigEntity.getOldIzFenceEnable()).setUrl(oldConfigEntity.getUrl())
                        .setCrc(oldConfigEntity.getCrc()).setGfenceVersion(oldConfigEntity.getGfenceVersion());
            }
        }
        // 不存在 新增一条
        entity.setIzCreateRecord(false);
        return configGateway.create(entity);
    }

    /**
     * 根据 围栏version 更新配置
     *
     * @param configEntity
     * @return
     */
    private GfenceUpgradeConfigEntity updateConfigUrl(GfenceUpgradeConfigEntity configEntity) {
        // 获取json格式数据
        FenceJsonEntity entity = pointLL2Json(configEntity.getPointList(), configEntity.getServiceVersion());
        // 转成buffer
        ByteBuffer buffer = gfenceJson2Conf(entity);
        // 获取crc
        Integer crc = CrcUtil.getCrc16(buffer);
        // 上传到oos
        String url = ossPutStream(buffer, configEntity.getServiceVersion(), crc);
        if (!configEntity.getIzCreateRecord()) {
            configEntity.update(url, crc);
            configGateway.updateById(configEntity);
            return configEntity;
        }
        configGateway.delete(configEntity.getId());
        GfenceUpgradeConfigEntity newConfigEntity = new GfenceUpgradeConfigEntity();
        newConfigEntity.add(configEntity.getServiceId(), url, configEntity.getIzFenceEnable(), configEntity.getIzFenceEnable(), crc, configEntity.getIzTimerEnable(), configEntity.getServiceVersion());
        return configGateway.create(newConfigEntity);
    }
}
