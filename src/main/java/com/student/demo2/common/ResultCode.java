package com.student.demo2.common;

/**
 * 统一状态码枚举
 */
public enum ResultCode {
    // 成功
    SUCCESS(200, "操作成功"),
    // 客户端错误
    PARAM_ERROR(400, "参数错误"),
    NOT_FOUND(404, "资源不存在"),
    // 业务错误
    STUDENT_NOT_FOUND(4001, "学生信息不存在"),
    STUDENT_DELETED(4002, "学生已被删除"),
    // 服务器错误
    SERVER_ERROR(500, "服务器繁忙，请稍后再试");

    private final Integer code;
    private final String message;

    ResultCode(Integer code, String message) {
        this.code = code;
        this.message = message;
    }

    public Integer getCode() {
        return code;
    }

    public String getMessage() {
        return message;
    }
}