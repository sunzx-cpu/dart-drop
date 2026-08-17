package com.utu.demo.domain;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.multipart.MultipartFile;

import javax.persistence.*;
import java.util.Date;
import java.util.List;

@Entity
@Table(name="tempdriver")
@Data
public class TempDriver {
    @Id
    @GeneratedValue(strategy= GenerationType.IDENTITY)
    private Integer driverId;
    /**
     * 用户Id
     */
//    private Integer userId;

    /**
     * 城市
     */
    private String city;

    /**
     *  身份证号
     */
    private String idCard;

    /**
     *  真实姓名
     */
    private String driverName;

    /**
     *  紧急联系人
     */
    private String emergencyContact;

    /**
     * 紧急联系人电话
     */
    private String emergencyContactTelephone;

    /**
     *  车牌号码
     */
    private String carNum;

    /**
     *  昵称
     */
    private String nickName;

    /**
     *  车辆类别 (1.专车 2.小面包车 3.中面包车 4.小货车 5.中货车 6.大货车 7.大面包车 8.快车 9.顺风车)
     */
    private String carType;

    /**
     *  身份证照片
     */
    private String idCardPicture;

    /**
     *  手持身份证照片
     */
    private String handIdCardPicture;

    /**
     *  驾驶证照片
     */
    private String driverLicense;

    /**
     *  行驶证照片
     */
    private String vehicleLicense;

    /**
     *  电话号
     */
    private String phone;

    /**
     *  性别
     */
    private Boolean sex;

    /**
     *  是不是免平台费用户
     */
    private Boolean isFiveHundred;

    /**
     *  准驾车型
     */
    private String licenseType;

    // 接收图片文件
    @Transient
    private List<MultipartFile> file;

    //创建时间
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date createDate;

    //修改时间
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date lastDate;

    /**
     * 认证状态
     */
    private Integer driverState;
//    @OneToOne
//    @JoinColumn(name="userId")
//    private User user;


    @Transient
    private String driverCity;

    @Transient
    private String driverTel;


}
