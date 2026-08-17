package com.utu.demo.domain;


import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.multipart.MultipartFile;

import javax.persistence.*;
import java.util.Date;
import java.util.List;


@Entity
@Table(name="feed_back")
@Data
public class FeedBack {


    @GeneratedValue(strategy=GenerationType.IDENTITY)
    @Id
    private Integer Id;

    private Integer userId;

    private String feedContent;
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date createTime;

    private String feedBackImgOne;

    private String feedBackImgTwo;

    private String feedBackImgThree;

    // 接收图片文件
    @Transient
    private List<MultipartFile> file;









}
