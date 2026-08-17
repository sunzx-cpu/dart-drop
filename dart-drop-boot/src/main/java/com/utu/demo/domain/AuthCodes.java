package com.utu.demo.domain;




import lombok.Data;


import javax.persistence.*;
import java.util.Date;


@Entity
@Table(name="authCodes")
@Data
public class AuthCodes {

    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Integer authCodeId;

    /**
     * 手机号码
     */
    private String phoneNum;

    /**
     * 验证码
     */
    private String authCode;

    /**
     * 创建时间
     */
    private Date createDate;

    /**
     * 最后更新时间
     */
    private Date lastDate;


}
