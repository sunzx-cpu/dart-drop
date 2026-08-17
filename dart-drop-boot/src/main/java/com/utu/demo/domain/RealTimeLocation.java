package com.utu.demo.domain;


import lombok.Data;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import java.util.Date;

@Entity
@Data
public class RealTimeLocation {

    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Integer id;

    /**
     * 实时经度
     */
    private String realTimeLongitude;

    /**
     * 实时纬度
     */
    private String realTimeLatitude;

    private String realTimeAddress;

    private String realTimeCity;

    private String realTimeCounty;

    private Integer userId;

    private Date createTime;

}
