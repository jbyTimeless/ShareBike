package com.xyy.ebike.management.app.utils;

import cn.jiguang.common.ClientConfig;
import cn.jpush.api.JPushClient;
import cn.jpush.api.push.PushResult;
import cn.jpush.api.push.model.Message;
import cn.jpush.api.push.model.Options;
import cn.jpush.api.push.model.Platform;
import cn.jpush.api.push.model.PushPayload;
import cn.jpush.api.push.model.audience.Audience;
import cn.jpush.api.push.model.notification.AndroidNotification;
import cn.jpush.api.push.model.notification.IosNotification;
import cn.jpush.api.push.model.notification.Notification;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import lombok.extern.slf4j.Slf4j;

import java.util.Map;

/**
 * @author liu'li'yi
 * @description
 * @date 2021/12/1 11:28
 */
@Slf4j
public class JPushUtils {

    //todo 目前先都用电驴商家端的
    private static final String APP_KEY = "6bde4c3d89b451eb2e621550";
    private static final String MASTER_SECRET = "cc0ce978527ed94759deb108";
    private static final String APP_NAME = "电驴商家端";

    /**
     * 给所有平台的该用户发送消息
     * @param userId     用户ID
     * @param appType    1:用户端  2：商家端
     * @param Content    消息内容
     * @param extraObj   附加字段
     * @return
     */
    public static String buildPushObject_all_platform_tag(String userId, Integer appType, String Content, Map<String, String> extraObj) {
        // todo 查询app的推送key和secret
        // 创建推送对象
        JPushClient jpushClient = new JPushClient(MASTER_SECRET, APP_KEY, null, ClientConfig.getInstance());
        try {
            extraObj.put("alert", Content); // 消息
            extraObj.put("title", APP_NAME); // 标题
            // 构建推送参数
            PushPayload pushPayload = PushPayload.newBuilder()
                    .setPlatform(Platform.all())
                    .setAudience(Audience.alias(userId))
                    .setNotification(Notification.newBuilder()
                            .setAlert(extraObj)
                            .addPlatformNotification(AndroidNotification.newBuilder()
                                    .addExtras(extraObj)
                                    .build())
                            .addPlatformNotification(IosNotification.newBuilder()
                                    .addExtras(extraObj)
                                    .setBadge(0) // 角标数
                                    .build())
                            .build())
                    .build();
            PushResult result = jpushClient.sendPush(pushPayload);
            return result.statusCode + "";
        } catch (Exception e) {
            log.error(e.getMessage());
        } finally {
            jpushClient.close();
        }
        return "客户端不存在";
    }

    /**
     * 广播给所有平台的所有用户
     * @param content 广播内容
     * @return
     */
    public static PushPayload buildPushObject_all_alias_alert(String content) {
        return PushPayload.newBuilder()
                .setPlatform(Platform.all())//设置接受的平台
                .setAudience(Audience.all())//Audience设置为all，说明采用广播方式推送，所有用户都可以接收到
                .setNotification(Notification.alert(content))
                .build();
    }


    /**
     * 发送安卓指定用户弹窗
     * @param userId 用户
     * @param Content 内容
     * @param extraObj 额外字段
     * @return
     */
    public static PushPayload buildPushObject_android_tag_alertWithTitle(String userId, String Content, Map<String, String> extraObj) {
        extraObj.put("alert", Content); // 消息
        extraObj.put("title", APP_NAME); // 标题
        JSONObject jsonObject = JSON.parseObject(JSONObject.toJSONString(extraObj));
        PushPayload pushPayload = null;
        pushPayload = PushPayload.newBuilder()
                .setNotification(Notification.newBuilder().addPlatformNotification(
                        AndroidNotification.newBuilder()
                                .setAlert(jsonObject)
                                .addExtras(extraObj)
                                .build()
                ).addPlatformNotification(IosNotification.newBuilder()
                        .setContentAvailable(true)
                        .setAlert(jsonObject)
                        .setBadge(0) // 角标数
                        .setSound("happy") // 通知声音
                        .addExtras(extraObj)
                        .build()
                ).build())
                .setOptions(Options.newBuilder().setApnsProduction(true).build())
                .setPlatform(Platform.android()) // 发送Android
                .setAudience(Audience.alias(userId)) // Audience.alias("userId") Audience.alias(userId+"")
                /*.setMessage(Message.content(jsonObject.toString()))*/
                .build();
        return pushPayload;
    }

    /**
     * 发送ios指定用户弹窗
     * @param userId 用户
     * @param Content 内容
     * @param extraObj 额外字段
     * @return
     */
    public static PushPayload buildPushObject_ios_tag_alertWithExtrasAndMessage(String userId, String Content, Map<String, String> extraObj) {
        extraObj.put("alert", Content);
        extraObj.put("title", APP_NAME);
        JSONObject jsonObject = JSON.parseObject(JSONObject.toJSONString(extraObj));
        PushPayload pushPayload = null;
        pushPayload = PushPayload.newBuilder()
                .setPlatform(Platform.ios())
                .setAudience(Audience.alias(userId))
                .setNotification(Notification.newBuilder()
                        .addPlatformNotification(IosNotification.newBuilder()
                                .setContentAvailable(true)
                                .setAlert(jsonObject)
                                .setBadge(0) // 角标数
                                .setSound("happy") // 通知声音
                                .addExtras(extraObj)
                                .build())
                        .build())
                .setOptions(Options.newBuilder()
                        .build())
                .build();
        return pushPayload;
    }
}
