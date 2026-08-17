package com.utu.demo.service;

import com.utu.demo.domain.Driver;
import com.utu.demo.repository.DriverRepository;
import com.utu.demo.repository.UserRepository;
import com.utu.demo.util.OSSClientUtil;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@Service
public class DriverService {
    @Autowired
    private DriverRepository driverRepository;
    @Autowired
    private UserRepository userRepository;
    private final static Logger logger = LoggerFactory.getLogger(DriverService.class);
    /**
     * 用户认证司机
     */
    @Transactional
    public Driver saveDriver(Driver driver) throws Exception {
        Integer count=0;
        for(MultipartFile multipartFile:driver.getFile()){
            OSSClientUtil ossClientUtil=new OSSClientUtil();

            String path=ossClientUtil.uploadImages(multipartFile);

            if(count==0){
                    driver.setIdCardPicture(path);
                }
                if(count==1){
                    driver.setHandIdCardPicture(path);
                }
                if(count==2){
                    driver.setDriverLicense(path);
                }
                if(count==3){
                    driver.setVehicleLicense(path);
                }
                if(count==4){
                    driver.setCarPicture(path);
                }
            count++;
        }
        Driver d=driverRepository.save(driver);
        return d;
    }

    /**
     *  获取所有司机(包括待审核和驳回)分页
     */
    public Page<Driver> findUserAndDriver(Pageable pageable){

       return driverRepository.findAll(pageable);
    }

    /**
     *  分类获取所有司机分页
     */
    public Page<Driver> findAllByDriverStateAndCityAndDriverNameAndUser_UserPhone(Pageable pageable,Integer driverState,String driverCity,String driverName,String driverTel){

        return driverRepository.findAllByDriverStateAndCityAndDriverNameAndUser_UserPhone(pageable,driverState,driverCity,driverName,driverTel);
    }


    public Page<Driver> findAllByCityAndDriverNameAndUser_UserPhone(Pageable pageable,String driverCity,String driverName,String driverTel){

        return driverRepository.findAllByCityAndDriverNameAndUser_UserPhone(pageable,driverCity,driverName,driverTel);
    }



    /**
     * 根据driverId获取司机信息
     */
    public Driver findByDriverId(Integer driverId){
        return driverRepository.findByDriverId(driverId);
    }

    /**
     * 保存用户(不上传图片)
     * @param driver
     * @return
     */
    public Driver save(Driver driver){
        return driverRepository.save(driver);
    }

    public List<Driver> findAllByDriverStateAndCityAndDriverNameAndUser_UserPhone(Integer driverState,String driverCity,String driverName,String driverTel){
        return driverRepository.findAllByDriverStateAndCityAndDriverNameAndUser_UserPhone(driverState,driverCity,driverName,driverTel);
    }
    public List<Driver> findAllDriverList(){
        return driverRepository.findAll();
    }

    public List<Driver> findByUser_UserId(Integer userId){
        return driverRepository.findByUser_UserId(userId);
    }
    @Transactional
    public void deleteByDriverId(Integer driverId){
        driverRepository.deleteByDriverId(driverId);
    }

    public List<Driver> findAllByCityAndDriverNameAndUser_UserPhone(String driverCity,String driverName,String driverTel){
        return driverRepository.findAllByCityAndDriverNameAndUser_UserPhone(driverCity,driverName,driverTel);
    }

    public Page<Driver> findAll(Specification<Driver> driverTempSpecification, Pageable pageable){
        return driverRepository.findAll(driverTempSpecification,pageable);
    }

}
