package com.utu.demo.controller;

import com.utu.demo.domain.*;
import com.utu.demo.repository.*;
import com.utu.demo.service.AdministratorService;
import com.utu.demo.service.DriverService;
import com.utu.demo.service.PushService;
import com.utu.demo.service.UserService;
import com.utu.demo.util.*;
import com.utu.demo.util.jpush.api.schedule.model.JpushClientUtil;
//import net.glxn.qrgen.core.image.ImageType;
//import net.glxn.qrgen.javase.QRCode;
import org.apache.http.HttpRequest;
import org.apache.http.util.TextUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.ModelAndView;

import javax.persistence.criteria.CriteriaBuilder;
import javax.persistence.criteria.CriteriaQuery;
import javax.persistence.criteria.Predicate;
import javax.persistence.criteria.Root;
import javax.servlet.http.HttpServletRequest;
import java.text.SimpleDateFormat;
import java.util.*;

@RestController
public class DriverController {
    @Autowired
    private DriverService driverService;
    @Autowired
    private UserService userService;
    @Autowired
    private AdministratorRepository administratorRepository;
    @Autowired
    private PushService pushService;
    @Autowired
    private DriverRepository driverRepository;
    @Autowired
    private UserRepository userRepository;
    @Autowired
    private CityRepository cityRepository;
    @Autowired
    private TempDriverRepository tempDriverRepository;
    @Autowired
    private AdministratorService administratorService;

    private final static Logger logger = LoggerFactory.getLogger(DriverController.class);

    /**
     *
     * 保存司机认证信息
     * @param d
     * @return
     */
    @RequestMapping("/driver/saveDriver")
    public JsonResult saveDriver(Driver d,Integer userId){
        if(TextUtils.isEmpty(d.getCity())||TextUtils.isEmpty(d.getIdCard())||
                TextUtils.isEmpty(d.getCarNum())||TextUtils.isEmpty(d.getCarType())||TextUtils.isEmpty(d.getDriverName())){
           return JsonResult.fail("请完善认证信息");
        }
        if(TextUtils.isEmpty(d.getLicenseType())){
            return JsonResult.fail("请填写准驾车型");
        }
        if(d.getFile()==null||d.getFile().size()<=4){
            return JsonResult.fail("请上传完整的图片信息");
        }
        User user=userService.findUserByUserId(userId);
        List<Driver> isDriver=driverService.findByUser_UserId(userId);
        int count=0;
        int newCount=0;
        if(isDriver.size()>0){

            for(Driver driver:isDriver){
                if(driver.getDriverState()==0){
                    count++;
                }
                if(driver.getDriverState()==1){
                    newCount++;
                }

            }
            if(count>=1){
                return JsonResult.fail("您的司机认证正在进行中...");
            }
            if(newCount>=1){
                return JsonResult.fail("您已经是司机");
            }
        }
        Driver newDriver;
        try {
            d.setCreateDate(new Date());
            d.setDriverState(0);
            User driversUser=new User();
            driversUser.setUserId(userId);
            d.setUser(driversUser);
            newDriver=driverService.saveDriver(d);
        }catch (Exception e){
            logger.error("认证异常"+e);
            return JsonResult.fail("系统繁忙，请稍后再试");
        }
        Map<String,Object> map=new HashMap<>();
        map.put("driverId",newDriver.getDriverId());

        try{
            JpushClientUtil.sendToRegistrationId(user.getRegistrationId(), "司机认证提交成功！", "通知", "通知", "1");
            Push push=new Push();
            push.setUserId(user.getUserId());
            push.setPushContent("司机认证提交成功");
            push.setCreateTime(new Date());
            push.setPushUserType(0);
            push.setPushType(0);
            push.setPushStatus(0);
            pushService.save(push);
            if(isDriver.size()>0){
                for(Driver driver:isDriver){
                    if(driver.getDriverState()==2){
                        driverService.deleteByDriverId(driver.getDriverId());
                    }
                }
            }
        }catch (Exception e){
            logger.error("推送异常"+e);
           return JsonResult.fail("推送异常，请稍后再试");
        }
        return JsonResult.result("提交成功",map);
    }

