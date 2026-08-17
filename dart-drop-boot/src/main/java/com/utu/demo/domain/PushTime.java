package com.utu.demo.domain;

import lombok.Data;

import javax.persistence.*;
import java.util.Date;

@Entity
@Table(name="push_time")
@Data
public class PushTime {
    @Id
    @GeneratedValue(strategy= GenerationType.IDENTITY)
    private Integer pushTimeId;

    private Date morning;

    private Date afternoon;

    private Integer pushTimeStatus;
}
