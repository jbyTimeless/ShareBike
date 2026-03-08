package com.xyy.ebike.management.common.utils;

import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.util.StringUtils;
import org.springframework.web.client.RestTemplate;

import java.util.Map;

/**
 * @Description TODO
 * @Author HU WEI
 * Date 2022/8/16 23:52
 */
@Slf4j
public class RestTemplateUtils {

    public static <T> String postJson(RestTemplate restTemplate, String url, T data, Map<String,String> headerMap){
        try {
            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_JSON);

            if(headerMap!=null){
                for (String headerName : headerMap.keySet()) {
                    String headerValue = headerMap.get(headerName);
                    if(StringUtils.isEmpty(headerName) || StringUtils.isEmpty(headerValue)){
                        continue;
                    }
                    headers.set(headerName,headerValue);
                }
            }
            HttpEntity<T> entity = new HttpEntity<>(data, headers);
            ResponseEntity<String> responseEntity = restTemplate.postForEntity(url, entity, String.class);
            if (responseEntity.getStatusCode().is2xxSuccessful()) {
                return responseEntity.getBody();
            }else{
                log.error("RestTemplate 请求接口失败 url="+url+" data="+JsonUtils.toJson(data));
            }
        }catch (Exception e){
            log.error("RestTemplate 请求接口异常 url="+url+" data="+JsonUtils.toJson(data),e);
        }
        return null;
    }

}
