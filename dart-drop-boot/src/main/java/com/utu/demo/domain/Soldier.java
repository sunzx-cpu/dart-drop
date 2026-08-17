package com.utu.demo.domain;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.multipart.MultipartFile;

import javax.persistence.*;
import java.util.Date;
import java.util.List;
@Entity
@Table(name="soldier")
@Data
public class Soldier {
    @Id
    @GeneratedValue(strategy= GenerationType.IDENTITY)
    private Integer soldierId;
    /**
     * 身份证正面
     */
    private String soldierIdCardPositive;
    /**
     * 身份证反面
     */
    private String soldierIdCardOther;

    /**
     * 退伍军人证件照
     */
    private String iDPhoto;

    @OneToOne
    @JoinColumn(name="userId")
    private User user;

    // 接收图片文件
    @Transient
    private List<MultipartFile> file;

    /**
     * 认证状态
     */
    private Integer soldierState;

    //创建时间
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date createDate;

    //修改时间
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date lastDate;


}
