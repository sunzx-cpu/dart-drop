package com.utu.demo.service;

import com.utu.demo.domain.Driver;
import com.utu.demo.domain.User;
import com.utu.demo.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    public void saveUser(User user){
        if(user.getRegisterTime()==null) {
            user.setRegisterTime(new Date());
        }
        user.setLastDate(new Date());
        userRepository.save(user);
    }

    public User getUserByPhone(String phone){
        return userRepository.findByUserPhone(phone);
    }


    public User findUserByUserId(Integer userId){
        return userRepository.findUserByUserId(userId);
    }

    public User updateUser(User user){
        return userRepository.save(user);
    }

    public int deleteByPhone(String phone){
        return userRepository.deleteByUserPhone(phone);
    }

}
