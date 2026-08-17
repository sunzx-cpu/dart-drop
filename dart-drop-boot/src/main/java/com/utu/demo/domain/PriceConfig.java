package com.utu.demo.domain;

import lombok.Data;

import javax.persistence.*;
import java.math.BigDecimal;


@Entity
@Table(name="price_config")
@Data
public class PriceConfig {

    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Integer id;

    /**
     * 车辆类型
     */
    private Integer carType;

    /**
     * 起步距离
     */
    private Integer fristDis;

    /**
     * 起步价格
     */
    private BigDecimal fristCharge;

    /**
     * 起步公斤
     */
    private Integer fristWeight;

    /**
     * 起步公斤价格
     */
    private BigDecimal fristWeightCharge;
    /**
     * 第二公斤
     */
    private Integer secondWeight;

    /**
     * 第二公斤价格
     */
    private BigDecimal secondWeightCharge;
    /**
     * 第二距离
     */
    private Integer secondDis;

    /**
     * 第二距离加收
     */
    private BigDecimal secondCharge;


    /**
     * 第三距离加收
     */
    private BigDecimal thirdCharge;

    /**
     * VIP商户收费比例
     */
    private BigDecimal vipPro;

    /**
     * 平台收费比例
     */
    private BigDecimal platformPro;

    /**
     * 夜间加价费用
     */
    private BigDecimal addCharge;

    /**
     * 取消订单扣款金额
     */
    private BigDecimal deductMoney;

    /**
     * 夜间加价费用
     */
    private BigDecimal insuranceMoney;

    /**
     * 省ID
     */
    private Integer provinceId;

    /**
     * 市ID
     */
    private Integer cityId;
}
