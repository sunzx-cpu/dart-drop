package com.utu.demo.controller;

import com.utu.demo.domain.Administrator;
import com.utu.demo.repository.AdministratorRepository;
import com.utu.demo.repository.UserRepository;
import com.utu.demo.service.AdministratorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.ModelAndView;

import java.util.List;

/**
 * @author lmm
 * @description 数据统计前端控制器
 * @date 2019/5/15 15:03
 */
@RestController
public class DataStatisticsController {
    @Autowired
    private AdministratorRepository administratorRepository;

    @Autowired
    private AdministratorService administratorService;

    @Autowired
    private UserRepository userRepository;

    @RequestMapping("/statistics")
    public ModelAndView statistics (String name){
        //获取当前登陆账号
        Administrator account = administratorRepository.findByAdminName(name);
        List<String> citys = administratorService.getAccountCitys(account);

        //司机用户初始化
        //userRepository.

        return null;
    }
}
