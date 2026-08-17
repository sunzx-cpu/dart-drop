package com.utu.demo.service;

import com.utu.demo.domain.Driver;
import com.utu.demo.domain.VipUser;
import com.utu.demo.repository.VipUserRepository;
import com.utu.demo.util.OSSClientUtil;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@Service
public class VipUserService {
    @Autowired
    private VipUserRepository vipUserRepository;
    private final static Logger logger = LoggerFactory.getLogger(VipUserService.class);

    @Transactional
    public VipUser saveVipUser(VipUser vipUser) throws Exception{
        Integer count=0;
        for(MultipartFile multipartFile:vipUser.getFile()) {
            OSSClientUtil ossClientUtil = new OSSClientUtil();
            String path=ossClientUtil.uploadImages(multipartFile);
            if(count==0){
                vipUser.setBusinessLicense(path);
            }
            if(count==1){
                vipUser.setIdCardFront(path);
            }
            if(count==2){
                vipUser.setIdCardBack(path);
            }
            count++;
        }
        VipUser v=vipUserRepository.save(vipUser);
        return v;
    }

    /**
     *  获取所有vip(包括待审核和驳回)分页
     */
    public Page<VipUser> findAllVipUser(Pageable pageable){
        return vipUserRepository.findAll(pageable);
    }

    /**
     *  获取所有vip(包括待审核和驳回)分页
     */
    public Page<VipUser> findAllVipUserByDriverState(Pageable pageable,Integer vipState){

        return vipUserRepository.findAllByVipState(pageable,vipState);
    }
    /**
     * 根据vipId获取司机信息
     */
    public VipUser findByVipUserId(Integer vipUserId){
        return vipUserRepository.findByVipUserId(vipUserId);
    }

    /**
     * 根据userId获取司机信息
     */
    public List<VipUser> findByUser_UserId(Integer userId){
        return vipUserRepository.findByUser_UserId(userId);
    }

    /**
     * 保存用户(不上传图片)
     * @param vipUser
     * @return
     */
    public VipUser save(VipUser vipUser){
        return vipUserRepository.save(vipUser);
    }

    public List<VipUser> findAllByVipState(Integer driverState){
        return vipUserRepository.findAllByVipState(driverState);
    }

    public List<VipUser> findAllVipUserList(){
        return vipUserRepository.findAll();
    }

}
