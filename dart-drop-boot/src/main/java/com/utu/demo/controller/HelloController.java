package com.utu.demo.controller;


import com.utu.demo.domain.LoginLog;
import com.utu.demo.properties.AliyunSmsProperties;
import com.utu.demo.service.LoginLogService;
import com.utu.demo.service.UserService;
import com.utu.demo.util.JsonResult;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;


@Controller
public class HelloController {
    @Autowired
    private UserService userService;
    @Autowired
    private LoginLogService loginLogService;
    @Autowired
    private AliyunSmsProperties aliyunSmsProperties;

    private final static Logger logger = LoggerFactory.getLogger(HelloController.class);

    @GetMapping(value="/hello")
    public String say(String s) {
        System.out.println(">>>>>>>ssssssssssss");
        //logger.info("user={}",user.toString());
        //userService.saveUser(user);
        return s;
    }

    @RequestMapping(value="/hello1", method=RequestMethod.GET)
    public JsonResult say1() {
        return JsonResult.busy();
    }

    @PostMapping(value="/hello3")
    public String say3(LoginLog loginLog) {
        System.out.println(">>>>>>>ccccccc");
        logger.info("loginLog={}",loginLog.toString());
        loginLogService.saveLoginLog(loginLog);
        return "success3";
    }
    @RequestMapping(value="/test")
    public String test() {
        return "test";
    }

    @RequestMapping("/manage")
    public String getManage(){
        return "manage";
    }
    @RequestMapping("/detail")
    public String detail(){
        return "detail";
    }
    @RequestMapping("/detailMd")
    public String detailMd(){
        return "detailMd";
    }
//    @RequestMapping("/driver")
//    public String login(){
//        return "driver";
//    }
//    @RequestMapping("/index")
//    public String register(){
//        return "index";
//    }

    @RequestMapping("/upload")
    public String upload(){
        return "upload";
    }
//    @RequestMapping("/a")
//    public String fileRunDetail(){
//        return "a";
//    }
}
