package com.utu.demo.controller;

import com.utu.demo.domain.*;
import com.utu.demo.repository.*;
import com.utu.demo.service.PushService;
import com.utu.demo.util.JsonResult;
import com.utu.demo.util.jpush.api.schedule.model.JpushClientUtil;
import org.apache.http.HttpRequest;
import org.apache.http.util.TextUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.ModelAndView;

import javax.servlet.http.HttpServletRequest;
import java.util.*;

@RestController
public class PushController {
    @Autowired
    private PushService pushService;
    private final static Logger logger = LoggerFactory.getLogger(PushController.class);
    @Autowired
    private UserRepository userRepository;
    @Autowired
    private AdministratorRepository administratorRepository;

    @Autowired
    private CityRepository cityRepository;

    @Autowired
    private ProvincialRepository provincialRepository;

    @Autowired
    private DriverRepository driverRepository;

    /**
     * 后台推送城市显示
     * @param name
     * @return
     */
    @ResponseBody
    @RequestMapping("/manage/push")
    public ModelAndView showCity(String name, String provinceName, HttpServletRequest httpRequest){

        Administrator adminInfo = (Administrator) httpRequest.getSession().getAttribute("adminInfo");
        Administrator administrator = administratorRepository.findByAdminName(name);
        ModelAndView modelAndView=new ModelAndView("push");
        List<Provincial> provincials=provincialRepository.findAll();
        List<City> cities=new ArrayList<>();
        Provincial provincial;
        if(!TextUtils.isEmpty(provinceName)){
            cities=cityRepository.findByProvincial_Province(provinceName);
            modelAndView.addObject("provinceName",provinceName);
            provincial=provincialRepository.findByProvince(provinceName).get(0);
            modelAndView.addObject("pid",provincial.getPid());
//            modelAndView.addObject("",);
        }else{
//            cities=cityRepository.findByProvincial_Province("浙江省");
//            modelAndView.addObject("pid",12);
            modelAndView.addObject("cities","");
            modelAndView.addObject("provincials","");
        }
        int count=0;
        for(City city:cities){
            if(city.getIsOpen()){
                count++;
            }
        }
        if(count==cities.size()){
            modelAndView.addObject("allSelect",true);
        }else{
            modelAndView.addObject("allSelect",false);
        }
        modelAndView.addObject("adminInfo",administrator);
        modelAndView.addObject("cities",cities);
        modelAndView.addObject("provincials",provincials);
//        modelAndView.addObject("admins", admins);
        modelAndView.addObject("adminInfo", adminInfo);
        return modelAndView;
    }

    /**
     * app提现申请
     * @param name
     * @return
     */
    @ResponseBody
    @RequestMapping("/push")
    public JsonResult showCitys(String name,String provinceName,HttpRequest httpRequest){

        List<Provincial> provincials=provincialRepository.findAll();
        List<City> cities=new ArrayList<>();
        if(!TextUtils.isEmpty(provinceName)){
            cities=cityRepository.findByProvincial_Province(provinceName);
            return JsonResult.result(cities);
        }else{
           return JsonResult.result();
        }
    }
    /**
     * 根据推送用户id、用户类型、推送类型获取推送列表
     * @param userId
     * @param pushType
     * @param pushUserType
     * @return JsonResult
     *
     */
    @GetMapping("/push/findPushByUserId")
    public JsonResult findPushByUserId(Integer userId,Integer pushType,Integer pushUserType){
        if(userId.equals(null)){
            return JsonResult.fail("用户ID不能为空");
        }
        if (pushType.equals(null)) {
            return JsonResult.fail("请求推送类型不能为空");
        }
        if (pushUserType.equals(null)) {
            return JsonResult.fail("用户类型不能为空");
        }
        try {
            List<Push> pushList=pushService.findPushByUserIdAndPushUserTypeAndPushTypeOrderByCreateTime(userId,pushType,pushUserType);
            return JsonResult.result(pushList);
        } catch (Exception e) {
            e.printStackTrace();
            logger.error("查询用户消息发生异常"+e);
            return JsonResult.fail("请求用户消息失败");
        }
    }

