package com.utu.demo.domain;


import lombok.Data;

import javax.persistence.*;
import java.util.Date;


@Entity
@Table(name="invitation_log")
@Data
public class InvitationLog {


    @GeneratedValue(strategy=GenerationType.IDENTITY)
    @Id
    private Integer Id;

    private String fillCode;

    private Integer userId;

    private Date createTime;











}
