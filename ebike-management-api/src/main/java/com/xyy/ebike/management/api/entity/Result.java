package com.xyy.ebike.management.api.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


/**
 * 统一响应结果类
 * @author JIA BOYAN
 * @param <T>
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Result<T> {
    public Integer msgType;

    public String devId;

    public Integer result;

    public T data;

    public Long txnNo;

    public String errResultMeg;

    public Long nowTime;

    public static Result success(Object object) {
        Result result = new Result();
        result.data = object;
        result.result=1;
        return result;
    }

    public static Result success(Object object,Integer msgType) {
        Result result = new Result();
        result.data = object;
        result.msgType = msgType;
        result.result=1;
        return result;
    }
    //统一响应成功类
    public static Result success(Integer msgType,String devId,Long txnNo) {
        Result result = new Result();
        result.msgType = msgType;
        result.devId = devId;
        result.result=1;
        result.txnNo = txnNo;
        return result;
    }


    public static Result success(Object object,Integer msgType,String devId,Long txnNo) {
        Result result = new Result();
        result.data = object;
        result.msgType = msgType;
        result.devId = devId;
        result.result=1;
        result.txnNo = txnNo;
        return result;
    }

    //统一响应错误类
    public static Result error(String errResultMeg) {
        Result result = new Result();
        result.msgType = null;
        result.devId = "";
        result.result=0;
        result.txnNo = null;
        result.errResultMeg = errResultMeg;
        return result;
    }

    public static Result error() {
        Result result = new Result();
        result.msgType = null;
        result.devId = "";
        result.result=0;
        result.txnNo = null;
        return result;
    }
    //统一响应错误类
    public static Result error(Integer msgType,String devId,Long txnNo) {
        Result result = new Result();
        result.msgType = msgType;
        result.devId = devId;
        result.result=0;
        result.txnNo = txnNo;
        return result;
    }

    public static Result success(Integer msgType,String devId,Long txnNo,Long nowTime) {
        Result result = new Result();
        result.msgType = msgType;
        result.devId = devId;
        result.result=1;
        result.txnNo = txnNo;
        result.nowTime = nowTime;
        return result;
    }



}
