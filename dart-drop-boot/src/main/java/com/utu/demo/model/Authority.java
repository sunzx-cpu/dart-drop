package com.utu.demo.model;

import lombok.Data;

import javax.persistence.*;
import java.util.Date;

@Data
@Entity
@Table(name="authority")
public class Authority {

    @Id
    @GeneratedValue(strategy= GenerationType.IDENTITY)
    private Long id;

    private Long parentId;

    private String authName;

    private Integer authLevel;

    private String authSign;

    private String authTypeId;

    private Date createDate;

    private String memo;


}
