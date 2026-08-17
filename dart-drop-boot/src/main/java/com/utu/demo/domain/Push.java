package com.utu.demo.domain;


import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import javax.persistence.Entity;
import javax.persistence.*;
import java.util.Date;

@Entity
@Table(name="push")
@Data

public class Push {
    @Id
    @GeneratedValue(strategy= GenerationType.IDENTITY)
    private Integer pushId;
    /**
     * 用户Id
     */
    private Integer userId;
    /**
     * 推送内容
     */
    private String pushContent;
    /**
     * 推送用户类型类型 (0.用户  1.司机)
     */
    private Integer pushUserType;
    /**
     * 推送类型 (0.系统消息  1.订单消息)
     */
    private Integer pushType;

    /**
     * 推送状态(0.未读  1.已读)
     */
    private Integer pushStatus;
    /**
     * 推送时间
     */
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date createTime;
}
