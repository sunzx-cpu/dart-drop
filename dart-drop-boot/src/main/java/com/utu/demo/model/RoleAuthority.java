package com.utu.demo.model;

import lombok.Data;

import javax.persistence.*;

@Data
@Entity
@Table(name="role_authority")
public class RoleAuthority {

    @Id
    @GeneratedValue(strategy= GenerationType.IDENTITY)
    private Long id;

    private Long roleId;

    private Long authId;

}
