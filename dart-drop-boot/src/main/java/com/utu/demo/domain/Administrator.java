package com.utu.demo.domain;

import lombok.Data;

import javax.persistence.*;
import java.util.Date;

@Entity
@Table(name="administrator")
@Data
public class Administrator {

    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Integer adminId;

    /**
     * 管理员用户名
     */
    private String adminName;

    /**
     * 管理员真实姓名
     */
    private String realName;

    /**
     * 管理员密码
     */
    private String password;

    /**
     * 管理员联系电话
     */
    private String phoneNum;

    //角色ID
    private Long roleId;

    //省ID
    private Integer provinceId;

    //市ID
    private Integer cityId;

    @Transient
    private String  roleName;

    @Transient
    private String cityName;

    @Transient
    private String provinceName;

    private String headPic;

    private Date createTime;

    private Date updateTime;

    private Boolean status;

}
