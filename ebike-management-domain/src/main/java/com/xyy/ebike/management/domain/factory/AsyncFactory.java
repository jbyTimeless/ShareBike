package com.xyy.ebike.management.domain.factory;

import com.alibaba.fastjson.JSONObject;
import com.xyy.common.utils.CommandContextHolder;
import com.xyy.common.utils.ResultHelper;
import com.xyy.dto.CommandContext;
import com.xyy.ebike.management.common.enums.LoginResultEnum;
import com.xyy.ebike.management.common.enums.OperatorTypeEnum;
import com.xyy.ebike.management.common.enums.SendMsgTypeEnum;
import com.xyy.ebike.management.common.manager.LogUtils;
import com.xyy.ebike.management.common.utils.*;
import com.xyy.ebike.management.common.utils.*;
import com.xyy.ebike.management.common.utils.ip.AddressUtils;
import com.xyy.ebike.management.common.utils.ip.IpUtils;
import com.xyy.ebike.management.common.utils.servlet.ServletUtils;
import com.xyy.ebike.management.common.utils.spring.SpringUtils;
import com.xyy.ebike.management.domain.entity.*;
import com.xyy.ebike.management.domain.gateway.*;
import com.xyy.ebike.management.domain.gateway.*;
import com.xyy.ebike.management.domain.utils.OssFileUtils;
import com.xyy.exception.BizException;
import com.xyy.ebike.management.domain.entity.*;
import eu.bitwalker.useragentutils.UserAgent;
import lombok.extern.slf4j.Slf4j;

import java.time.LocalDateTime;
import java.util.List;
import java.util.TimerTask;

/**
 * 异步工厂（产生任务用）
 *
 * @author wxd
 * @date 2021年11月9日14:12:00
 */
@Slf4j
public class AsyncFactory {
    /**
     * 记录登录信息
     *
     * @param phone           用户
     * @param loginResultEnum 登录状态
     * @param args            列表
     * @return 任务task
     */
    public static TimerTask recordLogin(final String phone, final Integer type, final String code, final String name,
                                        final LoginResultEnum loginResultEnum, final Object... args) {
        final UserAgent userAgent = UserAgent.parseUserAgentString(ServletUtils.getRequest().getHeader("User-Agent"));
        final String ip = IpUtils.getIpAddr(ServletUtils.getRequest());
        return new TimerTask() {
            @Override
            public void run() {
                String address = AddressUtils.getRealAddressByIP(ip);
                StringBuilder s = new StringBuilder();
                s.append(LogUtils.getBlock(ip));
                s.append(address);
                s.append(LogUtils.getBlock(phone));
                s.append(LogUtils.getBlock(EnumUtil.getByCode(OperatorTypeEnum.class, type).getMsg()));
                s.append(LogUtils.getBlock(code));
                s.append(LogUtils.getBlock(name));
                s.append(LogUtils.getBlock(loginResultEnum.getCode()));
                s.append(LogUtils.getBlock(loginResultEnum.getDes()));
                // 打印信息到日志
                log.info(s.toString(), args);
                // 获取客户端操作系统
                String os = userAgent.getOperatingSystem().getName();
                // 获取客户端浏览器
                String browser = userAgent.getBrowser().getName();
                // 封装对象
                UserEntity user = SpringUtils.getBean(UserGateway.class).getUser(phone);
                UserDeviceRecordEntity userDeviceRecordEntity = new UserDeviceRecordEntity()
                        .setUserId(StringUtils.isNotNull(user) ? user.getId() : null)
                        .setPhone(phone).setCode(code).setName(name)
                        .setType(type).setLoginResult(loginResultEnum.getCode()).setLoginAddress(address);
                // 插入数据
                SpringUtils.getBean(UserDeviceRecordGateway.class).add(userDeviceRecordEntity);
            }
        };
    }

    /**
     * 记录操作日志
     *
     * @param entity 实体信息
     * @return 任务
     */
    public static TimerTask infoOperationLog(OperationLogEntity entity) {
        return new TimerTask() {
            @Override
            public void run() {
                LoggerUtils.operationLog(entity);
            }
        };
    }


    public static TimerTask fileUpload(FileEntity entity, CommandContext context, Long id) {
        return new TimerTask() {
            @Override
            public void run() {
                try {
                    CommandContextHolder.setCommandContext(context);
                    OssEntity ossEntity = new OssEntity().setInputStream(entity.getInputStream())
                            .setFileName(entity.getName()).setPathPrefix(entity.getType())
                            .setTenantId(context.getTenantId()).setBillRecordId(id);
                    SpringUtils.getBean(OssFileUtils.class).upload(ossEntity);
                } finally {
                    CommandContextHolder.clearContext();
                }
            }
        };
    }

