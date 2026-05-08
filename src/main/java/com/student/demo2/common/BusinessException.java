package com.student.demo2.common;


/*
 * 自定义业务异常
 */
public class BusinessException extends RuntimeException {
    //final:一旦赋值之后不能改变
    //resultCode:定义了各种错误码的枚举类，继承了ResultCode接口
    private final ResultCode resultCode;

    public BusinessException(ResultCode resultCode){
        super(resultCode.getMessage());//将错误信息传递给父类RuntimeException
        this.resultCode = resultCode;//保存错误码
    }

    public ResultCode getResultCode() {
        return resultCode;
    }
}
