package com.utu.demo.domain;


import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import javax.persistence.*;
import java.math.BigDecimal;
import java.util.Date;


@Entity
@Table(name="bd_order")
@Data
public class Order {
    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Integer id;


    @Column(name = "order_no", nullable = false)
    /**
     * 订单号
     */
    private String orderNo;

    /**
     * 寄件人userId
     */
    private Integer mailId;

    /**
     * 发件人姓名
     */
    private String sendName;

    /**
     * 发件地址城市
     */
    private String sendCity;

    /**
     * 发件地址县区
     */
    private String sendCounty;

    /**
     * 发件地址详细
     */
    private String sendAddress;

    /**
     * 发件人电话
     */
    private String sendPhone;

    /**
     * 发件人门牌号
     */
    private String sendHouseNum;

    /**
     * 发件经度
     */
    private String sendLongitude;

    /**
     * 发件纬度
     */
    private String sendLatitude;

    /**
     * 收件人姓名
     */
    private String recipientName;

    /**
     * 收件人电话
     */
    private String recipientPhone;

    /**
     * 收件人门牌号
     */
    private String recipientHouseNum;

    /**
     * 收件经度
     */
    private String recipientLongitude;

    /**
     * 收件纬度
     */
    private String recipientLatitude;

    /**
     * 收件地址城市
     */
    private String recipientCity;

    /**
     * 收件地址县区
     */
    private String recipientCounty;

    /**
     * 收件地址详细
     */
    private String recipientAddress;

    /**
     * 邮寄物品
     */
    private String goods;

    /**
     * 物品图片1
     */
    private String goodsPicture1;

    /**
     * 物品图片2
     */
    private String goodsPicture2;

    /**
     * 物品图片3
     */
    private String goodsPicture3;

    /**
     * 订单类型  0--救助单  1--专车送  2--小面包车 3--中面包车 4--小货车 5--中货车 6.大货车 7.大面包车 8.快车 9.顺风车
     */
    private Byte orderType;

    /**
     * 是否为预约（默认0） 0--不是  1--是
     */
    private Boolean isAppointment;

    /**
     * 预约时间 改为 行程时间
     */
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date appointmentDate;

    /**
     * 订单金额
     */
    private BigDecimal orderMoney;

    /**
     * 保险金额
     */
    private BigDecimal insuranceMoney;

    /**
     * 重量金额
     */
    private BigDecimal weightMoney;

    /**
     * 重量
     */
    private Integer weight;

    /**
     * 小费
     */
    private BigDecimal gratuity;
    /**
     * 司机订单金额
     */
    private BigDecimal driverOrderMoney;

    /**
     * 订单状态 0--进行中 1--已完成 2--已取消
     */
    private Byte orderStatus;

    /**
     * 接单人userId  也可以此判断是否已接单
     */
    private Integer receiveId;

    /**
     * 接单时间
     */
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date receiveTime;

    /**
     * 返程时间
     */
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
//    private Date backTime;

    /**
     * 接单地址城市
     */
    private String receiveCity;

    /**
     * 接单地址县区
     */
    private String receiveCounty;

    /**
     * 接单地址详细
     */
    private String receiveAddress;

    /**
     * 支付时间
     */
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date payTime;

    /**
     * 支付类型  默认0  1--支付宝 2--微信支付 3--账户余额
     */
    private Byte payType;

    /**
     * 签到时间
     */
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date signTime;

    /**
     * 完成时间
     */
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date completeTime;

    /**
     * 是否需要搬运 0--不需要 1--需要
     */
    private Boolean isCarry;

    /**
     * 是否完成支付
     */
    private Boolean isPay;



    /**
     * 跟车人数
     */
    private Byte followNo;

    /**
     * 创建时间
     */
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm", timezone = "GMT+8")
    private Date createTime;

    /**
     * 最后更新时间
     */
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date updateTime;

    /**
     * 乐观锁版本控制
     */
    private Integer orderVersion;

    /**
     * 保险用户填写货物的估价
     */
    private Integer commodityMoney;

    /**
     * 订单是否开过发票
     */
    private Boolean isBill;

    /**
     * 订单是否被求助过
     */
    private Boolean isHelp;

    /**
     * 订单路程
     */
    private String orderDistance;


    /**
     * 用户物品/备注
     */
    private String remarks;

    /**
     * 用户要求车型
     */
    private String requirementCarType;

    /**
     * 司机点击按钮 1--签到  2--完成
     */
    @Transient
    private Integer driverButton;

    /**
     * 司机经度
     */
    @Transient
    private String driverLongitude;

    /**
     * 司机纬度
     */
    @Transient
    private String driverLatitude;

    /**
     * 附近订单距离
     */
    @Transient
    private int distance;

    private Boolean isMyHelpOrder;

    /**
     * 是否返程
     */
//    private Boolean isBack;
    /**
     * 返程费
     */
//    private BigDecimal backMoney;
    /**
     * 司机返程金额
     */
//    private BigDecimal backDriverMoney;

    /**
     * 接单经度
     */
    private String singleLongitude;

    /**
     * 接单纬度
     */
    private String singleLatitudes;

    @ManyToOne
    @JoinColumn(name="invoiceId")
    private Invoice invoice;
    @Transient
    private Integer helpOrderId;









}

