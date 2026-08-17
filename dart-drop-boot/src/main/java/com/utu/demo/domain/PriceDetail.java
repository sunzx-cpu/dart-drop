package com.utu.demo.domain;

import java.math.BigDecimal;

public class PriceDetail {
    /**
     * 订单总价
     */
    private BigDecimal orderMoney;

    /**
     * 按公里数计算出基本价格
     */
    private BigDecimal basicPrice;

    /**
     * 加价金额
     */
    private BigDecimal addPrice;

    /**
     * 优惠金额
     */
    private BigDecimal preferentialPrice;

    /**
     * 是否有VIP优惠
     */
    private Boolean preferential;

    /**
     * 是否加价
     */
    private Boolean isHaveAdd;

    /**
     * 是否首单
     */
    private Boolean isFrist;

    public BigDecimal getBasicPrice() {
        return basicPrice;
    }

    public void setBasicPrice(BigDecimal basicPrice) {
        this.basicPrice = basicPrice;
    }

    public BigDecimal getAddPrice() {
        return addPrice;
    }

    public void setAddPrice(BigDecimal addPrice) {
        this.addPrice = addPrice;
    }

    public BigDecimal getPreferentialPrice() {
        return preferentialPrice;
    }

    public void setPreferentialPrice(BigDecimal preferentialPrice) {
        this.preferentialPrice = preferentialPrice;
    }

    public Boolean getPreferential() {
        return preferential;
    }

    public void setPreferential(Boolean preferential) {
        this.preferential = preferential;
    }


    public Boolean getFrist() {
        return isFrist;
    }

    public void setFrist(Boolean frist) {
        isFrist = frist;
    }

    public BigDecimal getOrderMoney() {
        return orderMoney;
    }

    public void setOrderMoney(BigDecimal orderMoney) {
        this.orderMoney = orderMoney;
    }

    public Boolean getHaveAdd() {
        return isHaveAdd;
    }

    public void setHaveAdd(Boolean haveAdd) {
        isHaveAdd = haveAdd;
    }
}