    /**
     * 修改推送信息为已读
     * @param userId
     * @param pushType
     * @param pushUserType
     * @return
     */
    @GetMapping("/push/updatePushStatus")
    public JsonResult updatePushStatus(Integer userId,Integer pushType,Integer pushUserType){
        if(userId.equals(null)){
            return JsonResult.fail("用户ID不能为空");
        }
        if (pushType.equals(null)) {
            return JsonResult.fail("请求推送类型不能为空");
        }
        if (pushUserType.equals(null)) {
            return JsonResult.fail("用户类型不能为空");
        }
        try {
            List<Push> pushList=pushService.findPushByUserIdAndPushUserTypeAndPushTypeOrderByCreateTime(userId,pushType,pushUserType);
            if (pushList.size()>0){
                for (Push push:pushList){
                    push.setPushStatus(1);
                    pushService.save(push);
                }
            }
            return JsonResult.result("修改推送信息状态成功");
        } catch (Exception e) {
            e.printStackTrace();
            logger.error("查询用户消息发生异常"+e);
            return JsonResult.fail("修改用户消息失败");
        }
    }

    /**
     * 判断用户是否有新的推送
     * @param userId
     * @param pushUserType
     * @return
     */
    @GetMapping("/push/isNewPush")
    public JsonResult isNewPush(Integer userId,Integer pushUserType){
        if(userId.equals(null)){
            return JsonResult.fail("用户ID不能为空");
        }
        if (pushUserType.equals(null)) {
            return JsonResult.fail("用户类型不能为空");
        }
        List<Push> pushList=pushService.findPushByUserIdAndPushUserType(userId,pushUserType);
        Integer isRead=0;
        if(pushList.size()>0){
            for (Push push:pushList){
                if(push.getPushStatus()==1){
                    isRead=1;
                    break;
                }
            }
        }
        return JsonResult.result(isRead);
    }

    /**
     * 后台根据城市推送给所有司机
     * @param pushContent
     * @return
     */
    @RequestMapping("/push/pushContentToDrivers")
    public JsonResult pushAllDriver(String pushContent){
        Boolean isDriver=true;
        List<User> userList=userRepository.findByIsDriver(isDriver);
        if(userList.size()>0){
            for(User user:userList){
                try {
                    if(user.getRegistrationId()==null){
                        continue;
                    }
                    JpushClientUtil.sendToRegistrationId(user.getRegistrationId(), pushContent, "通知", "通知", "1");
                    Push push=new Push();
                    push.setUserId(user.getUserId());
                    push.setPushContent(pushContent);
                    push.setCreateTime(new Date());
                    push.setPushUserType(1);
                    push.setPushType(0);
                    push.setPushStatus(0);
                    pushService.save(push);

                } catch (Exception e) {
                    e.printStackTrace();
                    logger.error("设备号为"+user.getRegistrationId()+"推送失败"+e);
                }
            }
        }
        return JsonResult.result("推送成功");
    }
    /**
     * 后台推送给所有司机
     * @param pushContent
     * @return
     */
    @RequestMapping("/push/pushContentToCityDrivers")
    public JsonResult pushContentToCityDrivers(String pushContent,String driverCity){
        Boolean isDriver=true;
        List<User> userList=userRepository.findByIsDriver(isDriver);
        if(userList.size()>0){
            for(User user:userList){
                Driver driver=driverRepository.findByUser_UserId(user.getUserId()).get(0);

                try {
                    if(user.getRegistrationId()==null){
                        continue;
                    }
                    if(driverCity.equals(driver.getCity())){
                        JpushClientUtil.sendToRegistrationId(user.getRegistrationId(), pushContent, "通知", "通知", "1");
                        Push push=new Push();
                        push.setUserId(user.getUserId());
                        push.setPushContent(pushContent);
                        push.setCreateTime(new Date());
                        push.setPushUserType(1);
                        push.setPushType(0);
                        push.setPushStatus(0);
                        pushService.save(push);
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                    logger.error("设备号为"+user.getRegistrationId()+"推送失败"+e);
                }
            }
        }
        return JsonResult.result("推送成功");
    }

    /**
     * 后台推送给所有用户
     * @param pushContent
     * @return
     */
    @RequestMapping("/push/pushContentToUsers")
    public JsonResult pushAllUser(String pushContent){
        List<User> userList=userRepository.findAll();
        if(userList.size()>0){
            for(User user:userList){
                try {
                    if(user.getRegistrationId()==null){
                        continue;
                    }
                    JpushClientUtil.sendToRegistrationId(user.getRegistrationId(), pushContent, "通知", "通知", "1");
                    Push push=new Push();
                    push.setUserId(user.getUserId());
                    push.setPushContent(pushContent);
                    push.setCreateTime(new Date());
                    push.setPushUserType(0);
                    push.setPushType(0);
                    push.setPushStatus(0);
                    pushService.save(push);

                } catch (Exception e) {
                    e.printStackTrace();
                    logger.error("设备号为"+user.getRegistrationId()+"推送失败"+e);
                }
            }
        }
        return JsonResult.result("推送成功");
    }
}
