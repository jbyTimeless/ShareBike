package com.xyy.ebike.management.infrastructure.strategy;

import com.xyy.common.utils.ValidUtils;
import com.xyy.ebike.management.common.utils.StringUtils;
import com.xyy.ebike.management.domain.entity.SmsEntity;
import com.xyy.ebike.management.infrastructure.gatewayimpl.rpc.strategy.SmsSendStrategy;
import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 发送短信
 *
 * @author wxd
 * @date 2021-12-24 10:02
 */
@Component
public class SendSmsContext {

    private Map<String, SmsSendStrategy> map = new HashMap<>();

    public SendSmsContext(List<SmsSendStrategy> strategies){
        strategies.forEach(strategy->{
            map.put(strategy.type(),strategy);
        });
    }


    public Boolean handle(SmsEntity entity) {
        Boolean flag = false;
        if (entity == null || StringUtils.isEmpty(entity.getPhone())) {
            return false;
        }
        // 手机号处理
        String phone = entity.getPhone();
        if (ValidUtils.validPhone(entity.getPhone())) {
            String smsPhone = phone.split(ValidUtils.phoneSplitStr)[1];
            flag = map.get(entity.getType()).send(entity.setPhone(smsPhone));
        }
        return flag;
    }

}
