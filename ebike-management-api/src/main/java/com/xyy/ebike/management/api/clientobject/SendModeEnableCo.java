package com.xyy.ebike.management.api.clientobject;

import lombok.Data;

/**
 * @author liu'li'yi
 * @description
 * @date 2022/3/3 17:11
 */
@Data
public class SendModeEnableCo {

    private Boolean izSys;
    private Boolean izSms;
    private Boolean izApp;

    public SendModeEnableCo(){
        this.izApp = false;
        this.izSms = false;
        this.izSys = false;
    }
}
