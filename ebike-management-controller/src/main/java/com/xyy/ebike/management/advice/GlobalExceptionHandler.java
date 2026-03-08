package com.xyy.ebike.management.advice;

import com.xyy.common.constant.MsgCodeEnum;
import com.xyy.common.utils.ResultHelper;
import com.xyy.dto.Result;
import com.xyy.exception.BizException;
import org.apache.commons.lang3.ArrayUtils;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.validation.BindException;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

/**
 * @Description TODO
 * @Author HU WEI
 * Date 2021/9/22 11:58 上午
 */
@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public Result<Object> handleMethodArgumentNotValidException(MethodArgumentNotValidException exception) {
        FieldError fieldError = exception.getBindingResult().getFieldError();
        return ResultHelper.paramError(fieldError.getField() + " " + fieldError.getDefaultMessage());
    }

    @ExceptionHandler(BizException.class)
    public Result<Object> handleBizException(BizException exception){
        return ResultHelper.exception(exception.getMsgCode(),exception.getArgs(),exception.getMessage());
    }

    @ExceptionHandler(BindException.class)
    public Result<Object> handleBindException(BindException exception){
        FieldError fieldError = exception.getBindingResult().getFieldError();
        return ResultHelper.paramError(fieldError.getField()+" "+fieldError.getDefaultMessage());
    }

    @ExceptionHandler(HttpMessageNotReadableException.class)
    public Result<Object> handleHttpMessageNotReadableException(HttpMessageNotReadableException exception){
        return ResultHelper.exception(MsgCodeEnum.PARAM_EXCEPTION,"http message not readable");
    }

    @ExceptionHandler(Exception.class)
    public Result<Object> handleException(Exception exception){
        StackTraceElement[] stackTrace = exception.getStackTrace();
        String firstStackTraceInfo = ArrayUtils.isEmpty(stackTrace)?"":stackTrace[0].toString();
        return ResultHelper.exception(exception.getClass().getSimpleName()+":"+exception.getMessage()+" "+firstStackTraceInfo);
    }

}
