package com.utu.demo.controller;

import com.utu.demo.domain.*;
import com.utu.demo.repository.AdministratorRepository;
import com.utu.demo.repository.SoldierRepository;
import com.utu.demo.service.PushService;
import com.utu.demo.service.SoldierService;
import com.utu.demo.service.UserService;
import com.utu.demo.util.JsonResult;
import com.utu.demo.util.jpush.api.schedule.model.JpushClientUtil;
import org.apache.http.HttpRequest;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.ModelAndView;

import javax.persistence.criteria.CriteriaBuilder;
import javax.persistence.criteria.CriteriaQuery;
import javax.persistence.criteria.Predicate;
import javax.persistence.criteria.Root;
import java.util.*;

@RestController
public class SoldierController {
    @Autowired
    private SoldierService soldierService;
    @Autowired
    private SoldierRepository soldierRepository;
    @Autowired
    private UserService userService;
    @Autowired
    private PushService pushService;
    @Autowired
    private AdministratorRepository administratorRepository;
    private final static Logger logger = LoggerFactory.getLogger(SoldierController.class);
    /**
     *
     * 保存退伍军人认证信息
     * @param soldier
     * @return
     */
    @PostMapping("/soldier/saveSoldier")
    public JsonResult saveSoldier(Soldier soldier,Integer userId){
        if(userId==null){
            return JsonResult.fail("用户Id不能为空");
        }
        if(soldier.getFile()==null||soldier.getFile().size()<3){
            return JsonResult.fail("请上传完整的图片信息");
        }
        User user=userService.findUserByUserId(userId);
        List<Soldier> soldierList=soldierService.findByUser_UserId(userId);
        int count=0;
        int newCount=0;
        if(soldierList.size()>0){
            for(Soldier soldier1:soldierList){
                if(soldier1.getSoldierState()==0){
                    count++;
                }
                if(soldier1.getSoldierState()==1){
                    newCount++;
                }

            }
            if(count>=1){
                return JsonResult.fail("您的退伍军人认证正在进行中...");
            }
            if(newCount>=1){
                return JsonResult.fail("您已加入退伍军人俱乐部");
            }
        }
        Soldier newSoldier;
        try {
            soldier.setCreateDate(new Date());
            soldier.setSoldierState(0);
            User SoldierUser=new User();
            SoldierUser.setUserId(userId);
            soldier.setUser(SoldierUser);
            newSoldier=soldierService.saveSoldier(soldier);
        }catch (Exception e){
            logger.error("认证异常"+e);
            return JsonResult.fail("系统繁忙，请稍后再试");
        }
        Map<String,Object> map=new HashMap<>();
        map.put("soldierId",newSoldier.getSoldierId());

        try{
            JpushClientUtil.sendToRegistrationId(user.getRegistrationId(), "退伍军人认证提交成功！", "通知", "通知", "1");
            Push push=new Push();
            push.setUserId(user.getUserId());
            push.setPushContent("退伍军人认证提交成功");
            push.setCreateTime(new Date());
            push.setPushUserType(0);
            push.setPushType(0);
            push.setPushStatus(0);
            if(soldierList.size()>0){
                for(Soldier soldier1:soldierList){
                    if(soldier1.getSoldierState()==2){
                        soldierRepository.deleteById(soldier1.getSoldierId());
                    }
                }
            }
            pushService.save(push);
        }catch (Exception e){
            logger.error("推送异常"+e);
            return JsonResult.fail("推送异常，请稍后再试");
        }
        return JsonResult.result("提交成功",map);
    }

