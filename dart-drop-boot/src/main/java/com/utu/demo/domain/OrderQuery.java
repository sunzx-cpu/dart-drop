package com.utu.demo.domain;



public class OrderQuery {


    /**
     * 寄件人userId
     */
    private Integer mailId;


    /**
     * 订单类型  1--专车送  2--货运搬家
     */
    private Byte orderType;

    /**
     * 是否为预约（默认0） 0--不是  1--是
     */
    private Boolean isAppointment;


    /**
     * 订单状态 0--进行中 1--已完成 2--已取消
     */
    private Byte orderStatus;

    /**
     * 接单人userId  也可以此判断是否已接单
     */
    private Integer receiveId;


    /**
     * 订单是否开过发票
     */
    private Boolean isBill;

    public Integer getMailId() {
        return mailId;
    }

    public void setMailId(Integer mailId) {
        this.mailId = mailId;
    }

    public Byte getOrderType() {
        return orderType;
    }

    public void setOrderType(Byte orderType) {
        this.orderType = orderType;
    }

    public Boolean getAppointment() {
        return isAppointment;
    }

    public void setAppointment(Boolean appointment) {
        isAppointment = appointment;
    }

    public Byte getOrderStatus() {
        return orderStatus;
    }

    public void setOrderStatus(Byte orderStatus) {
        this.orderStatus = orderStatus;
    }

    public Integer getReceiveId() {
        return receiveId;
    }

    public void setReceiveId(Integer receiveId) {
        this.receiveId = receiveId;
    }

    public Boolean getBill() {
        return isBill;
    }

    public void setBill(Boolean bill) {
        isBill = bill;
    }
}
