package com.utu.demo.service;

import com.utu.demo.domain.AuthCodes;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;

@RunWith(SpringRunner.class)
@SpringBootTest
public class AuthCodeServiceTest {

    @Autowired
    private AuthCodeService authCodeService;


    @Test
    public void addAuthCode() {
        authCodeService.updateAuthCode(5,"212211");
        System.out.println(">>>>>>>>>>>>>>>>");
    }

    @Test
    public void getAuthCode() {
        AuthCodes authCode = authCodeService.getAuthCode("15267131783");
        System.out.println(authCode.toString());
    }
}