package com.yq.ms.entity.common;


import java.io.Serializable;

public class ApiResult<T> implements Serializable {

    private static final long serialVersionUID = 1166356696537391753L;

    private Integer code;

    private String msg;

    private T data;

    public ApiResult() {
    }

    public ApiResult(Integer code, String msg, T data) {
        this.code = code;
        this.msg = msg;
        this.data = data;
    }

    public static ApiResult success() {
        return new ApiResult(200, "success", null);
    }
    public static ApiResult ok() {
        return new ApiResult(200, "success", null);
    }

    public static ApiResult success(String msg) {
        return new ApiResult(200, msg, null);
    }

    public static ApiResult success(Object data) {
        return new ApiResult(200, null, data);
    }
    public static ApiResult success(String msg, Object data) {
        return new ApiResult(200, msg, data);
    }

    public static ApiResult error(int code, String msg) {
        return new ApiResult(code, msg, null);
    }

    public Integer getCode() {
        return code;
    }

    public void setCode(Integer code) {
        this.code = code;
    }

    public String getMsg() {
        return msg;
    }

    public void setMsg(String msg) {
        this.msg = msg;
    }

    public T getData() {
        return data;
    }

    public void setData(T data) {
        this.data = data;
    }
    public ApiResult data(T data) {
        this.data=data;
        return this;
    }
    @Override
    public String toString() {
        return "Result{" +
                "code=" + code +
                ", msg='" + msg + '\'' +
                ", data=" + data +
                '}';
    }
}

