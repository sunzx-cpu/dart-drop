package com.utu.demo.domain;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.multipart.MultipartFile;

import javax.persistence.*;
import java.util.Date;
import java.util.List;

@Entity
@Table(name="vip_user")
@Data
public class VipUser {
    @Id
    @GeneratedValue(strategy= GenerationType.IDENTITY)
    private Integer vipUserId;

//    private Integer userId;
    /**
     *  营业执照
     */
    private String businessLicense;

    /**
     * 法人身份证正面
     */
    private String IdCardFront;

    /**
     * 法人身份证反面
     */
    private String IdCardBack;

    // 接收图片文件
    @Transient
    private List<MultipartFile> file;

    //审核状态
    private Integer vipState;

    //创建时间
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date createDate;

    //修改时间
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date lastDate;

    @OneToOne
    @JoinColumn(name="userId")
    private User user;




}
