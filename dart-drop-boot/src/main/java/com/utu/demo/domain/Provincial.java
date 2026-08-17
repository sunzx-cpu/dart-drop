package com.utu.demo.domain;

import lombok.Data;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name="provincial")
@Data
public class Provincial {
    @Id
    private Integer pid;
    /**
     * 省份
     */
    private String province;
}