    /**
     * 发送消息
     *
     * @param type                 消息类型
     * @param remindTypes          发送方式
     * @param receivedUserEntities 接收人实体
     * @param context              CommandContext
     * @return
     */
    public static TimerTask sendMsg(Integer type, Integer[] remindTypes, List<ReceivedUserEntity> receivedUserEntities, CommandContext context) {
        return new TimerTask() {
            @Override
            public void run() {
                try {
                    CommandContextHolder.setCommandContext(context);
                    for (ReceivedUserEntity user : receivedUserEntities) {
                        for (Integer msgType : remindTypes) {
                            MsgTemplateEntity msgTemplateDO = SpringUtils.getBean(MsgTemplateGateway.class).getDetail(type, msgType);
                            // 发短信
                            if (msgType.equals(SendMsgTypeEnum.SMS.getCode())) {
                                if (StringUtils.isNull(user) && StringUtils.isNull(user.getPhone())) {
                                    log.info("SMS sending parameters are missing");
                                }
                                SmsSendEntity smsSendEntity = new SmsSendEntity();
                                smsSendEntity.setTemplateParams(user.getTemplateParams());
                                smsSendEntity.setPhone(user.getPhone());
                                smsSendEntity.setId(msgTemplateDO.getId());
                                log.debug("Call SMS send, param:{}", JSONObject.toJSONString(smsSendEntity));
                                try {
                                    Boolean bool = SpringUtils.getBean(SmsGateway.class).send(smsSendEntity);
                                    log.info("Call SMS send, call results:{},Receive phone:{}", bool, user.getPhone());
                                } catch (Throwable a) {
                                    if(a instanceof BizException){
                                        BizException e = (BizException) a;
                                        log.error("Call SMS send, call results:false,Receive phone:{},error:{}", user.getPhone(),
                                                JsonUtils.toJson(ResultHelper.exception(e.getMsgCode(),e.getMessage())));
                                    }else{
                                        log.error("Call SMS send, call results:false,Receive phone:{}", user.getPhone(), a);
                                    }
                                }
                                continue;
                            }
                            String content = msgTemplateDO.getContent();
                            // 替换消息中的占位符
                            content = MsgFormatUtils.parse(content, user.getTemplateParams());
                            boolean result = true;
                            if (msgType.equals(SendMsgTypeEnum.APP.getCode())) {
                                PushEntity entity = new PushEntity();
                                entity.setUserId(user.getReceivePin()).setAppType(user.getAppType()).setTitle(msgTemplateDO.getName())
                                        .setContent(content).setTenantId(context.getTenantId()).setExtraObj(user.getExtraObj());
                                try {
                                    result = SpringUtils.getBean(PushGateway.class).push(entity);
                                } catch (Throwable a) {
                                    log.error("push message error ", a);
                                }
                                log.debug("Call JPush,call results:{}，Receive user:{}", result, user.getReceivePin());
                            }
                            // 组装发送消息记录
                            MsgRecordEntity msgRecordDO = new MsgRecordEntity();
                            msgRecordDO.setMsgTemplateId(msgTemplateDO.getId());
                            msgRecordDO.setMsgType(msgType);
                            msgRecordDO.setTopic(msgTemplateDO.getName());
                            msgRecordDO.setTemplateParams(JSONObject.toJSONString(user.getTemplateParams()));
                            msgRecordDO.setSendTime(LocalDateTime.now());
                            msgRecordDO.setContent(content);
                            msgRecordDO.setReceivePin(user.getReceivePin());
                            msgRecordDO.setIzSuccess(result);
                            //记录入库
                            SpringUtils.getBean(MsgRecordGateway.class).create(msgRecordDO);
                        }
                    }
                } finally {
                    CommandContextHolder.clearContext();
                }
            }
        };
    }

    public static TimerTask sendSmsAsync(SmsSendEntity entity, CommandContext context) {
        return new TimerTask() {
            @Override
            public void run() {
                try {
                    CommandContextHolder.setCommandContext(context);
                    Boolean result = SpringUtils.getBean(SmsGateway.class).send(entity);
                    log.debug("send sms code {} ：{}", result ? "success" : "fail", entity.getPhone());
                } finally {
                    CommandContextHolder.clearContext();
                }
            }
        };
    }

    /**
     * 车辆更新电压方案，异步记录日志
     *
     * @param list    车辆列表
     * @param context 上下文
     * @return 返回任务
     */
    public static TimerTask updateCarBindVoltagePlan(List<CarInfoEntity> list, CommandContext context) {
        return new TimerTask() {
            @Override
            public void run() {
                try {
                    CommandContextHolder.setCommandContext(context);
                    // 刷新缓存
                    CarInfoGateway carInfoGateway = SpringUtils.getBean(CarInfoGateway.class);
                    carInfoGateway.updateRedisDetail(list.stream().map(CarInfoEntity::getCarId).toArray(String[]::new));
                    VoltagePlanGateway voltagePlanGateway = SpringUtils.getBean(VoltagePlanGateway.class);
                    list.forEach(carInfoEntity -> {
                        if (StringUtils.isNotNull(carInfoEntity.getVoltagePlanId())) {
                            // 修改电压方案
                            voltagePlanGateway.carChangeVoltagePlan(carInfoEntity);
                        }
                    });
                } finally {
                    CommandContextHolder.clearContext();
                }
            }
        };
    }

    public static TimerTask carBindPartKafka(List<CarInfoEntity> list, CommandContext context){
        return new TimerTask(){
            @Override
            public void run() {
                try {
                    CommandContextHolder.setCommandContext(context);
                    CarInfoGateway carInfoGateway = SpringUtils.getBean(CarInfoGateway.class);
                    list.forEach(n -> {
                        if (n.getImei() != null && n.getHelmet() != null) {
                            carInfoGateway.carBindPartKafka(n.getCarId(),n.getImei(),StringUtils.isNotEmpty(n.getHelmet())?1:0);
                        }
                    });
                } finally {
                    CommandContextHolder.clearContext();
                }
            }
        };
    }

    public static TimerTask deleteStorageComponentCache(List<StorageComponentEntity> list, CommandContext context){
        return new TimerTask(){
            @Override
            public void run() {
                try {
                    CommandContextHolder.setCommandContext(context);
                    StorageComponentConfigurationGateway storageComponentConfigurationGateway = SpringUtils.getBean(StorageComponentConfigurationGateway.class);
                    storageComponentConfigurationGateway.deleteStorageComponentCache(list);
                } finally {
                    CommandContextHolder.clearContext();
                }
            }
        };
    }

}
