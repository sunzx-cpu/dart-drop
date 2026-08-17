package com.utu.demo.domain;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import javax.persistence.*;
import java.math.BigDecimal;
import java.util.Date;

@Entity
@Table(name="help_order")
@Data

public class HelpOrder {
    @Id
    @GeneratedValue(strategy= GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "order_no", nullable = false)
    /**
     * 订单号
     */
    private String orderNo;
    /**
     * 求助人id
     */
    private Integer helpId;

    /**
     * 发起求助人经度
     */
    private String helpLongitude;

    /**
     * 发起求助人纬度
     */
    private String helpLatitude;

    /**
     * 求助地址城市
     */
    private String helpCity;

    /**
     * 求助地址县区
     */
    private String helpCounty;
    /**
     * 发起求助人地址详细
     */
    private String helpAddress;
    /**
     * 帮助人经度
     */
    private String helperLongitude;
    /**
     * 司机点击按钮 1--签到  2--完成
     */
    @Transient
    private Integer driverButton;
    /**
     * 帮助人地址城市
     */
    private String helperCity;

    /**
     * 帮助人地址县区
     */
    private String helperCounty;
    /**
     * 帮助人地址详细
     */
    private String helperAddress;
    /**
     * 帮助人纬度
     */
    private String helperLatitude;
    /**
     * 帮助人id
     */
    private Integer helperId;

    /**
     * 求助人现订单金额
     */
    private BigDecimal helpOrderMoney;

    /**
     * 求助人原始订单金额
     */
    private BigDecimal helpStartMoney;

    /**
     * 帮助人订单金额
     */
    private BigDecimal helperOrderMoney;
    /**
     * 求助单距离
     */
    private String helperDistance;

    /**
     * 求助原因
     */
    private String helpReasion;
    /**
     * 收件地址城市
     */
    private String helpRecipientCity;
    /**
     * 收件地址县区
     */
    private String helpRecipientCounty;
    /**
     * 收件人姓名
     */
    private String helpRecipientName;

    /**
     * 收件人电话
     */
    private String helpRecipientPhone;

    /**
     * 收件人门牌号
     */
    private String helpRecipientHouseNum;

    /**
     * 收件经度
     */
    private String helpRecipientLongitude;

    /**
     * 收件纬度
     */
    private String helpRecipientLatitude;

    /**
     * 物品图片1
     */
    private String helpGoodsPicture1;

    /**
     * 物品图片2
     */
    private String helpGoodsPicture2;

    /**
     * 物品图片3
     */
    private String helpGoodsPicture3;
    /**
     * 收件地址详细
     */
    private String helpRecipientAddress;

    /**
     * 求助单接单时间
     */
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date helpReceiveTime;
    /**
     *  求助发起时间
     */
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")

    private Date helpTime;


    /**
     * 求助签到时间
     */
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date helpSignTime;


    /**
     * 求助完成时间
     */
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date helpCompleteTime;

    /**
     * 求助单状态
     *   0 进行中 1 已完成  2 已取消
     */
    private Byte helpOrderStatus;

    /**
     * 求助单类型
     */
    private Byte helpOrderType;
    /**
     * 订单版本
     */
    private Integer helpOrderVersion;

}
