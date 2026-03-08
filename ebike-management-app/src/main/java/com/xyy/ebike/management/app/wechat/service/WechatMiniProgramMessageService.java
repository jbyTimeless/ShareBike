package com.xyy.ebike.management.app.wechat.service;
import com.alibaba.fastjson.JSONObject;
import com.xyy.ebike.management.app.wechat.config.WechatMiniProgramConfig;
import com.xyy.ebike.management.app.wechat.util.WechatMiniProgramUtil;
import com.xyy.ebike.management.common.config.BatterySocProperties;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

/**
 微信小程序消息发送服务
 负责小程序订阅消息发送等业务逻辑，结合 Redis 缓存确保每个阈值只发送一次提醒
 @author JIA BOYAN
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class WechatMiniProgramMessageService {
    private final RestTemplate restTemplate;
    private final WechatMiniProgramUtil miniProgramUtil;
    private final WechatMiniProgramConfig miniProgramConfig;
    private final BatterySocProperties batterySocProperties;
    // 小程序订阅消息发送接口
    private static final String SEND_SUBSCRIBE_MSG_URL = "https://api.weixin.qq.com/cgi-bin/message/subscribe/send?access_token=%s";
    /**
     当电池电量低于指定阈值时发送小程序订阅消息
     结合不同阈值发送不同提醒内容
     @param openid 用户在小程序的唯一标识
     @param batteryId 电池 ID
     @param currentSoc 当前电量
     @param threshold 当前判断的电量阈值
     @return 是否发送成功
     */
    public boolean sendSubscribeMsg (String openid, String batteryId, Integer currentSoc, int threshold) {
        // 电量为 100% 时不上报
        if (currentSoc == null || currentSoc == 100) {
            return true;
        }
        List<Integer> thresholds = batterySocProperties.getTHRESHOLDS ();
        if (thresholds == null || thresholds.size () < 3) {
            log.error ("阈值配置不正确，无法发送提醒。电池 ID：{}", batteryId);
            return false;
        }
        // 获取倒数第三位和倒数第二位阈值，用于判断提醒类型
        int secondLastThreshold = thresholds.get (thresholds.size () - 2);
        int thirdLastThreshold = thresholds.get (thresholds.size () - 3);
        try {
            String accessToken = miniProgramUtil.getMiniAccessToken();
            String sendUrl = String.format(SEND_SUBSCRIBE_MSG_URL, accessToken);
            // 构建订阅消息请求体
            JSONObject requestBody = new JSONObject ();
            requestBody.put ("touser", openid);
            requestBody.put ("template_id", miniProgramConfig.getBatteryNoticeTemplateId ());
            requestBody.put ("page", miniProgramConfig.getMiniJumpPath ());
            requestBody.put ("data", buildSubscribeMsgData (
                    batteryId, currentSoc, threshold, secondLastThreshold, thirdLastThreshold));
            // 发送 POST 请求
            String response = restTemplate.postForObject (sendUrl, requestBody, String.class);
            JSONObject result = JSONObject.parseObject (response);
            if (result.getInteger("errcode") == 0) {
                log.info("小程序订阅消息发送成功，用户 openid：{}，电池 ID：{}，当前电量：{}%，阈值：{}%",
                        openid, batteryId, currentSoc, threshold);
                return true;
            } else {
                log.error ("发送小程序订阅消息失败，错误码：{}，错误信息：{}",
                        result.getInteger ("errcode"),
                        result.getString ("errmsg"));
                return false;
            }
        } catch (Exception e) {
            log.error ("发送小程序订阅消息异常，openid：{}，batteryId：{}，阈值：{}",
                    openid, batteryId, threshold, e);
            return false;
        }
    }
    /**
     构建订阅消息数据（需与小程序模板字段严格匹配）
     假设模板字段：
     character_string1.DATA → 电池电量
     character_string2.DATA → 电池编号
     thing3.DATA → 温馨提示（根据电量不同显示不同内容）
     time4.DATA → 通知时间
     character_string5.DATA → 当前阈值
     */
    private JSONObject buildSubscribeMsgData (String batteryId, Integer currentSoc, int threshold,
                                              int secondLastThreshold, int thirdLastThreshold) {
        JSONObject data = new JSONObject ();
        // 电池电量
        data.put ("character_string1", buildDataItem (currentSoc + "%"));
        // 电池编号
        data.put ("character_string2", buildDataItem (batteryId));
        // 温馨提示，根据电量不同显示不同内容
        data.put ("thing3", buildDataItem (getNotificationMessage (
                currentSoc, threshold, secondLastThreshold, thirdLastThreshold)));
        // 通知时间
        data.put ("time4", buildDataItem (
                LocalDateTime.now ().format (DateTimeFormatter.ofPattern ("yyyy-MM-dd HH:mm:ss"))));
        return data;
    }
    /**
     根据当前电量和阈值返回相应的通知消息
     */
    private String getNotificationMessage (int currentSoc, int currentThreshold,
                                           int secondLastThreshold, int thirdLastThreshold) {
        // 0% 时发送电量耗尽提醒
        if (currentSoc <= 0) {
            return "电池电量已耗尽，请立即更换电池";
        }
        // 低于倒数第三和倒数第二位阈值时，发送电量过低提醒
        else if (currentThreshold <= secondLastThreshold || currentThreshold <= thirdLastThreshold) {
            return String.format ("电池电量低于 % d%%，电池电量过低，请及时更换电池", currentThreshold);
        }
        // 其他情况发送普通提醒
        else {
            return String.format ("电池电量低于 % d%%，请注意电量变化", currentThreshold);
        }
    }
    /**
     构建订阅消息单项（value + 可选 color）
     */
    private JSONObject buildDataItem (String value) {
        JSONObject item = new JSONObject ();
        item.put ("value", value);
        // 根据阈值动态调整颜色：越低的阈值颜色越醒目
        item.put ("color", getColorByValue (value));
        return item;
    }
    /**
     根据数值动态调整消息颜色
     阈值越低，颜色越红，提醒越醒目
     */
    private String getColorByValue (String value) {
        try {
            // 提取数值部分
            int num = Integer.parseInt (value.replace ("%", ""));
            if (num <= 10) {
                return "#FF0000"; // 红色：低电量警告
            } else if (num <= 30) {
                return "#FF5722"; // 橙色：中等电量警告
            } else {
                return "#FF9800"; // 黄色：普通提醒
            }
        } catch (Exception e) {
            return "#FF5722"; // 默认颜色
        }
    }
}
