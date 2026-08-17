package com.utu.demo.service;

import com.utu.demo.domain.Driver;
import com.utu.demo.domain.Soldier;
import com.utu.demo.repository.SoldierRepository;
import com.utu.demo.util.OSSClientUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@Service
public class SoldierService {
    @Autowired
    private SoldierRepository soldierRepository;
    /**
     * 用户认证军人
     */
    @Transactional
    public Soldier saveSoldier(Soldier soldier) throws Exception {
        Integer count=0;
        for(MultipartFile multipartFile:soldier.getFile()){
            OSSClientUtil ossClientUtil=new OSSClientUtil();

            String path=ossClientUtil.uploadImages(multipartFile);

            if(count==0){
                soldier.setSoldierIdCardPositive(path);
            }
            if(count==1){
                soldier.setSoldierIdCardOther(path);
            }
            if(count==2){
                soldier.setIDPhoto(path);
            }
            count++;
        }
        Soldier s=soldierRepository.save(soldier);
        return s;
    }
    @Transactional
    public List<Soldier> findByUser_UserId(Integer userId){
        return soldierRepository.findByUser_UserId(userId);
    }

    @Transactional
    public List<Soldier> findAllBySoldierState(Integer soldierState){
        return soldierRepository.findAllBySoldierState(soldierState);
    }

    @Transactional
    public Page<Soldier> findAllBySoldierState(Pageable pageable,Integer soldierState){
        return soldierRepository.findAllBySoldierState(pageable,soldierState);
    }
}
