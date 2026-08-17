package com.utu.demo.domain;

import lombok.Data;

import javax.persistence.*;

@Entity
@Table(name="City")
@Data
public class City {
    @Id
    private Integer cid;
    /**
     * 城市
     */
    private String city;



    /**
     * 是否开通
     */
    private Boolean isOpen;

    /**
     * 是否推送
     */
    private Boolean isPush;


    @ManyToOne
    @JoinColumn(name="pid")
    private Provincial provincial;
}
