//package com.utu.demo.domain;
//
//
//import com.fasterxml.jackson.annotation.JsonFormat;
//import lombok.Data;
//import org.springframework.format.annotation.DateTimeFormat;
//import org.springframework.web.multipart.MultipartFile;
//
//
//import javax.persistence.*;
//import java.math.BigDecimal;
//import java.util.Date;
//import java.util.List;
//
//
//@Entity
//@Data
//public class AllUser{
//
//    private Integer userId;
//
//    private String userPhone;
//
//    private String realName;
//
//    /**
//     * 用户昵称
//     */
//    private String nickName;
//
//    /**
//     * 性别   0未知 1男 2女
//     */
//    private Byte sex;
//
////    /**
////     * 所属行业
////     */
////    private String industry;
//
//    /**
//     * 是否司机
//     */
//    private Boolean isDriver;
//
//    /**
//     * 是否退伍军人
//     */
//    private Boolean isSoldier;
//
//    /**
//     * 实时位置
//     */
//    private String realTimePosition;
//
//    /**
//     * 注册时间
//     */
//    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
//    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
//    private Date registerTime;
//
//    /**
//     * 注册时间
//     */
//    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
//    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
//    private Date lastDate;
//    /**
//     * 设备id
//     */
//    private String registrationId;
//
//    /**
//     * 是否Vip
//     */
//    private Boolean isVip;
//
//    /**
//     * 接单次数
//     */
//    private Integer receiveCount;
//
//    /**
//     * 账户余额
//     */
//    private BigDecimal balance;
//
//    /**
//     * 乐观锁版本控制
//     */
//    private Integer userVersion;
//
//    /**
//     * 是否收单
//     */
//    private Boolean isFrist;
//
//    /**
//     * 邀请码
//     */
//    private String inviteCode;
//
//    /**
//     * 是否已填写验证码
//     */
//    private Boolean isInviteCode;
//
//
//    /**
//     * 用户头像
//     */
//    private String userPortrait;
//
//    /**
//     * 司机类型
//     */
//    private String driverType;
//
//    /**
//     * 接收图片文件
//     */
//
//    @Transient
//    private MultipartFile file;
//
//    /**
//     *  推送用户类型类型 (0.用户  1.司机)
//     */
//
//    @Transient
//    private Integer pushUserType;
//
//    /**
//     * 是不是免平台费用户
//     */
//    @Transient
//    private Boolean isFiveHundred;
//
//}