    /**
     * 获取司机信息
     * 参数是page  size
     */
    @RequestMapping("/driver")
    public ModelAndView findAllDriver(@RequestParam(value = "pageNumber", required = false)String pageNumber, @RequestParam(value = "driverState", required = false) String driverState,
                                      @RequestParam(value = "driverName", required = false) String driverName,@RequestParam(value = "driverTel", required = false) String driverTel,
                                      @RequestParam(value = "driverCity", required = false) String driverCity, @RequestParam(value = "licenseType", required = false) String licenseType,
                                      @RequestParam(value = "userId", required = false) String userId,@RequestParam(value = "carType", required = false) String carType,String name,HttpServletRequest request){
        logger.info("name={}",name);
        Administrator administrator = administratorRepository.findByAdminName(name);
        List<String> citys = administratorService.getAccountCitys(administrator);

        Integer size=40;
        Integer pageNum;
            if(pageNumber==null){
            pageNum=0;
        }else{
            pageNum=Integer.parseInt(pageNumber);
        }
        /*Long countDriver=driverRepository.countByDriverState(1);
        Long countTempDriver=tempDriverRepository.countByDriverState(1);
        countDriver=countDriver+countTempDriver;*/
        ModelAndView modelAndView=new ModelAndView("driver");
        modelAndView.addObject("adminInfo",administrator);
        //modelAndView.addObject("countDriver",countDriver);
        modelAndView.addObject("driverName",driverName);
        modelAndView.addObject("driverTel",driverTel);
        modelAndView.addObject("driverCity",driverCity);
        modelAndView.addObject("licenseType",licenseType);
        modelAndView.addObject("userId",userId);
        modelAndView.addObject("carType",carType);

        Sort sort = new Sort(Sort.Direction.DESC,"createDate"); //创建时间降序排序
        Pageable pageable = PageRequest.of(pageNum,size,sort);
        Page<Driver> drivers = null;
        try {
            //没选择司机认证状态
            if(driverState!=null&&!driverState.equals("")){
                Integer pdriverState=Integer.parseInt(driverState);

                List<String> finalCitys = citys;
                Specification<Driver> driverTempSpecification=new Specification<Driver>() {
                    @Override
                    public Predicate toPredicate(Root<Driver> root, CriteriaQuery<?> criteriaQuery, CriteriaBuilder criteriaBuilder) {
                        List<Predicate> predicates = new ArrayList<>();

                        if(!"".equals(driverName)&&null!=driverName){
                            predicates.add(criteriaBuilder.like(root.get("driverName"),"%"+driverName+"%"));
                        }
                        if(!"".equals(driverTel)&&null!=driverTel){
                            predicates.add(criteriaBuilder.like(root.get("user").get("userPhone"),"%"+driverTel+"%"));
                        }
                        if(!"".equals(driverCity)&&null!=driverCity){
                            predicates.add(criteriaBuilder.like(root.get("city"),"%"+driverCity+"%"));
                        }
                        if(!"".equals(licenseType)&&null!=licenseType){
                            predicates.add(criteriaBuilder.like(root.get("licenseType"),"%"+licenseType+"%"));
                        }
                        if(!"".equals(pdriverState)&&null!=pdriverState){
                            predicates.add(criteriaBuilder.equal(root.get("driverState"),pdriverState));
                        }
                        if(!"".equals(userId)&&null!=userId){
                            predicates.add(criteriaBuilder.equal(root.get("user").get("userId"),userId));
                        }
                        if(!"".equals(carType)&&null!=carType){
                            predicates.add(criteriaBuilder.equal(root.get("carType"),carType));
                        }
                        if (finalCitys != null && finalCitys.size() > 0) {
                            CriteriaBuilder.In<Object> in = criteriaBuilder.in(root.get("city"));
                            for (String c : finalCitys) {
                                in.value(c);
                            }
                            predicates.add(in);
                        }
                        return criteriaBuilder.and(predicates.toArray(new Predicate[predicates.size()]));
                    }
                };

                drivers=driverRepository.findAll(driverTempSpecification,pageable);
                List<Driver> allDriverList=driverRepository.findAll(driverTempSpecification);
                modelAndView.addObject("drivers",drivers);
                modelAndView.addObject("driverState",driverState);

                int count=allDriverList.size()/size;
                if(allDriverList.size()%size>0){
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
                List<String> finalCitys = citys;
                Specification<Driver> driverTempSpecification=new Specification<Driver>() {
                    @Override
                    public Predicate toPredicate(Root<Driver> root, CriteriaQuery<?> criteriaQuery, CriteriaBuilder criteriaBuilder) {
                        List<Predicate> predicates = new ArrayList<>();

                        if(!"".equals(driverName)&&null!=driverName){
                            predicates.add(criteriaBuilder.like(root.get("driverName"),"%"+driverName+"%"));
                        }
                        if(!"".equals(driverTel)&&null!=driverTel){
                            predicates.add(criteriaBuilder.like(root.get("user").get("userPhone"),"%"+driverTel+"%"));
                        }
                        if(!"".equals(driverCity)&&null!=driverCity){
                            predicates.add(criteriaBuilder.like(root.get("city"),"%"+driverCity+"%"));
                        }
                        if(!"".equals(licenseType)&&null!=licenseType){
                            predicates.add(criteriaBuilder.like(root.get("licenseType"),"%"+licenseType+"%"));
                        }
                        if(!"".equals(userId)&&null!=userId){
                            predicates.add(criteriaBuilder.equal(root.get("user").get("userId"),userId));
                        }
                        if(!"".equals(carType)&&null!=carType){
                            predicates.add(criteriaBuilder.equal(root.get("carType"),carType));
                        }
                        if (finalCitys != null && finalCitys.size() > 0) {
                            CriteriaBuilder.In<Object> in = criteriaBuilder.in(root.get("city"));
                            for (String c : finalCitys) {
                                in.value(c);
                            }
                            predicates.add(in);
                        }
                        return criteriaBuilder.and(predicates.toArray(new Predicate[predicates.size()]));
                    }
                };
/*
                if(administrator.getProvinceId() ==null ){
                    if(administrator.getCityId() == null){
                        drivers=driverRepository.findAll(driverTempSpecification,pageable);
                    }
                }else {
                    if(administrator.getCityId() != null){
                        String city = cityRepository.findById(administrator.getCityId()).get().getCity();
                        drivers = driverRepository.findAllByCity(city,driverTempSpecification,pageable);
                    }else{
                        List<String> citys = cityRepository.findCityByProvinceId(administrator.getProvinceId());
                        drivers = driverRepository.findAllByCityIn(citys,driverTempSpecification,pageable);
                    }
                }*/

                drivers=driverRepository.findAll(driverTempSpecification,pageable);
//                List<Driver> allDriverList=driverRepository.findAll(driverTempSpecification);
                List<Driver> allDriverList=driverRepository.findAll(driverTempSpecification);
                modelAndView.addObject("drivers",drivers);
                modelAndView.addObject("driverState",driverState);

                int count=allDriverList.size()/size;
                if(allDriverList.size()%size>0){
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
                List<Driver> drivers1=new ArrayList<>();
                if(TextUtils.isEmpty(driverName)&&TextUtils.isEmpty(driverTel)&&TextUtils.isEmpty(driverCity)&&TextUtils.isEmpty(licenseType)&&TextUtils.isEmpty(userId)&&TextUtils.isEmpty(carType)){
                    if(pageNum!=0){
                        pageNum=pageNum*size;
                    }

                    List<Map<String,Object>> driverAndTempDriver = new ArrayList<>();
                    if(ApplicationUtils.CollectionIsNotEmpty(citys)){
                        driverAndTempDriver =driverRepository.findAllDriverAndTempDriver(citys,pageNum,size);
                    }else {
                        driverAndTempDriver =driverRepository.findAllDriverAndTempDriver(pageNum,size);
                    }
                    for(Map map:driverAndTempDriver){
                        Driver driver=new Driver();
                        driver.setDriverId(Integer.valueOf(map.get("driver_id").toString()));
                        driver.setDriverName(map.get("driver_name").toString());
//                        if(!TextUtils.isEmpty(map.get("sex").toString())){
//                            String sex=map.get("sex").toString();
//
////                            driver.getUser().setSex(Byte.parseByte(map.get("sex").toString()));
//                        }
                        User user=new User();
                        user.setUserPhone(map.get("user_phone").toString());
                        driver.setUser(user);
                        driver.setDriverId(Integer.valueOf(map.get("driver_id").toString()));
                        driver.setIdCard(map.get("id_card").toString());
                        driver.setCity(map.get("city").toString());
                        driver.setCarNum(map.get("car_num").toString());
                        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
                        driver.setCreateDate(sdf.parse(map.get("create_date").toString().substring(0,map.get("create_date").toString().length()-2)));
                        if(map.get("last_date")!=null) {
                            driver.setLastDate(sdf.parse(map.get("last_date").toString().substring(0, map.get("last_date").toString().length() - 2)));
                        }
                        driver.setDriverState(Integer.valueOf(map.get("driver_state").toString()));
                        driver.setCarType(map.get("car_type").toString());
                        if(map.get("license_type")!=null) {
                            driver.setLicenseType(map.get("license_type").toString());
                        }
                        drivers1.add(driver);
                    }
                    modelAndView.addObject("drivers",drivers1);
                    List<Map<String,Object>> allDriverLists = new ArrayList<>();
                    if(ApplicationUtils.CollectionIsNotEmpty(citys)){
                        allDriverLists =driverRepository.findAllDriver(citys);
                    }else {
                        allDriverLists =driverRepository.findAllDriver();
                    }

                    count=allDriverLists.size()/size;
                    if(allDriverLists.size()%size>0){
                        count++;
                    }
                    modelAndView.addObject("count","共"+count+"页");
                    //当前页
                    modelAndView.addObject("page",pageable.getPageNumber()+1);
                    pageNums=new ArrayList<>();
                    for(int i=1;i<=count;i++){
                        pageNums.add(i);
                    }

                    modelAndView.addObject("countDriver",allDriverLists.size());
                    modelAndView.addObject("pageNums",pageNums);
                }

//                int count=allDriverList.size()/size;
//                if(allDriverList.size()%size>0){
//                    count++;
//                }
//                modelAndView.addObject("count","共"+count+"页");
//                //当前页
//                modelAndView.addObject("page",pageable.getPageNumber()+1);
//                List<Integer>pageNums=new ArrayList<>();
//                for(int i=1;i<=count;i++){
//                    pageNums.add(i);
//                }
//                modelAndView.addObject("pageNums",pageNums);
            }


        }catch (Exception e){
            logger.error("查询异常"+e);
            //return modelAndView;
        }

        return modelAndView;
    }

    /**
     * 认证司机/驳回司机
     */
    @RequestMapping("/driver/updateDriverState")
    public JsonResult updateDriverState(Integer driverState,Integer driverId){
        Driver driver;
        Driver newDriver=new Driver();
        try {
            driver=driverService.findByDriverId(driverId);
            driver.setDriverState(driverState);
            driver.setLastDate(new Date());
            newDriver=driverService.save(driver);
            if(driverState==1){
               User user=userService.findUserByUserId(driver.getUser().getUserId());
               user.setIsDriver(true);
               if(driver.getCarType().equals("1")){
                   user.setDriverType("1");
               }
                if(driver.getCarType().equals("2")){
                    user.setDriverType("2");
                }
                if(driver.getCarType().equals("3")){
                    user.setDriverType("3");
                }
                if(driver.getCarType().equals("4")){
                    user.setDriverType("4");
                }
                if(driver.getCarType().equals("5")){
                    user.setDriverType("5");
                }
                if(driver.getCarType().equals("6")){
                    user.setDriverType("6");
                }
                if(driver.getCarType().equals("7")){
                    user.setDriverType("7");
                }
                if(driver.getCarType().equals("8")){
                    user.setDriverType("8");
                }
                if("9".equals(driver.getCarType())){
                    user.setDriverType("9");
                }
               userService.saveUser(user);
                try{
                        JpushClientUtil.sendToRegistrationId(driver.getUser().getRegistrationId(), "司机认证成功！", "通知", "通知", "1");
                        Push push=new Push();
                        push.setUserId(driver.getUser().getUserId());
                        push.setPushContent("司机认证成功");
                        push.setPushUserType(0);
                        push.setPushType(0);
                        push.setPushStatus(0);
                        push.setCreateTime(new Date());
                        pushService.save(push);
                }catch (Exception e){
                    logger.error("推送失败"+e);
                }
            }else{
                User user=userService.findUserByUserId(driver.getUser().getUserId());
                user.setIsDriver(false);
                userService.saveUser(user);
                try{
                    JpushClientUtil.sendToRegistrationId(driver.getUser().getRegistrationId(), "您的司机认证被驳回！",
                            "通知", "通知", "1");
                    Push push=new Push();
                    push.setUserId(driver.getUser().getUserId());
                    push.setPushContent("您的司机认证被驳回");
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
        return  JsonResult.result(newDriver);
    }



    /**
     * 根据id获取司机信息
     * 参数是page  size
     */
    @RequestMapping("/driver/findDriverById")
    public Driver findAllDriver(String driverId){
        Integer id=Integer.parseInt(driverId);
        Driver driver;
        try {
                driver=driverService.findByDriverId(id);
        }catch (Exception e){
            logger.error("查询异常"+e);
            return null;
        }
        return driver;
    }

//    @RequestMapping("/allUser2D")
//    public void erweima() throws Exception {
//        List<User> userList=userRepository.findAll();
//        for (User user:userList){
////            String content="http://192.168.0.105:8080/invitation.html?userId="+user.getUserId();
//            String content="http://biaodi.zecna.com/invitation.html?userId="+user.getUserId();
//            String imgPath=user.getUserId()+".png";
//            QRCodeUtil qrCodeUtil=new QRCodeUtil();
//            String path=qrCodeUtil.encoderQRCode(content,imgPath,"png",7);
//            System.out.println(path);
//            user.setQRcode(path);
//            userRepository.save(user);
//        }
//    }

}
