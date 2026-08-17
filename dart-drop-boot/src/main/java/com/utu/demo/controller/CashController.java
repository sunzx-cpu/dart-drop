package com.utu.demo.controller;

import com.utu.demo.domain.*;
import com.utu.demo.repository.AdministratorRepository;
import com.utu.demo.repository.CashRepository;
import com.utu.demo.repository.DriverRepository;
import com.utu.demo.service.CashService;
import com.utu.demo.service.PushService;
import com.utu.demo.service.UserService;
import com.utu.demo.util.JsonResult;
import com.utu.demo.util.jpush.api.schedule.model.JpushClientUtil;
import org.apache.http.HttpRequest;
import org.apache.http.util.TextUtils;
import org.attoparser.util.TextUtil;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.ModelAndView;

import java.math.BigDecimal;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Map;

@RestController
public class CashController {
    @Autowired
    private CashService cashService;
    @Autowired
    private UserService userService;
    @Autowired
    private PushService pushService;
    @Autowired
    private DriverRepository driverRepository;
    @Autowired
    private CashRepository cashRepository;
    @Autowired
    private AdministratorRepository administratorRepository;
    private final static Logger logger = LoggerFactory.getLogger(CashController.class);

    /**
     * app提现申请
     * @param cash
     * @return
     */
    @RequestMapping("/cash/saveCash")
    public JsonResult saveCash(Cash cash, Integer userId){
        User user;
        try {
            user=userService.findUserByUserId(userId);
        }catch (Exception e){
            logger.error("查询用户异常"+e);
            return JsonResult.fail("系统繁忙，请稍后再试");
        }
        if(cash.getValue().compareTo(new BigDecimal(10))<0){
            return JsonResult.fail("提现金额不能小于10元，无法提现");
        }
        if(user.getBalance().compareTo(cash.getValue())<0){
            return JsonResult.fail("提现金额大于用户余额，无法提现");
        }
        User newUser;
        try {
            User tempUser=new User();
            tempUser.setUserId(userId);
            cash.setUser(tempUser);
            cash.setCashState(0);
            cashService.saveCash(cash);
            newUser=userService.findUserByUserId(userId);
            Integer driverState=1;
            List<Driver> driverList=driverRepository.findByDriverStateAndUser_UserId(driverState,userId);
            if(driverList.size()>0){
                Driver driver=driverList.get(0);
                if(driver.getIsFiveHundred()!=null&&driver.getIsFiveHundred()){
                    newUser.setIsFiveHundred(true);
                }else{
                    newUser.setIsFiveHundred(false);
                }
            }

            try{
                JpushClientUtil.sendToRegistrationId(user.getRegistrationId(), "申请提现成功！", "通知", "通知", "1");
                Push push=new Push();
                push.setUserId(user.getUserId());
                push.setPushContent("申请提现成功");
                push.setCreateTime(new Date());
                push.setPushUserType(1);
                push.setPushStatus(0);
                push.setPushType(0);
                pushService.save(push);
            }catch (Exception e){
            logger.error("推送失败"+e);
            }
        }catch (Exception e){
            logger.error("提现申请异常"+e);
            return JsonResult.fail("系统繁忙，请稍后再试");
        }

        return JsonResult.result("提现成功",newUser);
    }

