package com.xyy.ebike.management.api.co;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


/**
 * 换电柜专用
 * 统一响应结果类
 * @author JIA BOYAN
 * @param <T>
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class CabResult<T> {
    public Integer msgType;

    public String devId;

    public Integer result;

    public T data;

    public String txnNo;

    public String errResultMeg;

    public Long nowTime;


    public static CabResult success(Object object) {
        CabResult result = new CabResult();
        result.data = object;
        result.result=1;
        return result;
    }

    public static CabResult success(Object object, Integer msgType) {
        CabResult result = new CabResult();
        result.data = object;
        result.msgType = msgType;
        result.result=1;
        return result;
    }
    //统一响应成功类
    public static CabResult success(Integer msgType, String devId, String txnNo) {
        CabResult result = new CabResult();
        result.msgType = msgType;
        result.devId = devId;
        result.result=1;
        result.txnNo = txnNo;
        return result;
    }


    public static CabResult success(Object object, Integer msgType, String devId, String txnNo) {
        CabResult result = new CabResult();
        result.data = object;
        result.msgType = msgType;
        result.devId = devId;
        result.result=1;
        result.txnNo = txnNo;
        return result;
    }

    //统一响应错误类
    public static CabResult error(String errResultMeg) {
        CabResult result = new CabResult();
        result.msgType = null;
        result.devId = "";
        result.result=0;
        result.txnNo = null;
        result.errResultMeg = errResultMeg;
        return result;
    }

    public static CabResult error() {
        CabResult result = new CabResult();
        result.msgType = null;
        result.devId = "";
        result.result=0;
        result.txnNo = null;
        return result;
    }
    //统一响应错误类
    public static CabResult error(Integer msgType, String devId, String txnNo) {
        CabResult result = new CabResult();
        result.msgType = msgType;
        result.devId = devId;
        result.result=0;
        result.txnNo = txnNo;
        return result;
    }

    public static CabResult success(Integer msgType, String devId, String txnNo, Long nowTime) {
        CabResult result = new CabResult();
        result.msgType = msgType;
        result.devId = devId;
        result.result=1;
        result.txnNo = txnNo;
        result.nowTime = nowTime;
        return result;
    }
    public static CabResult heartSuccess(Integer msgType, String devId, String txnNo) {
        CabResult result = new CabResult();
        result.msgType = msgType;
        result.devId = devId;
        result.result=0;
        result.txnNo = txnNo;
        return result;
    }


}
