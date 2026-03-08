package com.xyy.ebike.management.app.wechat.service;

import com.alibaba.fastjson.JSONObject;
import com.xyy.ebike.management.app.wechat.config.WechatOfficialConfig;
import com.xyy.ebike.management.app.wechat.util.WechatAccessTokenUtil;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.HashMap;
import java.util.Map;

/**
 * 微信公众号消息发送服务
 * @author JIA BOYAN
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class WechatOfficialMessageService {
    private final RestTemplate restTemplate;
    private final WechatAccessTokenUtil accessTokenUtil;
    private final WechatOfficialConfig wechatConfig;

    // 模板消息发送接口
    private static final String SEND_TEMPLATE_URL = "https://api.weixin.qq.com/cgi-bin/message/template/send?access_token=%s";
    // 时间格式化器
    private static final DateTimeFormatter TIME_FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    /**
     * 发送电池电量阈值通知
     *
     * @param openid     接收用户的openid
     * @param batteryId  电池设备ID
     * @param currentSoc 当前电量（百分比，Integer类型）
     * @param threshold  触发的阈值（70、50、30、10 等，用于判断提示语 ，这里逻辑可灵活调整）
     * @return 是否发送成功
     */
    public boolean sendBatterySocNotice(String openid, String batteryId, Integer currentSoc, int threshold) {
        try {
            // 1. 获取access_token
            String accessToken = accessTokenUtil.getAccessToken();
            String sendUrl = String.format(SEND_TEMPLATE_URL, accessToken);

            // 2. 构建模板消息内容（需与公众号后台模板字段匹配）
            Map<String, Object> message = new HashMap<>();
            message.put("touser", openid); // 接收用户openid
            message.put("template_id", wechatConfig.getBatteryNoticeTemplateId()); // 模板ID
            message.put("url", wechatConfig.getJumpUrl() + "?batteryId=" + batteryId); // 点击跳转URL
            message.put("data", buildTemplateData(batteryId, currentSoc, threshold)); // 模板数据

            // 3. 发送POST请求
            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_JSON);
            HttpEntity<Map<String, Object>> request = new HttpEntity<>(message, headers);

            String response = restTemplate.postForObject(sendUrl, request, String.class);
            JSONObject result = JSONObject.parseObject(response);

            // 4. 处理响应结果
            if (result.getInteger("errcode") == 0) {
                log.info("电池[{}]电量通知发送成功，用户openid：{}，当前电量：{}%", batteryId, openid, currentSoc);
                return true;
            } else {
                log.error("发送失败，错误码：{}，错误信息：{}，openid：{}",
                        result.getInteger("errcode"), result.getString("errmsg"), openid);
                return false;
            }
        } catch (Exception e) {
            log.error("发送电池电量通知异常，openid：{}，batteryId：{}", openid, batteryId, e);
            return false;
        }
    }

    /**
     * 构建模板消息数据（严格适配模板字段：
     * character_string1 → 电池电量
     * character_string2 → 电池编号
     * thing3 → 温馨提示
     * time4 → 时间 ）
     */
    private Map<String, Map<String, String>> buildTemplateData(String batteryId, Integer currentSoc, int threshold) {
        Map<String, Map<String, String>> data = new HashMap<>();
        // 电池电量（对应模板 {{character_string1.DATA}} ）
        data.put("character_string1", createDataItem(currentSoc + "%"));
        // 电池编号（对应模板 {{character_string2.DATA}} ）
        data.put("character_string2", createDataItem(batteryId));
        // 温馨提示（对应模板 {{thing3.DATA}} ，文案与模板示例一致 ）
        data.put("thing3", createDataItem("电池电量过低，请及时更换电池"));
        // 时间（对应模板 {{time4.DATA}} ，按格式生成 ）
        data.put("time4", createDataItem(LocalDateTime.now().format(TIME_FORMATTER)));
        return data;
    }

    /**
     * 创建模板消息单项（value为内容，color为颜色）
     */
    private Map<String, String> createDataItem(String value) {
        Map<String, String> item = new HashMap<>();
        item.put("value", value);
        item.put("color", "#FF5722"); // 橙色（可自定义）
        return item;
    }
}