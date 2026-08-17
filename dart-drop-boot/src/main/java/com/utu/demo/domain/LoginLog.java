package com.utu.demo.domain;


import lombok.Data;

import javax.persistence.*;
import java.util.Date;


@Entity
@Table(name="login_log")
@Data
public class LoginLog {


    @GeneratedValue(strategy=GenerationType.IDENTITY)
    @Id
    private Integer Id;

    private String userPhone;

    private String realName;

    private Date loginTime;









}
