package com.utu.demo.domain;

import lombok.Data;

import javax.persistence.*;
import java.util.Date;


@Entity
@Table(name="inter_req_res_data")
@Data
public class InterReqResData {
    public InterReqResData() {
    }

    public InterReqResData(String interfacename, String opt, String reqdata, String resdata) {
        this.interfacename = interfacename;
        this.opt = opt;
        this.reqdata = reqdata;
        this.resdata = resdata;
        this.createdate = new Date();
    }

    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Integer id;

    private String interfacename;

    private String opt;

    private String reqdata;

    private String resdata;

    private Date createdate;

    private Date lastdate;




}