    /**
     * 获取军人信息
     * 参数是page  size
     */
    @RequestMapping("/soldier")
    public ModelAndView findAllDriver(@RequestParam(value = "pageNumber", required = false)String pageNumber, @RequestParam(value = "soldierState", required = false) String soldierState,
                                      String name, HttpRequest httpRequest){
        logger.info("name={}",name);
        Administrator administrator = administratorRepository.findByAdminName(name);
        Integer size=40;
        Integer pageNum;
        if(pageNumber==null){
            pageNum=0;
        }else{
            pageNum=Integer.parseInt(pageNumber);
        }

        ModelAndView modelAndView=new ModelAndView("soldier");
        modelAndView.addObject("adminInfo",administrator);

        Sort sort = new Sort(Sort.Direction.DESC,"createDate"); //创建时间降序排序
        Pageable pageable = PageRequest.of(pageNum,size,sort);
        Page<Soldier> soldiers;
        try {

            if(soldierState!=null){
                Integer psoldierState=Integer.parseInt(soldierState);
                List<Soldier> allSoldierList=soldierService.findAllBySoldierState(psoldierState);
                soldiers=soldierService.findAllBySoldierState(pageable,psoldierState);
                modelAndView.addObject("soldiers",soldiers);
                modelAndView.addObject("soldierState",soldierState);
                int count=allSoldierList.size()/10;
                if(allSoldierList.size()%10>0){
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
                List<Soldier> allSoldierList=soldierRepository.findAll();
                soldiers=soldierRepository.findAll(pageable);
                modelAndView.addObject("soldiers",soldiers);
                int count=allSoldierList.size()/10;
                if(allSoldierList.size()%10>0){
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
     * 认证老兵/驳回老兵
     */
    @RequestMapping("/soldier/updateSoldierState")
    public JsonResult updateSoldierState(Integer soldierState,Integer soldierId){
        Soldier soldier;
        Soldier newSoldier=new Soldier();
        try {
            soldier=soldierRepository.findBySoldierId(soldierId);
            soldier.setSoldierState(soldierState);
            soldier.setLastDate(new Date());
            newSoldier=soldierRepository.save(soldier);
            if(soldierState==1){
                User user=userService.findUserByUserId(soldier.getUser().getUserId());
                user.setIsSoldier(true);
                userService.saveUser(user);
                try{
                    JpushClientUtil.sendToRegistrationId(soldier.getUser().getRegistrationId(), "退伍军人认证成功！", "通知", "通知", "1");
                    Push push=new Push();
                    push.setUserId(soldier.getUser().getUserId());
                    push.setPushContent("退伍军人成功");
                    push.setPushUserType(0);
                    push.setPushType(0);
                    push.setPushStatus(0);
                    push.setCreateTime(new Date());
                    pushService.save(push);
                }catch (Exception e){
                    logger.error("推送失败"+e);
                }
            }else{
                User user=userService.findUserByUserId(soldier.getUser().getUserId());
                user.setIsSoldier(false);
                userService.saveUser(user);
                try{
                    JpushClientUtil.sendToRegistrationId(soldier.getUser().getRegistrationId(), "您的退伍军人认证被驳回！",
                            "通知", "通知", "1");
                    Push push=new Push();
                    push.setUserId(soldier.getUser().getUserId());
                    push.setPushContent("您的退伍军人认证被驳回");
                    push.setCreateTime(new Date());
                    push.setPushUserType(0);
                    push.setPushType(0);
                    push.setPushStatus(0);
                    pushService.save(push);
                }catch (Exception e){
                    logger.error("推送失败"+e);
                }

            }
        }catch (Exception e){
            logger.error("认证异常"+e);
            JsonResult.fail("系统繁忙，请稍后再试");
        }
        return  JsonResult.result(newSoldier);
    }

    /**
     * 根据id获取老兵信息
     * 参数是page  size
     */
    @RequestMapping("/soldier/findSoldierById")
    public Soldier findSoldierById(String soldierId){
        Integer id=Integer.parseInt(soldierId);
        Soldier soldier;
        try {
            soldier=soldierRepository.findBySoldierId(id);
        }catch (Exception e){
            logger.error("查询异常"+e);
            return null;
        }

        return soldier;
    }
}
