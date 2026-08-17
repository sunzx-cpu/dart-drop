package com.utu.demo.controller;

import com.utu.demo.domain.*;
import com.utu.demo.repository.AdministratorRepository;
import com.utu.demo.repository.DriverRepository;
import com.utu.demo.repository.VipUserRepository;
import com.utu.demo.service.PushService;
import com.utu.demo.service.UserService;
import com.utu.demo.service.VipUserService;
import com.utu.demo.util.JsonResult;
import com.utu.demo.util.OSSClientUtil;
import com.utu.demo.util.jpush.api.schedule.model.JpushClientUtil;
import org.apache.http.HttpRequest;
import org.apache.http.util.TextUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.ModelAndView;

import java.util.*;

@RestController
public class VipUserController {
    @Autowired
    private VipUserService vipUserService;
    @Autowired
    private VipUserRepository vipUserRepository;
    @Autowired
    private UserService userService;
    @Autowired
    private AdministratorRepository administratorRepository;
    @Autowired
    private PushService pushService;
    @Autowired
    private DriverRepository driverRepository;
    private final static Logger logger = LoggerFactory.getLogger(VipUserService.class);
    /**
     * 保存vip用户认证信息
     * @param
     * @return
     */
    @Transactional
    @RequestMapping("/vip/saveVipUser")
    public JsonResult saveVipUser(VipUser vipUser,Integer userId){
        if(vipUser.getFile()==null||vipUser.getFile().size()<3){
           return JsonResult.fail("请上传完整的图片信息");
        }
        User user=userService.findUserByUserId(userId);

//        if(user==null){
//           return JsonResult.fail("没有此用户");
//        }
        List<VipUser> isVipUser=vipUserService.findByUser_UserId(userId);
        int count=0;
        int newCount=0;
        if(isVipUser.size()>0){
            for(VipUser isVip:isVipUser){
                if(isVip.getVipState()==0){
                    count++;
                }
                if(isVip.getVipState()==1){
                    newCount++;
                }

            }
            if(count>=1){
                return JsonResult.fail("您的合作商认证正在进行中...");
            }
            if(newCount>=1){
                return JsonResult.fail("您已经是合作商");
            }
        }

        VipUser newVipUser;
        try {
            vipUser.setCreateDate(new Date());
            vipUser.setVipState(0);
            User vipsUser=new User();
            vipsUser.setUserId(userId);
            vipUser.setUser(vipsUser);
            newVipUser=vipUserService.saveVipUser(vipUser);
        }catch (Exception e){
            logger.error("认证异常"+e);
            return JsonResult.fail("系统繁忙，请稍后再试");
        }
        Map<String,Object> map= new HashMap<>();
        try{
            JpushClientUtil.sendToRegistrationId(user.getRegistrationId(), "合作商认证提交成功！", "通知", "通知", "1");
            Push push=new Push();
            push.setUserId(user.getUserId());
            push.setPushContent("合作商认证提交成功");
            push.setCreateTime(new Date());
            push.setPushUserType(0);
            push.setPushType(0);
            push.setPushStatus(0);
            if(isVipUser.size()>0){
                for(VipUser vipUser1:isVipUser){
                    if(vipUser1.getVipState()==2){
                        vipUserRepository.deleteById(vipUser1.getVipUserId());
                    }
                }
            }
            pushService.save(push);
            map.put("pushUserType",0);

        }catch (Exception e){
            logger.error("推送异常"+e);
           return JsonResult.fail("推送异常，请稍后再试");
        }
        return JsonResult.result(map);
    }

    /**
     * 获取vip用户信息
     */
    @RequestMapping("/vip")
    public ModelAndView findAllDriver(@RequestParam(value = "pageNumber", required = false)String pageNumber, @RequestParam(value = "vipState", required = false) String vipState,
                                      String name,HttpRequest httpRequest){
        logger.info("name={}",name);
        Administrator administrator = administratorRepository.findByAdminName(name);
        Integer size=40;
        Integer pageNum;
        if(pageNumber==null){
            pageNum=0;

        }else{
            pageNum=Integer.parseInt(pageNumber);
        }

        ModelAndView modelAndView=new ModelAndView("vip");
        modelAndView.addObject("adminInfo",administrator);
        Sort sort = new Sort(Sort.Direction.DESC,"createDate"); //创建时间降序排序
        Pageable pageable = PageRequest.of(pageNum,size,sort);
        Page<VipUser> vipUsers;
        try {
            if(vipState!=null){
                Integer pvipState=Integer.parseInt(vipState);
                List<VipUser> allVipUser=vipUserService.findAllByVipState(pvipState);
                vipUsers=vipUserService.findAllVipUserByDriverState(pageable,pvipState);
                modelAndView.addObject("vipUsers",vipUsers);
                modelAndView.addObject("vipState",vipState);
                int count=allVipUser.size()/size;
                if(allVipUser.size()%size>0){
                    count++;
                }
                modelAndView.addObject("count","共"+count+"页");
                //当前页
                modelAndView.addObject("page",pageable.getPageNumber()+1);
                List<Integer>pageNums=new ArrayList<>();
                for(int i=1;i<=count;i++){
                    pageNums.add(i);
                }
                modelAndView.addObject("pageNums",pageNums);
            }else{
                List<VipUser> vipUserList=vipUserService.findAllVipUserList();
                vipUsers=vipUserService.findAllVipUser(pageable);
                modelAndView.addObject("vipUsers",vipUsers);
                int count=vipUserList.size()/size;
                if(vipUserList.size()%size>0){
                    count++;
                }
                modelAndView.addObject("count","共"+count+"页");
                //当前页
                modelAndView.addObject("page",pageable.getPageNumber()+1);
                List<Integer>pageNums=new ArrayList<>();
                for(int i=1;i<=count;i++){
                    pageNums.add(i);
                }
                modelAndView.addObject("pageNums",pageNums);
            }
        }catch (Exception e){
            logger.error("查询异常"+e);
            return modelAndView;
        }
        return modelAndView;
    }

