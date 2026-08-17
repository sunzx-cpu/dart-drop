package com.utu.demo.model;

import lombok.Data;
import org.hibernate.annotations.DynamicUpdate;

import javax.persistence.*;
import java.math.BigInteger;
import java.util.Date;

@Data
@Entity
@Table(name="role")
@DynamicUpdate
public class Role {

    @Id
    @GeneratedValue(strategy= GenerationType.IDENTITY)
    private Long id;

    private String roleName;

    private Integer roleLevel;

    private String roleSign;

    private String memo;

    private Date createDate;

    private Date modifiedDate;


    public Role(String roleName, Integer roleLevel, String roleSign, String memo, Date createDate, Date modifiedDate) {
        this.roleName = roleName;
        this.roleLevel = roleLevel;
        this.roleSign = roleSign;
        this.memo = memo;
        this.createDate = createDate;
        this.modifiedDate = modifiedDate;

    }

    public Role() {
    }


}
