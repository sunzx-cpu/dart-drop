package com.utu.demo.controller;

import com.utu.demo.domain.AuthCodes;
import com.utu.demo.domain.Driver;
import com.utu.demo.domain.Invitation;
import com.utu.demo.domain.User;
import com.utu.demo.repository.DriverRepository;
import com.utu.demo.repository.InvitationRepository;
import com.utu.demo.repository.UserRepository;
import com.utu.demo.service.AuthCodeService;
import com.utu.demo.service.PushService;
import com.utu.demo.service.UserService;
import com.utu.demo.util.*;
import org.apache.commons.collections.CollectionUtils;
import org.apache.http.util.TextUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.math.BigDecimal;
import java.util.Collections;
import java.util.List;
import java.util.Map;

@RestController
public class LoginController {

    @Autowired
    private AuthCodeService authCodeService;
    @Autowired
    private UserService userService;
    @Autowired
    private UserRepository userRepository;
    @Autowired
    private DriverRepository driverRepository;
    @Autowired
    private PushService pushService;
    @Autowired
    private InvitationRepository invitationRepository;
    @Value("${version}")
    private String version;

    private final static Logger logger = LoggerFactory.getLogger(LoginController.class);
    /**
     * 正常为登陆，若用户第一次登陆则为注册
     *
     * @param
     * @return
     */
    @PostMapping("/user/login")
    public JsonResult userLogin(@RequestBody Map<String,Object> params) throws Exception {
        String phone = (String)params.get("phone");
        String authCode = (String)params.get("authCode");
        String userId = (String) params.get("userId");
        String registrationId = (String) params.get("registrationId");
        logger.info("phone={}",phone);
        logger.info("authCode={}",authCode);
        logger.info("userId={}",userId);
        if (userId!=null){
            User user = userRepository.findByUserId(Integer.parseInt(userId));
            if (user!=null){
                user.setRegistrationId(registrationId);
                userService.saveUser(user);
                Boolean isDriver=user.getIsDriver();
                Integer driverState=1;
                if(isDriver==true){
                    Integer newUserId=Integer.parseInt(userId);
                    Driver driver=driverRepository.findByDriverStateAndUser_UserId(driverState,newUserId).get(0);
                    if(driver.getIsFiveHundred()!=null&&driver.getIsFiveHundred()){
                        user.setIsFiveHundred(true);
                    }else{
                        user.setIsFiveHundred(false);
                    }

                }
//                    String driverType="专车司机";
//                    List<Driver> drivers= driverRepository.findByUser_UserId(user.getUserId());
//                    for(Driver driver:drivers){
//                        String carType=driver.getCarType();
//                        if(carType.equals("1")){
//                            user.setDriverType(driverType);
//                        }else{
//                            driverType="货车司机";
//                            user.setDriverType(driverType);
//                        }
//                    }
//                }


                return JsonResult.result("登录成功",user);
            }else {
                return JsonResult.fail("用户Id不存在");
            }
        }else {
            boolean b = PhoneRegex.isPhone(phone);
            if(authCode.length()!=6){
                return JsonResult.fail("请输入正确的验证码");
            }
            //根据手机查询验证码
            AuthCodes authCodes = authCodeService.getAuthCode(phone);

            if (authCodes==null){
                return JsonResult.fail("请输入正确的验证码");
            }
            if(!b){
                return JsonResult.fail("请输入正确的手机号码");
            }else{
                //验证码校验
                if (!authCode.equals(authCodes.getAuthCode())){
                    return JsonResult.fail("请输入正确的验证码");
                }
            }
            logger.info("authCode={}",authCodes.getAuthCode());
            //判断用户是否已注册
            User u = userService.getUserByPhone(phone);
            if (u == null){
                User user = new User();
                user.setUserPhone(phone);
                user.setIsDriver(false);
                user.setIsVip(false);
                user.setReceiveCount(0);
                //默认昵称为手机号码，保存不隐藏处理，返回隐藏处理
                user.setNickName(phone.replaceAll("(\\d{3})\\d{4}(\\d{4})", "$1****$2"));
                user.setBalance(new BigDecimal(0.00));
                user.setIsFrist(true);
                Byte sex = 0;
                user.setSex(sex);
                user.setUserVersion(0);
                user.setRegistrationId(registrationId);
                user.setIsInviteCode(false);
                userService.saveUser(user);
                User user1 = userRepository.findByUserPhone(phone);
                user1.setInviteCode(user1.getUserId()+888+"");
                user1.setNickName(phone.replaceAll("(\\d{3})\\d{4}(\\d{4})", "$1****$2"));
                user.setIsFiveHundred(false);
                //String content="http://192.168.0.105:8080/invitation.html?userId="+user1.getUserId();
                String content="http://biaodi.zecna.com/invitation.html?userId="+user1.getUserId();
                String imgPath=user1.getUserId()+".png";
                QRCodeUtil qrCodeUtil=new QRCodeUtil();
                String path=qrCodeUtil.encoderQRCode(content,imgPath,"png",7);
                System.out.println(path);
                user1.setQRcode(path);
                userRepository.save(user1);
                return JsonResult.result("注册并登录成功",user);
            }else {
                if(u.getUserPhone().equals(u.getNickName())){
                    u.setNickName(phone.replaceAll("(\\d{3})\\d{4}(\\d{4})", "$1****$2"));
                }
                u.setRegistrationId(registrationId);
                userService.saveUser(u);
                Boolean isDriver=u.getIsDriver();
                if(isDriver==true){
                    List<Driver> drivers= driverRepository.findByUser_UserId(u.getUserId());
                    for(Driver driver:drivers){
                        if(driver.getDriverState()==1){
                            u.setDriverType(driver.getCarType());
                            break;
                        }
                    }
                }
                Integer driverState=1;
                List<Driver> driverList=driverRepository.findByDriverStateAndUser_UserId(driverState,u.getUserId());
                if(driverList.size()>0){
                    Driver driver=driverList.get(0);
                    if(driver.getIsFiveHundred()!=null&&driver.getIsFiveHundred()){
                        u.setIsFiveHundred(true);
                    }else{
                        u.setIsFiveHundred(false);
                    }
                }

                return JsonResult.result("登录成功",u);
            }
        }


    }

