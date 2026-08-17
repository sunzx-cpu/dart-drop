package com.utu.demo.enums;

public enum ResultEnum {

    /**
     * 系统繁忙
     */
    BUSY(-1, false, "系统繁忙"),


    /**
     * 请求失败
     */
    FAIL(-2, false, "请求失败"),

    /**
     * 请求成功
     */
    SUCCESS(0, true, "请求成功");

    private final int code;

    private final boolean success;

    private final String msg;

    private ResultEnum(int code, boolean success, String msg) {
        this.code = code;
        this.success = success;
        this.msg = msg;
    }

    public int getCode() {
        return code;
    }

    public boolean isSuccess() {
        return success;
    }

    public String getMsg() {
        return msg;
    }
}


