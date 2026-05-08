package com.student.demo2.common;


import lombok.Data;

@Data
public class Result<T> {
    //响应数据
    private T data;
    //响应码
    private int code;
    //响应信息
    private String msg;

    // 成功：无数据
    public static <T> Result<T> success() {
        return success(null);
    }

    // 成功：带数据
    public static <T> Result<T> success(T data) {
        Result<T> result = new Result<>();
        result.setCode(200);
        result.setMsg("操作成功");
        result.setData(data);
        return result;
    }

    // 失败
    public static <T> Result<T> fail(String msg) {
        Result<T> result = new Result<>();
        result.setCode(500);
        result.setMsg(msg);
        result.setData(null);
        return result;
    }


    // 失败：带错误码和错误信息
    public static <T> Result<T> error(int code, String msg) {
        Result<T> result = new Result<>();
        result.setCode(code);
        result.setMsg(msg);
        result.setData(null);
        return result;
    }
}
