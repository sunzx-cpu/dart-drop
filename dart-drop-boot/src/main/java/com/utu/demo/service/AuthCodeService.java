package com.utu.demo.service;

import com.utu.demo.domain.AuthCodes;
import com.utu.demo.repository.AuthCodeRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.Random;

@Service
public class AuthCodeService {

    @Autowired
    private AuthCodeRepository authCodeRepository;

    private final static Logger logger = LoggerFactory.getLogger(AuthCodeService.class);


    public void addAuthCode(String phone,String acode){


            AuthCodes authCode = new AuthCodes();

            authCode.setPhoneNum(phone);
            authCode.setCreateDate(new Date());
            authCode.setLastDate(new Date());
            authCode.setAuthCode(acode);

            authCodeRepository.save(authCode);
    }

    public void updateAuthCode(Integer id,String acode){

        authCodeRepository.updateAuthCodeById(id,acode);

    }

    public AuthCodes getAuthCode(String phone){

        AuthCodes authCode =authCodeRepository.findAuthCodeByPhone(phone);
        logger.info("authCode={}",authCode);
        return authCode;
    }


}
