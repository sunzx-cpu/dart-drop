package com.utu.demo.service;

import com.utu.demo.domain.InterReqResData;
import com.utu.demo.repository.InterReqResDataRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class InterReqResDataService {

    @Autowired
    private InterReqResDataRepository interReqResDataRepository;

    public void saveData(String interName,String opt,String reqData,String resData){
        InterReqResData data=new InterReqResData(interName,opt,reqData,resData);
        interReqResDataRepository.save(data);
    }

}
