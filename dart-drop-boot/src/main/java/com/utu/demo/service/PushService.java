package com.utu.demo.service;

import com.utu.demo.domain.Push;
import com.utu.demo.repository.PushRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PushService {
    @Autowired
    private PushRepository pushRepository;

    public Push save(Push push){
        return pushRepository.save(push);
    }

    public List<Push> findPushByUserIdAndPushUserTypeAndPushTypeOrderByCreateTime(Integer userId,Integer pushUserType,Integer pushType){
        return pushRepository.findPushByUserIdAndPushUserTypeAndPushTypeOrderByCreateTime(userId,pushUserType,pushType);
    }

    public List<Push> findPushByUserIdAndPushUserType(Integer userId,Integer pushUserType){
        return pushRepository.findPushByUserIdAndPushUserType(userId,pushUserType);
    }

    public int deleteByUserId(Integer userId){
        return pushRepository.deleteByUserId(userId);
    }
}
