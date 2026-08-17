package com.utu.demo.domain;

import lombok.Data;

import javax.persistence.*;
import java.sql.Timestamp;

@Entity
@Table(name="evaluate")
@Data
public class Evaluate {

    @Id
    @GeneratedValue(strategy= GenerationType.IDENTITY)
    private Integer evaluateId;

    @OneToOne
    @JoinColumn(name="driverId")
    private Driver driver;

    //评价信息
    private String evaluateInfo;

    private Timestamp createTime;

    //1:已删除
    private Integer del;

    @PrePersist
    public void onPersist() {
        createTime = new Timestamp(System.currentTimeMillis());
    }



}
