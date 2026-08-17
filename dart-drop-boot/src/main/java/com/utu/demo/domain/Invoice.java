package com.utu.demo.domain;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import javax.persistence.*;
import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

@Entity
@Table(name="invoice")
@Data
public class Invoice {
    @Id
    @GeneratedValue(strategy= GenerationType.IDENTITY)
    private Integer invoiceId;
    /**
     * 发票抬头
     */
    private String invoiceTitle;
    /**
     * 税号
     */
    private String taxNum;
    /**
     * 发票内容
     */
    private String invoiceContent;
    /**
     * 发票金额
     */
    private BigDecimal invoiceValue;
    /**
     * 备注说明
     */
    private String remarks;
    /**
     * 地址电话
     */
//    private String addressAndPhone;
    /**
     * 开户行和账号
     */
//    private String openBank;
    /**
     * 收件人
     */
    private String addressee;
    /**
     * 联系电话
     */
    private String phone;
    /**
     * 省
     */
    private String province;
    /**
     * 市
     */
    private String city;
    /**
     * 区
     */
    private String area;
    /**
     * 详细地址
     */
    private String address;
    /**
     * 电子邮件
     */
    private String email;
    /**
     * 发票类型(0 电子发票 1 纸质发票)
     */
    private Integer invoiceType;
    /**
     * 抬头类型(0 企业单位 1 个人/非企业单位)
     */
    private Integer titleType;
    /**
     * 发票状态(0 未完成 1 已完成 2 已驳回)
     */
    private Integer invoiceState;
    //创建时间\
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date createDate;

    //修改时间
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date lastDate;

    @Transient
    private List<String> idList;
    @Transient
    private Integer userId;

    @ManyToOne
    @JoinColumn(name="userId")
    private User user;

}
