package com.xyy.ebike.management.infrastructure.utils;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.aliyun.openservices.log.Client;
import com.aliyun.openservices.log.common.LogContent;
import com.aliyun.openservices.log.common.QueriedLog;
import com.aliyun.openservices.log.exception.LogException;
import com.aliyun.openservices.log.response.GetLogsResponse;
import com.xyy.ebike.management.common.constant.ManagementMsgCode;
import com.xyy.ebike.management.common.utils.JsonUtils;
import com.xyy.ebike.management.common.utils.StringUtils;
import com.xyy.ebike.management.domain.entity.OperationLogEntity;
import com.xyy.ebike.management.domain.entity.SlsLogQueryEntity;
import com.xyy.ebike.management.infrastructure.config.log.SlsLogConfig;
import com.xyy.exception.BizException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.annotation.Configuration;

import javax.annotation.Resource;
import java.time.LocalDateTime;
import java.util.*;

/**
 * SLS日志服务工具类
 *
 * @author wxd
 * @date 2021-11-30 10:59
 */
@Configuration
@Slf4j
public class SlsLogUtils {

    @Resource
    private SlsLogConfig slsLogConfig;

    /**
     * 查询日志
     *
     * @param entity 条件参数
     * @return
     */
    public List<OperationLogEntity> queryLogs(SlsLogQueryEntity entity) {
        log.debug("slsLogConfig : {}", slsLogConfig);
        List<OperationLogEntity> list = new ArrayList<>();
        Client client = new Client(slsLogConfig.getEndpoint(), slsLogConfig.getAccessId(), slsLogConfig.getAccessKey());
        String projectName = slsLogConfig.getProjectName();
        String logstoreName = slsLogConfig.getLogstoreName();
//        System.out.println(String.format("ready to query logs from %s", logstoreName));
        //fromTime和toTime表示查询日志的时间范围，Unix时间戳格式。
        int fromTime = StringUtils.isNull(entity.getStartTime()) ? (int) (System.currentTimeMillis() / 1000 - 3600 * 24) : entity.getStartTime();
        int toTime = StringUtils.isNull(entity.getEntTime()) ? fromTime + 3600 * 24 : entity.getEntTime();
        GetLogsResponse getLogsResponse = null;
        try {
            String queryStr = queryStr(entity);
            log.debug("SLS日志查询条件：queryStr : {},fromTime: {},toTime : {},line : {},offset : {},reverse : {},",
                    queryStr, fromTime, toTime, entity.getPageSize(), (entity.getPageNum() - 1) * entity.getPageSize(), entity.isReverse());
            if (entity.getPageSize() <= 0) {
                getLogsResponse = client.GetLogs(projectName, logstoreName, fromTime, toTime, "", queryStr);

            } else {
                getLogsResponse = client.GetLogs(projectName, logstoreName, fromTime, toTime, "", queryStr, entity.getPageSize(), (entity.getPageNum() - 1) * entity.getPageSize(), entity.isReverse());

            }
        } catch (LogException e) {
            log.error("SLS查询异常", e);
            throw new BizException(ManagementMsgCode.SLS_SEARCH_ERROR, e.getMessage());
        }
        for (QueriedLog logs : getLogsResponse.getLogs()) {
            Map<String, Object> map = new HashMap<>(16);
            for (LogContent mContent : logs.mLogItem.mContents) {
                map.put(mContent.mKey, mContent.mValue);
            }
            JSONObject jsonResult = JSONObject.parseObject(JsonUtils.toJson(map));
            try {
                OperationLogEntity result = JSON.toJavaObject(jsonResult, OperationLogEntity.class);
                list.add(result);
            } catch (Throwable a) {
                OperationLogEntity result = parse(jsonResult);
                list.add(result);
            }
        }
        return list;
    }

    public String queryStr(SlsLogQueryEntity entity) {
        StringBuilder result = new StringBuilder();
        OperationLogEntity query = entity.getOperationLogEntity();
        if (StringUtils.isNotNull(query)) {
            if (StringUtils.isNotEmpty(query.getPins())) {
                result.append("(");
                for (int i = 0; i < query.getPins().size(); i++) {
                    if (i == 0) {
                        result.append("pin :").append(query.getPins().get(i));
                    } else {
                        result.append(" OR pin :").append(query.getPins().get(i));
                    }
                }
                result.append(")");
            }
            if (StringUtils.isNotEmpty(query.getEventType())) {
                String[] types = query.getEventType().split(",");
                if (result.length() != 0) {
                    result.append(" AND ");
                }
                result.append("(");
                for (int i = 0; i < types.length; i++) {
                    if (i == 0) {
                        result.append("eventType :").append(types[i]);
                    } else {
                        result.append(" OR eventType :").append(types[i]);
                    }
                }
                result.append(")");
            }
            if (StringUtils.isNotEmpty(query.getPlatform())) {
                String[] platforms = query.getPlatform().split(",");
                if (result.length() != 0) {
                    result.append(" AND ");
                }
                result.append("(");
                for (int i = 0; i < platforms.length; i++) {
                    if (i == 0) {
                        result.append("platform :").append(platforms[i]);
                    } else {
                        result.append(" OR platform :").append(platforms[i]);
                    }
                }
                result.append(")");
            }
            Map<String, Object> map = JSONObject.parseObject(JsonUtils.toJson(query), Map.class);
            Iterator<Map.Entry<String, Object>> iterator = map.entrySet().iterator();
            while (iterator.hasNext()) {
                Map.Entry<String, Object> next = iterator.next();
                if (StringUtils.isNull(next.getValue()) || StringUtils.isEmpty(next.getValue().toString())
                        || "pins".equals(next.getKey()) || "eventType".equals(next.getKey()) || "platform".equals(next.getKey())) {
                    continue;
                }
                if (result.length() != 0) {
                    result.append(" AND ");
                }
                result.append(next.getKey()).append(":").append(next.getValue());
            }
        }
        return result.toString();
    }

    public static OperationLogEntity parse(JSONObject jsonObject) {
        OperationLogEntity operationLogEntity = new OperationLogEntity();
        operationLogEntity.setCarId(jsonObject.getString("carId"));
        operationLogEntity.setContent(jsonObject.getString("content"));
        operationLogEntity.setEventName(jsonObject.getString("eventName"));
        operationLogEntity.setEventType(jsonObject.getString("eventType"));
        operationLogEntity.setImei(jsonObject.getString("imei"));
        operationLogEntity.setName(jsonObject.getString("name"));
        operationLogEntity.setPhone(jsonObject.getString("phone"));
        operationLogEntity.setPin(jsonObject.getString("pin"));
        operationLogEntity.setResult(jsonObject.getString("result"));
        operationLogEntity.setTenantId(jsonObject.getString("tenantId"));
        operationLogEntity.setTraceId(jsonObject.getString("traceId"));
        try {
            operationLogEntity.setTime((LocalDateTime) jsonObject.get("time"));
        } catch (Exception e) {
            log.warn("log return time parse error jsonObject={},time={}", jsonObject, jsonObject.get("time"));
        }
        return operationLogEntity;
    }

}