    /**
     * 注销用户
     *
     * @param
     * @return
     */
    @PostMapping("/user/logoff")
    @Transactional(rollbackFor = Exception.class)
    public JsonResult userLogoff(@RequestParam("phone") String phone) throws Exception {
        if(StringUtil.isEmpty(phone)){
            return JsonResult.fail("注销用户失败，缺少必要参数");
        }
        User user = userService.getUserByPhone(phone);
        if(user != null){
            int result = userService.deleteByPhone(phone);
            if(result == 1){
                result = driverRepository.deleteByUser(user);
                if(result == 1){
                    pushService.deleteByUserId(user.getUserId());
                    return  JsonResult.result("注销用户成功",null);
                }
            }
            return JsonResult.fail("注销用户失败");
        }
        return JsonResult.result("当前用户不存在",null);
    }

    @PostMapping("/uploadImage")
    public JsonResult uploadImage(@RequestBody MultipartFile file) throws Exception {

        OSSClientUtil ossClientUtil = new OSSClientUtil();
        String imageUrl = ossClientUtil.uploadImages(file);

        return JsonResult.success(imageUrl);
    }


    @GetMapping("/getVerstion")
    public JsonResult getVersion(){
        return JsonResult.result(version);
    }

    /**
     * 验证码注册
     *
     * @param
     * @return
     */
    @RequestMapping("/QRCode/login")
    public String qRCodeLogin(@RequestParam("phone") String phone, @RequestParam("authCode") String authCode, @RequestParam("userId") String userId) throws Exception {
        //去除以下代码，查询全表数据耗时时间太长，造成超时
//        List<User> userList = userRepository.findAll();
//        for (User user : userList) {
//            if (user.getUserPhone().equals(phone)) {
//                return "该手机号已经注册";
//            }
//        }

        //判断用户是否已注册
        List<User> userList = userRepository.getUserListByPhone(phone);
        if (CollectionUtils.isNotEmpty(userList)) {
            return "该手机号已经注册";
        }
        boolean b = PhoneRegex.isPhone(phone);
        //根据手机查询验证码
        AuthCodes authCodes = authCodeService.getAuthCode(phone);

        if (!b) {
            return "请输入正确的手机号码";
        } else {
            if (authCodes == null) {
                return "请输入正确的验证码";
            }
            if (authCode.length() != 6) {
                return "请输入正确的验证码";
            }
            //验证码校验
            if (!authCode.equals(authCodes.getAuthCode())) {
                return "请输入正确的验证码";
            }
        }
        logger.info("authCode={}", authCodes.getAuthCode());

        User user = new User();
        user.setUserPhone(phone);
        user.setIsDriver(false);
        user.setIsVip(false);
        user.setReceiveCount(0);
        //默认昵称为手机号码，保存不隐藏处理，返回隐藏处理
        user.setNickName(phone.replaceAll("(\\d{3})\\d{4}(\\d{4})", "$1****$2"));
        user.setBalance(new BigDecimal(0.00));
        user.setIsFrist(true);
        Byte sex = 0;
        user.setSex(sex);
        user.setUserVersion(0);
        user.setIsInviteCode(false);
        user.setIsInvited(1);
        userService.saveUser(user);
        User user1 = userRepository.findByUserPhone(phone);
        user1.setInviteCode(user1.getUserId() + 888 + "");

        user1.setNickName(phone.replaceAll("(\\d{3})\\d{4}(\\d{4})", "$1****$2"));
        user.setIsFiveHundred(false);
//                String content="http://192.168.0.105:8080/invitation.html?userId="+user1.getUserId();
        String content = "http://biaodi.zecna.com/invitation.html?userId=" + user1.getUserId();
        String imgPath = user1.getUserId() + ".png";
        QRCodeUtil qrCodeUtil = new QRCodeUtil();
        String path = qrCodeUtil.encoderQRCode(content, imgPath, "png", 7);
        System.out.println(path);
        user1.setQRcode(path);
        Invitation invitation = new Invitation();
        if (userId == null && userId.equals("")) {
            return "用户id错误";
        } else {
            invitation.setUserId(Integer.parseInt(userId));
        }
        invitation.setInvitationUserId(user1.getUserId());
        invitation.setIsFinish(false);
        invitationRepository.save(invitation);
        userRepository.save(user1);
        return "注册成功";

    }




}
