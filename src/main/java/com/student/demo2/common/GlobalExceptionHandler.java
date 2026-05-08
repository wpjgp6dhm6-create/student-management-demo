package com.student.demo2.common;

import lombok.extern.slf4j.Slf4j;
import org.springframework.validation.BindException;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.servlet.resource.NoResourceFoundException;

/**
 * 全局统一异常处理器
 * 拦截项目中所有控制器抛出的异常，统一返回标准Result
 */
@Slf4j
@RestControllerAdvice
public class GlobalExceptionHandler {

    /**
     * 捕获参数校验异常 @Valid 抛出的异常
     */
    @ExceptionHandler(BindException.class)
    public Result<String> handleValidException(BindException e){
        // 获取第一个校验错误信息
        FieldError fieldError = e.getBindingResult().getFieldErrors().get(0);
        String message = fieldError.getDefaultMessage();
        // 返回统一失败结果
        return Result.fail(message);
    }

    // 2. 专门处理 404 静态资源找不到（完美屏蔽你的报错）
    @ExceptionHandler(NoResourceFoundException.class)
    public Result<?> handleNoResourceFoundException(NoResourceFoundException e) {
        // 直接返回成功，不打印日志，不报错
        return Result.success();
    }

    //处理自定义异常业务
    @ExceptionHandler(BusinessException.class)
    public Result<?> handleBusinessException(BusinessException e){
        log.error("业务异常：{}",e.getResultCode().getMessage());
        return Result.error(e.getResultCode().getCode(),e.getResultCode().getMessage());
    }

    /**
     * 捕获所有未知异常（兜底）
     * 合并原来重复的兜底方法，只保留这一个，解决冲突
     */
    @ExceptionHandler(Exception.class)
    public Result<?> handleException(Exception e){
        // 开发可以打印异常信息，生产可以隐藏
        log.error("系统异常",e);
        return Result.error(ResultCode.SERVER_ERROR.getCode(),ResultCode.SERVER_ERROR.getMessage());
    }

}