    /**
     * 认证vip/驳回vip
     */
    @RequestMapping("/vip/updateVipState")
    public JsonResult updateDriverState(Integer vipState,Integer vipUserId){
        VipUser vipUser;
        VipUser newVipUser;
        try {
            vipUser=vipUserService.findByVipUserId(vipUserId);
            vipUser.setVipState(vipState);
            newVipUser=vipUserService.save(vipUser);
            if(vipState==1){
                User user=userService.findUserByUserId(vipUser.getUser().getUserId());
                user.setIsVip(true);
                userService.saveUser(user);
            }else{
                User user=userService.findUserByUserId(vipUser.getUser().getUserId());
                user.setIsVip(false);
                userService.saveUser(user);
            }
            try{
                if(vipState==1){
                    JpushClientUtil.sendToRegistrationId(vipUser.getUser().getRegistrationId(), "vip认证成功！", "通知", "通知", "1");
                    Push push=new Push();
                    push.setUserId(vipUser.getUser().getUserId());
                    push.setPushContent("vip认证成功");
                    push.setCreateTime(new Date());
                    push.setPushUserType(0);
                    push.setPushType(0);
                    push.setPushStatus(0);
                    pushService.save(push);
                }else if(vipState==2){
                    JpushClientUtil.sendToRegistrationId(vipUser.getUser().getRegistrationId(), "您的vip认证请求被驳回！", "通知", "通知", "1");
                    Push push=new Push();
                    push.setUserId(vipUser.getUser().getUserId());
                    push.setPushContent("您的vip认证请求被驳回");
                    push.setPushUserType(0);
                    push.setPushType(0);
                    push.setPushStatus(0);
                    push.setCreateTime(new Date());
                    pushService.save(push);
                }

            }catch (Exception e){
                logger.error("推送失败"+e);
            }
        }catch (Exception e){
            logger.error("认证异常"+e);
            return JsonResult.fail("系统繁忙，请稍后再试");
        }
        return  JsonResult.result(newVipUser);
    }

    /**
     * 修改用户信息
     * @param user
     * @return
     */
    @RequestMapping("/user/updateUser")
    public JsonResult updateUser(User user){
        User newUser=userService.findUserByUserId(user.getUserId());
        User updateUser;
        Integer driverState=1;
        List<Driver> driverList=driverRepository.findByDriverStateAndUser_UserId(driverState,user.getUserId());
        if(driverList.size()>0){
            Driver driver=driverList.get(0);
            if(driver.getIsFiveHundred()!=null&&driver.getIsFiveHundred()){
                newUser.setIsFiveHundred(true);
            }else{
                newUser.setIsFiveHundred(false);
            }
        }
        if(user.getFile()!=null){
            MultipartFile file= user.getFile();
            OSSClientUtil ossClientUtil=new OSSClientUtil();
            String path;
            try {
                path=ossClientUtil.uploadImages(file);
                newUser.setUserPortrait(path);
                updateUser=userService.updateUser(newUser);
            }catch (Exception e){
                logger.error("上传头像失败"+e);
                return JsonResult.fail("系统繁忙，请稍后再试");
            }
            return JsonResult.result(updateUser);
        }
        if(!TextUtils.isEmpty(user.getNickName())){
            try {
                newUser.setNickName(user.getNickName());
                updateUser=userService.updateUser(newUser);
            }catch (Exception e){
                logger.error("修改昵称失败"+e);
                return JsonResult.fail("系统繁忙，请稍后再试");
            }
            return JsonResult.result(updateUser);
        }
        if(user.getSex()!=null){
            try {
                newUser.setSex(user.getSex());
                updateUser=userService.updateUser(newUser);
            }catch (Exception e){
                logger.error("修改性别失败"+e);
                return JsonResult.fail("系统繁忙，请稍后再试");
            }
            return JsonResult.result(updateUser);
        }
        return JsonResult.fail("没有可修改的信息");
    }


    /**
     * 根据id获取司机信息
     * 参数是page  size
     */
    @RequestMapping("/vip/findVipById")
    public VipUser findAllDriver(String vipUserId){
        Integer id=Integer.parseInt(vipUserId);
        VipUser vipUser;
        try {
            vipUser=vipUserService.findByVipUserId(id);
        }catch (Exception e){
            logger.error("查询异常"+e);
            return null;
        }

        return vipUser;
    }

}
