package com.utu.demo.model;

import lombok.Data;

import javax.persistence.Entity;
import java.util.Date;

/**
 * @author lmm
 * @description 角色复杂查询
 * @date 2019/1/25 14:16
 */

public class RoleVo extends Role{
    
    private Integer num;

    private String account;

    public Integer getNum() {
        return num;
    }

    public void setNum(Integer num) {
        this.num = num;
    }

    public String getAccount() {
        return account;
    }

    public void setAccount(String account) {
        this.account = account;
    }
}



