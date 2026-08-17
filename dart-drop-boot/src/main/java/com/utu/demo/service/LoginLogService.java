package com.utu.demo.service;

import com.utu.demo.domain.LoginLog;
import com.utu.demo.domain.User;
import com.utu.demo.repository.LoginLogRepository;
import com.utu.demo.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class LoginLogService {

    @Autowired
    private LoginLogRepository loginLogRepository;

    public void saveLoginLog(LoginLog loginLog){

        loginLogRepository.save(loginLog);

    }

}
