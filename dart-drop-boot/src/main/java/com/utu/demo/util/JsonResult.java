package com.utu.demo.util;

import com.utu.demo.enums.ResultEnum;

public class JsonResult {

    private int code;// 是否成功
    private boolean success = true;// 是否成功
    private String msg;// 提示信息
    private Object data = null; // 其他信息

    @Override
    public String toString() {
        return "JsonResult{" +
                "code=" + code +
                ", success=" + success +
                ", msg='" + msg + '\'' +
                ", data=" + data +
                '}';
    }

    /**
     * 默认请求成功
     *
     * @return
     */
    public static JsonResult result() {
        return new JsonResult(ResultEnum.SUCCESS.getCode(), ResultEnum.SUCCESS.isSuccess(), ResultEnum.SUCCESS.getMsg(),
                null);
    }

    /**
     * 返回成功值，不含msg,包含数组
     *
     * @param data
     *            数组
     * @return
     */
    public static JsonResult result(Object data) {
        return new JsonResult(ResultEnum.SUCCESS.getCode(), ResultEnum.SUCCESS.isSuccess(), data);
    }
    /**
     * 返回成功值，不含msg,包含数组
     *
     * @param data
     *            数组
     * @return
     */
    public static JsonResult result(String msg,Object data) {
        return new JsonResult(ResultEnum.SUCCESS.getCode(), ResultEnum.SUCCESS.isSuccess(),msg,data);
    }

    /**
     * 自己给出一个状态值，一个Object
     *
     * @param result
     *            选择性的给出一个值
     * @param data
     *            其他信息
     * @return
     */
    public static JsonResult result(ResultEnum result, Object data) {
        return new JsonResult(result.getCode(), result.isSuccess(), result.getMsg(), data);
    }

    /**
     * 默认请求成功，返回一个obj
     *
     * @param data
     *            其他信息
     * @return
     */
    public static JsonResult success(Object data) {
        return new JsonResult(ResultEnum.SUCCESS.getCode(), ResultEnum.SUCCESS.isSuccess(), ResultEnum.SUCCESS.getMsg(),
                data);
    }

    /**
     * 请求失败，返回一个msg
     *
     * @param msg
     *            自己定义的msg
     * @return
     */
    public static JsonResult fail(String msg) {
        return new JsonResult(ResultEnum.FAIL.getCode(), ResultEnum.FAIL.isSuccess(), msg, null);
    }

    /**
     * 系统繁忙，返回一个msg
     *
     *
     *            自己定义的msg
     * @return
     */
    public static JsonResult busy() {
        return new JsonResult(ResultEnum.BUSY.getCode(), ResultEnum.BUSY.isSuccess(), ResultEnum.BUSY.getMsg(), null);
    }

    /**
     * 无参构造函数
     *
     */
    public JsonResult() {

    }

    /**
     * 三参构造函数
     *
     * @param code
     *            状态值
     * @param success
     *            boolean值
     * @param data
     *            其他信息
     */
    public JsonResult(int code, boolean success, Object data) {
        this.code = code;
        this.success = success;
        this.data = data;
    }

    /**
     * 四参构造函数
     *
     * @param code
     *            状态值
     * @param success
     *            boolean值
     * @param msg
     *            信息
     * @param data
     *            数组
     */
    public JsonResult(int code, boolean success, String msg, Object data) {
        this.code = code;
        this.success = success;
        this.msg = msg;
        this.data = data;
    }

    public int getCode() {
        return code;
    }

    public void setCode(int code) {
        this.code = code;
    }

    public boolean isSuccess() {
        return success;
    }

    public void setSuccess(boolean success) {
        this.success = success;
    }

    public String getMsg() {
        return msg;
    }

    public void setMsg(String msg) {
        this.msg = msg;
    }

    public Object getData() {
        return data;
    }

    public void setData(Object data) {
        this.data = data;
    }

}

