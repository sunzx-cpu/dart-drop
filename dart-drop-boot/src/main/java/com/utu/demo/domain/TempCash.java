package com.utu.demo.domain;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import javax.persistence.*;
import java.math.BigDecimal;
import java.util.Date;

@Entity
@Table(name="tempcash")
@Data
public class TempCash {
    @Id
    @GeneratedValue(strategy= GenerationType.IDENTITY)
    private Integer cashId;
    /**
     * 到账方式
     */
    private String accountWay;
    /**
     * 开户行
     */
    private String bank;
    /**
     * 银行卡号/支付宝号
     */
    private String cardNumber;
    /**
     * 提取金额
     */
    private BigDecimal value;
    /**
     * 申请时间
     */
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date createDate;
    /**
     * 到账时间
     */
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date lastDate;
    /**
     * 提现状态(0 未完成 1 已完成 2 已驳回)
     */
    private Integer cashState;
    /**
     * 提现类型(0 银行卡 1 支付宝)
     */
//    private Integer cashType;
    /**
     * 支付宝昵称
     */
    private String AliNickname;
    /**
     * 持卡人姓名/支付宝用户真实姓名
     */
    private String realName;
    @ManyToOne
    @JoinColumn(name="userId")
    private User user;

}
