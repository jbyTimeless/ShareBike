package com.xyy.ebike.management;

import com.xyy.common.utils.CommandContextHolder;
import com.xyy.dto.CommandContext;
import com.xyy.ebike.management.domain.entity.VoltagePlanEntity;
import com.xyy.ebike.management.domain.gateway.MsgTemplateGateway;
import com.xyy.ebike.management.domain.gateway.VoltagePlanGateway;
import com.xyy.ebike.management.infrastructure.gatewayimpl.database.dataobject.DeviceUpgradeRecordDO;
import com.xyy.ebike.management.infrastructure.gatewayimpl.database.mapper.DeviceUpgradeRecordMapper;
import lombok.extern.slf4j.Slf4j;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;

import java.util.ArrayList;

/**
 * 电压方案测试
 *
 * @author wxd
 * @date 2021-10-27 10:26
 */
@RunWith(SpringRunner.class)
@SpringBootTest(classes = {EbikeManagementApplication.class})
@Slf4j
public class VoltagePlanTest {

    @Autowired
    private VoltagePlanGateway voltagePlanGateway;
    @Autowired
    private DeviceUpgradeRecordMapper deviceUpgradeRecordMapper;


    @Autowired
    private MsgTemplateGateway templateGateway;

    @Test
    public void add() {
        templateGateway.installTemplate("2", "test", "test");
    }

    @Test
    public void del_test() {
        voltagePlanGateway.delete(1453178053817995265L);
        VoltagePlanEntity voltagePlanEntity = new VoltagePlanEntity();
        voltagePlanEntity.setName("修改测试2");
        voltagePlanGateway.update(voltagePlanEntity);
    }

    @Test
    public void updateBatch() {
        ArrayList<DeviceUpgradeRecordDO> objects = new ArrayList<>();
        DeviceUpgradeRecordDO deviceUpgradeRecordDO1 = new DeviceUpgradeRecordDO();
        deviceUpgradeRecordDO1.setId(64653448396148116L);
        deviceUpgradeRecordDO1.setSendCmdStatus(1);
        objects.add(deviceUpgradeRecordDO1);
        DeviceUpgradeRecordDO deviceUpgradeRecordDO2 = new DeviceUpgradeRecordDO();
        deviceUpgradeRecordDO2.setId(64653448396148115L);
        deviceUpgradeRecordDO2.setSendCmdStatus(1);
        objects.add(deviceUpgradeRecordDO2);
        CommandContext commandContext = new CommandContext();
        commandContext.setPin("sss");
        commandContext.setTenantId("1");
        CommandContextHolder.setCommandContext(commandContext);

        deviceUpgradeRecordMapper.updateBatch(objects);
    }

    public static void main(String[] args) {
        // 创建线程池//        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(10, 1000, 60,
//                TimeUnit.MILLISECONDS, new ArrayBlockingQueue<>(5, true),
//                Executors.defaultThreadFactory(), new ThreadPoolExecutor.AbortPolicy());
//
//        int s = 1;
//        for (int i = 0; i < 10; i++) {
//            threadPoolExecutor.execute(() -> {
//                System.out.println(s);
//                try {
//                    Thread.sleep(2);
//                } catch (InterruptedException e) {
//                    e.printStackTrace();
//                }
//            });
//        }
        Double newVoltage = 44.35;
        System.out.println((0.0000514789 * Math.pow(newVoltage, 3) - 0.005120385 * Math.pow(newVoltage, 2) + 0.241923471 * newVoltage - 4.977783815) * 100);
    }


}