    /**
     * 分页或条件查询提现列表
     * @param pageNumber
     * @param cashState
     * @return
     */
    @RequestMapping("/cash")
    public ModelAndView showCash(@RequestParam(value = "pageNumber", required = false)String pageNumber, @RequestParam(value = "cashState",required = false) String cashState,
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

        ModelAndView modelAndView=new ModelAndView("cash");
        modelAndView.addObject("adminInfo",administrator);
        Sort sort = new Sort(Sort.Direction.DESC,"createDate"); //创建时间降序排序
        Pageable pageable = PageRequest.of(pageNum,size,sort);
        Page<Cash> cashs;
        List<Cash> cashes=new ArrayList<>();
        try {
            if(!TextUtils.isEmpty(cashState)){
                Integer ncashState=Integer.parseInt(cashState);
                List<Cash> allCash=cashService.findAllByCashState(ncashState);
                cashs=cashService.findAllByCashState(pageable,ncashState);
                modelAndView.addObject("cashs",cashs);
                modelAndView.addObject("cashState",cashState);
                int count=allCash.size()/10;
                if(allCash.size()%10>0){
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
                if(pageNum!=0){
                    pageNum=pageNum*size;
                }
                List<Map<String,Object>> allCash=cashRepository.findAllCashs();
                List<Map<String,Object>> allCashs=cashRepository.findAllCashAndTempCash(pageNum,size);
                for(Map<String,Object> map:allCashs){
                    Cash cash=new Cash();
                    cash.setCashId(Integer.parseInt(map.get("cash_id").toString()));
                    if(map.get("ali_nickname")!=null&&!map.get("ali_nickname").toString().equals("")){
                        cash.setAliNickname(map.get("ali_nickname").toString());
                    }else{
                        cash.setAliNickname(map.get("real_name").toString());
                    }
                    cash.setAccountWay(map.get("account_way").toString());
                    if(map.get("bank")!=null){
                        cash.setBank(map.get("bank").toString());
                    }
                    if(map.get("card_number")!=null){
                        cash.setCardNumber(map.get("card_number").toString());
                    }
                    cash.setCashState(Integer.parseInt(map.get("cash_state").toString()));
                    SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
                    cash.setCreateDate(sdf.parse(map.get("create_date").toString().substring(0,map.get("create_date").toString().length()-2)));
                    if(map.get("last_date")!=null){
                        cash.setLastDate(sdf.parse(map.get("last_date").toString().substring(0,map.get("last_date").toString().length()-2)));
                    }
                    cash.setRealName((map.get("real_name").toString()));
                    cash.setValue(new BigDecimal(map.get("value").toString()));
                    User user=new User();
                    user.setUserId(Integer.parseInt(map.get("user_id").toString()));
                    cash.setUser(user);
                    cashes.add(cash);
                }
                cashs=cashService.findAll(pageable);

                modelAndView.addObject("cashs",cashes);
                modelAndView.addObject("cashState","");
                int count=allCash.size()/10;
                if(allCash.size()%10>0){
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
     * 后台更改提现状态
     * @param cashId
     * @param cashState
     * @return
     */
    @RequestMapping("/cash/updateCashState")
    public JsonResult updateCashState(Integer cashId,Integer cashState){
        Cash cash;
        Cash newCash=new Cash();
        try {
            cash=cashService.findByCashId(cashId);
            cash.setCashState(cashState);
            cash.setLastDate(new Date());
            newCash=cashService.save(cash);
            try{
                if(cashState==1){
                    JpushClientUtil.sendToRegistrationId(cash.getUser().getRegistrationId(), "提现成功！", "通知", "通知", "1");
                    Push push=new Push();
                    push.setUserId(cash.getUser().getUserId());
                    push.setPushContent("提现成功");
                    push.setCreateTime(new Date());
                    push.setPushUserType(1);
                    push.setPushStatus(0);
                    push.setPushType(0);
                    pushService.save(push);
                }else if(cashState==2){
                    JpushClientUtil.sendToRegistrationId(cash.getUser().getRegistrationId(), "您的提现申请被驳回！", "通知", "通知", "1");
                    Push push=new Push();
                    push.setUserId(cash.getUser().getUserId());
                    push.setPushContent("您的提现申请被驳回");
                    push.setCreateTime(new Date());
                    push.setPushUserType(1);
                    push.setPushStatus(0);
                    push.setPushType(0);
                    pushService.save(push);
                }
            }catch (Exception e){
                logger.error("推送失败"+e);
            }

        }catch (Exception e){
            logger.error("后台操作提现异常"+e);
            JsonResult.fail("系统繁忙，请稍后再试");
        }
        return JsonResult.result(newCash);
    }

    /**
     * 根据id获取提现信息
     * 参数是page  size
     */
    @RequestMapping("/cash/findCashById")
    public Cash findByCashId(String cashId){
        Integer id=Integer.parseInt(cashId);
        Cash cash;
        try {
            cash=cashService.findByCashId(id);
        }catch (Exception e){
            logger.error("查询异常"+e);
            return null;
        }

        return cash;
    }

    @RequestMapping("/cash/findCashByUserId")
    public JsonResult findCashByUserId(Integer userId){
        User user;
        try {
            user=userService.findUserByUserId(userId);
        }catch (Exception e){
            logger.error("查询异常"+e);
            return JsonResult.fail("系统繁忙，请稍后再试");
        }
        return JsonResult.result(user);
    }
}
