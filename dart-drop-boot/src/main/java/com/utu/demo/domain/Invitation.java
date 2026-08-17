package com.utu.demo.domain;

import lombok.Data;

import javax.persistence.*;

/**
 * 邀请
 */
@Entity
@Table(name="Invitation")
@Data
public class Invitation {
    @Id
    @GeneratedValue(strategy= GenerationType.IDENTITY)
    private Integer id;

    private Integer userId;

    private Integer invitationUserId;

    private Boolean  isFinish;
}
