package com.utu.demo.domain;


import lombok.Data;

import javax.persistence.*;

@Entity
@Table(name="manage_data")
@Data
public class ManageData {

    @GeneratedValue(strategy=GenerationType.IDENTITY)
    @Id
    private Integer Id;

    private Integer data1;

    private Integer data2;

    private Integer data3;

    private Integer data4;

    private Integer data5;

    private Integer data6;

    private Integer data7;

    private Integer data8;

    private Integer data9;

    private Integer data10;


}
