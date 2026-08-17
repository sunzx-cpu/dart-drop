package com.utu.demo.controller;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.utu.demo.domain.*;
import com.utu.demo.model.Role;
import com.utu.demo.repository.*;
import com.utu.demo.service.AdministratorService;
import com.utu.demo.service.RoleService;
import com.utu.demo.util.*;
import com.utu.demo.util.AliPay.MD5Utils;
import com.utu.demo.util.jpush.api.schedule.model.JpushClientUtil;
import org.apache.shiro.SecurityUtils;
import org.apache.shiro.authc.AuthenticationException;
import org.apache.shiro.authc.UsernamePasswordToken;
import org.apache.shiro.subject.Subject;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.scheduling.annotation.EnableScheduling;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.multipart.MultipartHttpServletRequest;
import org.springframework.web.servlet.ModelAndView;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;
import java.math.BigDecimal;
import java.text.SimpleDateFormat;
import java.util.*;
@EnableScheduling
@Controller
public class ManageController  {
    @Autowired
    TempOrderRepository tempOrderRepository;
    @Autowired
    private AdministratorRepository administratorRepository;
    @Autowired
    private UserRepository userRepository;
    @Autowired
    private OrderRepository orderRepository;
    @Autowired
    private PriceConfigRepository priceConfigRepository;
    @Autowired
    private FeedBackRepository feedBackRepository;
    @Autowired
    private DriverRepository driverRepository;
    @Autowired
    private RealTimeLocationRepository realTimeLocationRepository;
    @Autowired
    private ManageDataRepository manageDataRepository;
    @Autowired
    private TempUserRepository tempUserRepository;
    @Autowired
    private PushTimeRepository pushTimeRepository;
    @Autowired
    private RoleService roleService;

    @Autowired
    private RoleRepository roleRepository;

    @Autowired
    private ProvincialRepository provincialRepository;

    @Autowired
    private CityRepository cityRepository;

    @Autowired
    private AdministratorService administratorService;

//    @Autowired
//    private AllUserRepository allUserRepository;

    private final static Logger logger = LoggerFactory.getLogger(ManageController.class);

    @PostMapping("/manageLogin")
    @ResponseBody
    public JsonResult getLogin(String name, String password,HttpServletRequest request) {
        try {
            Subject subject = SecurityUtils.getSubject();

            //已登陆则调到首页
            if(subject.isAuthenticated()){
                return JsonResult.success("登录成功");
            }

            //身份验证
            subject.login(new UsernamePasswordToken(name,password));

            //验证成功在session中
            //1.保存用户信息
            final Administrator administrator = administratorRepository.findByAdminName(name);
            request.getSession().setAttribute(SessionAttributeSign.CURRENT_ACCOUNT_INFO,administrator);

            //2.保存角色信息
            final Role currRole = roleService.findById(administrator.getRoleId());
            request.getSession().setAttribute(SessionAttributeSign.CURRENT_ACCOUNT_ROLE,currRole);

            return JsonResult.success("登录成功");
        } catch (AuthenticationException e) {
            // 身份验证失败
            return JsonResult.fail(e.getMessage());
        }
    }

    @RequestMapping("/manage/index")
    public String getIndex(String flag,Model model, HttpServletRequest request) {
        Administrator adminInfo = (Administrator) request.getSession().getAttribute("adminInfo");
        Administrator administrator = administratorRepository.findByAdminId(adminInfo.getAdminId());
        List<ManageData> mds = manageDataRepository.findAll();
        Integer userSum=userRepository.countAllUser();
        List<Administrator> admins = administratorRepository.findAll();

        //获得登陆账号所属城市
        Integer cityId = null;
        if (adminInfo.getProvinceId() == null) {
            if (adminInfo.getCityId() == null) {
                cityId = Const.bj_city_id;
            }
        } else {
            if (adminInfo.getCityId() != null) {
                cityId = cityRepository.findById(adminInfo.getCityId()).get().getCid();
            } else {
                Provincial pro = provincialRepository.findByPid(adminInfo.getProvinceId());
                cityId = cityRepository.findByProvincial(pro).get(0).getCid();
            }
        }

        Integer pid = cityRepository.findByCid(cityId).getProvincial().getPid();
        model.addAttribute("pid",pid);
        model.addAttribute("cid",cityId);
/*
        for (int i = 0; i < admins.size(); i++) {
            Role role = roleRepository.findById(admins.get(i).getRoleId()).get();
            admins.get(i).setRoleName(role.getRoleName());
            Provincial provincial = provincialRepository.findById(admins.get(i).getProvinceId()).get();
            admins.get(i).setProvinceName(provincial.getProvince());
            if(admins.get(i).getCityId() != null){
                City city = cityRepository.findById(admins.get(i).getCityId()).get();
                admins.get(i).setCityName(city.getCity());
            }
        }
*/

        ManageData md=mds.get(0);
        model.addAttribute("admins", admins);
        model.addAttribute("adminInfo", administrator);
        model.addAttribute("manage", md);
        model.addAttribute("flag", flag);
        logger.info("adminInfo={}", administrator.toString());
        /**
         * 有各车型计费处理
         */
        PriceConfig pcNew = new PriceConfig();
        //专车
        PriceConfig pc = priceConfigRepository.findByCarTypeAndCityId(1, cityId);
        if(null != pc){
            model.addAttribute("pc",pc);
        }else{
            model.addAttribute("pc",pcNew);
        }
        //小面包车
        PriceConfig pc2 = priceConfigRepository.findByCarTypeAndCityId(2, cityId);
        if(null != pc2){
            model.addAttribute("pc2",pc2);
        }else{
            model.addAttribute("pc2",pcNew);
        }
        //中面包车
        PriceConfig pc3 = priceConfigRepository.findByCarTypeAndCityId(3, cityId);
        if(null != pc3){
            model.addAttribute("pc3",pc3);
        }else{
            model.addAttribute("pc3",pcNew);
        }
        //小货车
        PriceConfig pc4 = priceConfigRepository.findByCarTypeAndCityId(4, cityId);
        if(null != pc4){
            model.addAttribute("pc4",pc4);
        }else{
            model.addAttribute("pc4",pcNew);
        }
        //中货车
        PriceConfig pc5 = priceConfigRepository.findByCarTypeAndCityId(5, cityId);
        if(null != pc5){
            model.addAttribute("pc5",pc5);
        }else{
            model.addAttribute("pc5",pcNew);
        }
        //大货车
        PriceConfig pc6 = priceConfigRepository.findByCarTypeAndCityId(6, cityId);
        if(null != pc6){
            model.addAttribute("pc6",pc6);
        }else{
            model.addAttribute("pc6",pcNew);
        }
        //大面包车
        PriceConfig pc7 = priceConfigRepository.findByCarTypeAndCityId(7, cityId);
        if(null != pc7){
            model.addAttribute("pc7",pc7);
        }else{
            model.addAttribute("pc7",pcNew);
        }
        //快车
        PriceConfig pc8 = priceConfigRepository.findByCarTypeAndCityId(8, cityId);
        if(null != pc8){
            model.addAttribute("pc8",pc8);
        }else{
            model.addAttribute("pc8",pcNew);
        }
        //顺风车
        PriceConfig pc9 = priceConfigRepository.findByCarTypeAndCityId(9, cityId);
        if(null != pc9){
            model.addAttribute("pc9",pc9);
        }else{
            model.addAttribute("pc9",pcNew);
        }
        model.addAttribute("userSum",userSum);

        return "index";
    }

    /**
     * @author lmm
     * @description 获取每一个城市车辆计费设置
     * @date 2019/5/21 
     * @param cid
     * @return org.springframework.web.servlet.ModelAndView
     **/
    @RequestMapping("/manage/chargingSet")
    @ResponseBody
    public JsonResult chargingSet(String flag,Integer cid) {
        PriceConfig pc = null;
        //专车
        if(Const.zc_flag.equals(flag)){
            pc = priceConfigRepository.findByCarTypeAndCityId(1,cid);
        }
        //小面包车
        if(Const.xmbc_flag.equals(flag)){
            pc = priceConfigRepository.findByCarTypeAndCityId(2,cid);
        }
        //中面包车
        if(Const.zmbc_flag.equals(flag)){
            pc = priceConfigRepository.findByCarTypeAndCityId(3,cid);
        }
        //小货车
        if(Const.xhc_flag.equals(flag)){
            pc = priceConfigRepository.findByCarTypeAndCityId(4,cid);
        }
        //中货车
        if(Const.zhc_flag.equals(flag)){
            pc = priceConfigRepository.findByCarTypeAndCityId(5,cid);
        }
        //大货车
        if(Const.dhc_flag.equals(flag)){
            pc = priceConfigRepository.findByCarTypeAndCityId(6,cid);
        }
        //大面包车
        if(Const.dmbc_flag.equals(flag)){
            pc = priceConfigRepository.findByCarTypeAndCityId(7,cid);
        }
        //快车
        if(Const.kc_flag.equals(flag)){
            pc = priceConfigRepository.findByCarTypeAndCityId(8,cid);
        }
        //顺风车
        if(Const.sfc_flag.equals(flag)){
            pc = priceConfigRepository.findByCarTypeAndCityId(9,cid);
        }

        if(null != pc){
            return JsonResult.result(pc);
        }else {
            return JsonResult.result(new PriceConfig());
        }
    }

    @RequestMapping("/manage/findProvincesAll")
    @ResponseBody
    public JsonResult findProvincesAll() {
        return JsonResult.result(provincialRepository.findAll());
    }

    @RequestMapping("/manage/findCitysByProvinceId")
    @ResponseBody
    public JsonResult findCitysByProvinceId(Integer pid) {
        return JsonResult.result(cityRepository.findByProvincial_Pid(pid));
    }

    @RequestMapping("/manage/map")
    public String getMap(Model model, HttpServletRequest request) {
        return "baidumap";
    }

    @PostMapping("/manage/addAdmin")
    @ResponseBody
    public JsonResult addAdmin(String adminName,String realName,String phoneNum,Long roleId,Integer provinceId,Integer cityId, HttpServletRequest request) {
        Administrator administrator = new Administrator();
        administrator.setAdminName(adminName);
        administrator.setRealName(realName);
        administrator.setPhoneNum(phoneNum);
        administrator.setRoleId(roleId);
        administrator.setProvinceId(provinceId);
        administrator.setCityId(cityId);
        administrator.setStatus(true);
        administrator.setPassword(MD5Utils.getMD5("123456"));
        administrator.setCreateTime(new Date());
        administratorRepository.save(administrator);
        return JsonResult.success("添加成功");
    }

    @PostMapping("/manage/updateAdmin")
    @ResponseBody
    public JsonResult updateAdmin(String adminName,String realName,String phoneNum, Integer aid,Long roleId,Integer provinceId,Integer cityId,HttpServletRequest request) {
        Administrator administrator = administratorRepository.findByAdminId(aid);
        administrator.setAdminName(adminName);
        administrator.setRealName(realName);
        administrator.setPhoneNum(phoneNum);
        administrator.setRoleId(roleId);
        administrator.setProvinceId(provinceId);
        administrator.setCityId(cityId);
        administratorRepository.save(administrator);
        return JsonResult.success("修改成功");
    }

    @PostMapping("/manage/deleteAdmin")
    @ResponseBody
    public JsonResult deleteAdmin(Integer aid,HttpServletRequest request) {
        administratorRepository.deleteAdminByAdminId(aid);
        return JsonResult.success("删除成功");
    }

    @PostMapping("/manage/updateAdminPwd")
    @ResponseBody
    public JsonResult updateAdminPwd(String oldPwd,String newPwd,HttpServletRequest request) {
        Administrator administrator = (Administrator) request.getSession().getAttribute("adminInfo");
        logger.info("administrator={}",administrator);
        Administrator admin = administratorRepository.findByAdminId(administrator.getAdminId());
        String oldPwdMd5 = MD5Utils.getMD5(oldPwd);
        String newPwdMd5 = MD5Utils.getMD5(newPwd);
        logger.info("oldPwdMd5={}",oldPwdMd5);
        logger.info("newPwdMd5={}",newPwdMd5);
        if (oldPwdMd5.equals(administrator.getPassword())){
            administratorRepository.updatePassword(newPwdMd5,administrator.getAdminId());
            return JsonResult.success("用户修改密码成功");
        }else {
            return JsonResult.fail("用户原密码错误");
        }

    }

    @PostMapping("/manage/selectUsers")
    @ResponseBody
    public DataForGrid selectUsers(String page,String rows,String userPhone,HttpServletRequest request) {

        int pageNum = 0, pageSize = 20;
        if (StringUtil.isNotEmpty(page)&&page!=null){
            pageNum = Integer.parseInt(page)-1;
            pageNum =pageNum*pageSize;
        }

        if (StringUtil.isNotEmpty(rows)&&rows!=null)
            pageSize = Integer.parseInt(rows);

//        List<User> allUsers=new ArrayList<>();
//        for(Map<String,Object> hashmap:tempUsers){
//            User user=new User();
////            user.setBalance(hashmap.get());
//        }

//        Sort sort = new Sort(Sort.Direction.DESC,"registerTime"); //创建时间升序排序
//        Pageable pageable = PageRequest.of(pageNum-1,pageSize,sort);
//        Page<User> users = userRepository.findAll(pageable);
//        List<User> us = users.getContent();
//        dataForGrid.setData(us);
        DataForGrid dataForGrid = new DataForGrid();
        List<Map<String,Object>> userList = new ArrayList<>();

        if(StringUtil.isEmpty(ApplicationUtils.validateKeyWord(userPhone))){
            userList =userRepository.findAllUser(pageNum,pageSize);
            dataForGrid.setTotal(userRepository.countAllUser());
        }else {
            userList =userRepository.findAllUser(userPhone,pageNum,pageSize);
            dataForGrid.setTotal(userRepository.countAllUser(userPhone));
        }
        dataForGrid.setData(userList);
        logger.info("Number={}",dataForGrid.getTotal());
        return dataForGrid;
    }

    @PostMapping("/manage/selectOrders")
    @ResponseBody
    public DataForGrid selectOrders(String page,String rows,Byte orderStatus,String orderNo,HttpServletRequest request) {
        Administrator administrator = (Administrator) request.getSession().getAttribute(SessionAttributeSign.CURRENT_ACCOUNT_INFO);
        List<String> citys = administratorService.getAccountCitys(administrator);

        BigDecimal orderMoney=new BigDecimal(300);
        logger.info("orderStatus={}",orderStatus);
        logger.info("orderNo={}",orderNo);
        int pageNum = 0, pageSize = 20;
        if (StringUtil.isNotEmpty(page)&&page!=null){
            pageNum = Integer.parseInt(page)-1;
            if(orderStatus==null){
                pageNum=pageNum*pageSize;
            }
        }
        if (StringUtil.isNotEmpty(rows))
            pageSize = Integer.parseInt(rows);
        Sort sort = new Sort(Sort.Direction.DESC,"createTime"); //创建时间升序排序
        Pageable pageable = PageRequest.of(pageNum,pageSize,sort);
        Page<Order> orders;
        List<Map<String,Object>> Allorders;
        int total = 0;
        Order order = new Order();
        List<Order> os = new ArrayList<>();
        DataForGrid dataForGrid = new DataForGrid();
        if(orderStatus!=null){
            if(ApplicationUtils.CollectionIsNotEmpty(citys)){
                orders = orderRepository.findByOrderStatusAndIsPayAndOrderMoneyLessThanAndSendCityIn(orderStatus,true,pageable,orderMoney,citys);
            }else {
                orders = orderRepository.findByOrderStatusAndIsPayAndOrderMoneyLessThan(orderStatus,true,pageable,orderMoney);
            }

            os = orders.getContent();
            total =(int)orders.getTotalElements();
            logger.info("total={}",total);
//            DataForGrid dataForGrid = new DataForGrid();
            dataForGrid.setData(os);
            dataForGrid.setTotal(total);
        }else if(StringUtil.isNotEmpty(orderNo)){
            order = orderRepository.findByOrderNo(orderNo);
            os.add(order);
            total =1;
            logger.info("total={}",total);
//            DataForGrid dataForGrid = new DataForGrid();
            dataForGrid.setData(os);
            dataForGrid.setTotal(total);
        }else {
            List<Map<String,Object>> allOrderAndTempOrder  = new ArrayList<>();
            if(ApplicationUtils.CollectionIsNotEmpty(citys)){
                Allorders = orderRepository.findAllOrder(citys,pageNum,pageSize);
//            os = orders.getContent();
                allOrderAndTempOrder = orderRepository.findAllOrderAndTempOrder(citys);
            }else {
                Allorders = orderRepository.findAllOrder(pageNum,pageSize);
//            os = orders.getContent();
                allOrderAndTempOrder = orderRepository.findAllOrderAndTempOrder();
            }

            total=allOrderAndTempOrder.size();
            logger.info("total={}",total);
//            DataForGrid dataForGrid = new DataForGrid();
            dataForGrid.setData(Allorders);
            dataForGrid.setTotal(total);
        }
//        for (Order ord:os) {
//            if (ord.getReceiveId()!=null&&ord.getOrderStatus()==0){
//                RealTimeLocation rtl = realTimeLocationRepository.findByUserId(ord.getReceiveId());
//                ord.setDriverLatitude(rtl.getRealTimeLatitude());
//                ord.setDriverLongitude(rtl.getRealTimeLongitude());
//            }
//        }

        return dataForGrid;
    }

    @PostMapping("/manage/selectAmdins")
    @ResponseBody
    public DataForGrid selectAmdins(String page,String rows,HttpServletRequest request) {
        Administrator administrator=(Administrator) request.getSession().getAttribute( SessionAttributeSign.CURRENT_ACCOUNT_INFO);

        int pageNum = 1, pageSize = 10;
        if (StringUtil.isNotEmpty(page))
            pageNum = Integer.parseInt(page);
        if (StringUtil.isNotEmpty(rows))
            pageSize = Integer.parseInt(rows);
        Sort sort = new Sort(Sort.Direction.DESC,"createTime"); //创建时间升序排序
        Pageable pageable = PageRequest.of(pageNum-1,pageSize,sort);
        Page<Administrator> admins = null;

        if(administrator.getProvinceId() ==null ){
            if(administrator.getCityId() == null){
                admins= administratorRepository.findAll(pageable);
            }
        }else {
            if(administrator.getCityId() != null){
                admins = administratorRepository.findAllByCityId(administrator.getCityId(),pageable);
            }else{
                admins = administratorRepository.findAllByProvinceId(administrator.getProvinceId(),pageable);
            }
        }


        List<Administrator> as = admins.getContent();

        for (int i = 0; i < as.size(); i++) {
            Role role = roleRepository.findById(as.get(i).getRoleId()).get();
            as.get(i).setRoleName(role.getRoleName());
            if(as.get(i).getProvinceId() != null){
                Provincial provincial = provincialRepository.findById(as.get(i).getProvinceId()).get();
                as.get(i).setProvinceName(provincial.getProvince());
            }

            if(as.get(i).getCityId() != null){
                City city = cityRepository.findById(as.get(i).getCityId()).get();
                as.get(i).setCityName(city.getCity());
            }
        }

        DataForGrid dataForGrid = new DataForGrid();
        dataForGrid.setData(as);
        dataForGrid.setTotal((int)administratorRepository.count());
        return dataForGrid;
    }

    @PostMapping("/manage/selectFeedBacks")
    @ResponseBody
    public DataForGrid selectFeedBacks(String page,String rows,HttpServletRequest request) {
        int pageNum = 1, pageSize = 10;
        if (StringUtil.isNotEmpty(page))
            pageNum = Integer.parseInt(page);
        if (StringUtil.isNotEmpty(rows))
            pageSize = Integer.parseInt(rows);
        Sort sort = new Sort(Sort.Direction.DESC,"createTime"); //创建时间升序排序
        Pageable pageable = PageRequest.of(pageNum-1,pageSize,sort);
        Page<FeedBack> feedBacks = feedBackRepository.findAll(pageable);
        List<FeedBack> fb = feedBacks.getContent();
        DataForGrid dataForGrid = new DataForGrid();
        dataForGrid.setData(fb);
        dataForGrid.setTotal((int)feedBackRepository.count());
        logger.info("fb={}",fb.toString());
        logger.info("Number={}",dataForGrid.getTotal());
        return dataForGrid;
    }

    @PostMapping("/manage/updatePriceConfig")
    @ResponseBody
    public JsonResult updatePriceConfig(@RequestBody String config, HttpServletRequest request) {
        JSONObject obj = JSON.parseObject(config);
        if(obj != null){
            if("null".equals(obj.getString("id"))){
                obj.put("id",null);
            }
        }
        PriceConfig priceConfig = JSON.parseObject(JSON.toJSONString(obj),PriceConfig.class);
        logger.info("priceConfig={}",priceConfig);
        if (priceConfig==null){
            return  JsonResult.fail("计费配置不能为空");
        }else {
            priceConfig.setCarType(1);
            if(priceConfig.getId() == null){
                priceConfigRepository.save(priceConfig);
                return JsonResult.success("计费配置添加成功");
            }
            priceConfigRepository.save(priceConfig);
            return JsonResult.success("计费配置修改成功");
        }

    }

    @PostMapping("/manage/updatePriceConfig2")
    @ResponseBody
    public JsonResult updatePriceConfig2(PriceConfig priceConfig,HttpServletRequest request) {
        logger.info("priceConfig={}",priceConfig);
        if (priceConfig==null){
            return  JsonResult.fail("计费配置不能为空");
        }else {
            priceConfig.setCarType(2);
            if(priceConfig.getId() == null){
                priceConfigRepository.save(priceConfig);
                return JsonResult.success("计费配置添加成功");
            }
            priceConfigRepository.save(priceConfig);
            return JsonResult.success("计费配置修改成功");
        }

    }

    @PostMapping("/manage/updatePriceConfig3")
    @ResponseBody
    public JsonResult updatePriceConfig3(PriceConfig priceConfig,HttpServletRequest request) {
        logger.info("priceConfig={}",priceConfig);
        if (priceConfig==null){
            return  JsonResult.fail("计费配置不能为空");
        }else {
            priceConfig.setCarType(3);
            if(priceConfig.getId() == null){
                priceConfigRepository.save(priceConfig);
                return JsonResult.success("计费配置添加成功");
            }
            priceConfigRepository.save(priceConfig);
            return JsonResult.success("计费配置修改成功");
        }

    }

    @PostMapping("/manage/updatePriceConfig4")
    @ResponseBody
    public JsonResult updatePriceConfig4(PriceConfig priceConfig,HttpServletRequest request) {
        logger.info("priceConfig={}",priceConfig);
        if (priceConfig==null){
            return  JsonResult.fail("计费配置不能为空");
        }else {
            priceConfig.setCarType(4);
            if(priceConfig.getId() == null){
                priceConfigRepository.save(priceConfig);
                return JsonResult.success("计费配置添加成功");
            }
            priceConfigRepository.save(priceConfig);
            return JsonResult.success("计费配置修改成功");
        }

    }

    @PostMapping("/manage/updatePriceConfig5")
    @ResponseBody
    public JsonResult updatePriceConfig5(PriceConfig priceConfig,HttpServletRequest request) {
        logger.info("priceConfig={}",priceConfig);
        if (priceConfig==null){
            return  JsonResult.fail("计费配置不能为空");
        }else {
            priceConfig.setCarType(5);
            if(priceConfig.getId() == null){
                priceConfigRepository.save(priceConfig);
                return JsonResult.success("计费配置添加成功");
            }
            priceConfigRepository.save(priceConfig);
            return JsonResult.success("计费配置修改成功");
        }
    }
    @PostMapping("/manage/updatePriceConfig6")
    @ResponseBody
    public JsonResult updatePriceConfig6(PriceConfig priceConfig,HttpServletRequest request) {
        logger.info("priceConfig={}",priceConfig);
        if (priceConfig==null){
            return  JsonResult.fail("计费配置不能为空");
        }else {
            priceConfig.setCarType(6);
            if(priceConfig.getId() == null){
                priceConfigRepository.save(priceConfig);
                return JsonResult.success("计费配置添加成功");
            }
            priceConfigRepository.save(priceConfig);
            return JsonResult.success("计费配置修改成功");
        }
    }

    @PostMapping("/manage/updatePriceConfig7")
    @ResponseBody
    public JsonResult updatePriceConfig7(PriceConfig priceConfig,HttpServletRequest request) {
        logger.info("priceConfig={}",priceConfig);
        if (priceConfig==null){
            return  JsonResult.fail("计费配置不能为空");
        }else {
            priceConfig.setCarType(7);
            if(priceConfig.getId() == null){
                priceConfigRepository.save(priceConfig);
                return JsonResult.success("计费配置添加成功");
            }
            priceConfigRepository.save(priceConfig);
            return JsonResult.success("计费配置修改成功");
        }
    }
    @PostMapping("/manage/updatePriceConfig8")
    @ResponseBody
    public JsonResult updatePriceConfig8(PriceConfig priceConfig,HttpServletRequest request) {
        logger.info("priceConfig={}",priceConfig);
        if (priceConfig==null){
            return  JsonResult.fail("计费配置不能为空");
        }else {
            priceConfig.setCarType(8);
            if(priceConfig.getId() == null){
                priceConfigRepository.save(priceConfig);
                return JsonResult.success("计费配置添加成功");
            }
            priceConfigRepository.save(priceConfig);
            return JsonResult.success("计费配置修改成功");
        }
    }
    @PostMapping("/manage/updatePriceConfig9")
    @ResponseBody
    public JsonResult updatePriceConfig9(PriceConfig priceConfig,HttpServletRequest request) {
        logger.info("priceConfig={}",priceConfig);
        if (priceConfig==null){
            return  JsonResult.fail("计费配置不能为空");
        }else {
            priceConfig.setCarType(9);
            if(priceConfig.getId() == null){
                priceConfigRepository.save(priceConfig);
                return JsonResult.success("计费配置添加成功");
            }
            priceConfigRepository.save(priceConfig);
            return JsonResult.success("计费配置修改成功");
        }
    }

    @PostMapping("/manage/logout")
    @ResponseBody
    public JsonResult logOut(HttpSession session, HttpServletRequest request) {
        //移除session
        session.removeAttribute(SessionAttributeSign.CURRENT_ACCOUNT_INFO);

        // 登出操作
        Subject subject = SecurityUtils.getSubject();
        subject.logout();
        return JsonResult.result();
    }

//    @RequestMapping("/manage/push")
//    @ResponseBody
//    public ModelAndView push(HttpServletRequest request) {
//        ModelAndView modelAndView=new ModelAndView("push");
//        Administrator adminInfo = (Administrator) request.getSession().getAttribute("adminInfo");
//        Administrator administrator = administratorRepository.findByAdminId(adminInfo.getAdminId());
//        List<ManageData> mds = manageDataRepository.findAll();
//        List<Administrator> admins = administratorRepository.findAll();
//        ManageData md=mds.get(0);
//        modelAndView.addObject("admins", admins);
//        modelAndView.addObject("adminInfo", administrator);
//        modelAndView.addObject("manage", md);
//        return modelAndView;
//    }

    @PostMapping("/manage/setUserPortrait")
    @ResponseBody
    public JsonResult updateUserportrait(HttpServletRequest request) {
        Administrator administrator = (Administrator) request.getSession().getAttribute("adminInfo");
        if (administrator == null){
            System.out.println(">>>>>>>>>>>>>>>>>>>>>>>>>>>>>");
            return JsonResult.fail("获取用户信息失败,请重新登陆");
        }else {
            try {
                MultipartFile filedata = ((MultipartHttpServletRequest) request).getFile("usr_header");
                logger.info("filedata={}",filedata);
                OSSClientUtil ossClientUtil=new OSSClientUtil();
                String imgPath=ossClientUtil.uploadImages(filedata);
                administrator.setHeadPic(imgPath);
                administratorRepository.save(administrator);
                request.getSession().setAttribute("administrator", administrator); // 修改session里管理员信息.
                Map<String, Object> map = new HashMap<>();
                map.put("imgPath", imgPath);
                return JsonResult.result(map);
            } catch (Exception e) {
                e.printStackTrace();
                return JsonResult.fail("修改头像过程中发生异常");
            }

        }
    }

    /**
     * 定时任务更新后台首页数据
     *
     * 每2分钟刷新一次
     * todo 暂时关闭数据更新
     */
    //    @Scheduled(cron = "*/5 * * * * ? ")
//    @Scheduled(cron = "0 0/2 * * * ?")
    public synchronized void updateManageData() {
        logger.info("定时任务更新后台首页数据开始");
        //待审核车主
        Integer data1 = driverRepository.findAllByDriverState(0).size();
        Byte b1 = 0;
        //进行中订单
        Integer data2 = orderRepository.findByOrderStatus(b1).size();
        Byte b2 = 1;
        //已完成订单
        Integer data3 = orderRepository.findByOrderStatus(b2).size();
        Calendar cal = Calendar.getInstance();//此时打印它获取的是系统当前时间
        cal.add(Calendar.DATE, -1);    //得到前一天
        String  yestedayDate = new SimpleDateFormat("yyyy-MM-dd").format(cal.getTime());
        //昨日用户注册量
        Integer data4 = userRepository.findYestedayUsers(yestedayDate);
        //昨日车主注册量
        Integer data5 = driverRepository.findYestedayDrivers(yestedayDate);
        //用户总注册量
        Integer data6 = userRepository.getAllUserNum();
        //车主总注册量
        Integer data7 = driverRepository.getAllDriverNum();
        //新增投诉
        Integer data8 = feedBackRepository.getAllFeedBacNum();
        //管理员总数
        Integer data9 = administratorRepository.findAll().size();
        //邀请用户总数
        Integer data10 = userRepository.findUserByIsInvited(1);
        manageDataRepository.updateManageDataById(data1, data2, data3, data4, data5, data6, data7, data8, data9, data10);
        logger.info("定时任务更新后台首页数据结束");
    }

    /**
     * 定时任务更新随机时间
     */
    @Scheduled(cron = "0 0 1 * * ?")
//    @Scheduled(cron = "0 0 1 * * ?" )
    public synchronized void updatePushTime() {
        System.out.println("修改数据库时间及cron+++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++");
        Date currentTime = new Date();
        SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        String dateString = formatter.format(currentTime);
        dateString=dateString.substring(0,11);
        PushTime pushTime=new PushTime();
        String startAM=dateString+ "08:00:00";
        String endAM=dateString+"12:00:00";
        String startPM=dateString+ "13:00:00";
        String endPM=dateString+"19:00:00";
        Date morning=RandomTime.randomDate(startAM,endAM);
        Date afternoon=RandomTime.randomDate(startPM,endPM);
//        System.out.println("上午的推送+++++++++++++++++++++++++++++++++++++++"+morning);
//        System.out.println("下午的推送+++++++++++++++++++++++++++++++++++++++"+afternoon);
        pushTime.setPushTimeId(1);
        pushTime.setMorning(morning);
        pushTime.setAfternoon(afternoon);
//        pushTime.setPushTimeStatus(1);
        pushTimeRepository.save(pushTime);
//        this.updateDynamicScheduledTask();
    }
//    @RequestMapping(value = "/update-cron")
//    public String updateDynamicScheduledTask() {
//        String cron="";
//        PushTime pushTime=pushTimeRepository.findById(1).get();
//        if(pushTime.getPushTimeStatus()==1){
//            cron=DateToCron.getCron(pushTime.getMorning());
//            pushTime.setPushTimeStatus(2);
//        } else{
//            cron=DateToCron.getCron(pushTime.getAfternoon());
//            pushTime.setPushTimeStatus(1);
//        }
//        System.out.println("修改业务层定时任务cron+++++++++++++++++++++++++++++++++++++"+cron);
//        pushTimeRepository.save(pushTime);
//        scheduledForDynamicCron.setCron(cron);
//        return "success";
//    }


    @Scheduled(cron = " 0 */1 * * * ?" )
    public synchronized void PushMessage() {
        SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        String dateString = formatter.format(new Date());
        PushTime pushTime=pushTimeRepository.findById(1).get();
        dateString=dateString.substring(0,16);
        String morning=formatter.format(pushTime.getMorning()).substring(0,16);
        System.out.println(morning);

        String afternoon=formatter.format(pushTime.getAfternoon()).substring(0,16);
        System.out.println(afternoon);
        if(dateString.equals(morning)||dateString.equals(afternoon)){
            Random random= new Random();
            int r = random.nextInt(1000);
            TempOrder tempOrder=tempOrderRepository.findOneByRandom(r,1);
            List<Driver> driverList=driverRepository.findByDriverStateAndCity(1,"杭州市");
            for(Driver driver:driverList){
                JpushClientUtil.sendToRegistrationId(driver.getUser().getRegistrationId(), tempOrder.getSendAddress()+"-"+tempOrder.getRecipientAddress()+"  及时订单"+tempOrder.getDriverOrderMoney()+"元。快来抢单啦！", "通知", "通知", "2");
            }
        }
    }

    /**
     * @author lmm
     * @description App接口获取各市各车型计费
     * @date 2019/5/22 
     * @param cityName
     * @return com.utu.demo.util.JsonResult
     **/
    @RequestMapping("manage/carBillDetail")
    @ResponseBody
    public JsonResult carBillDetail(String cityName){
        if(StringUtil.isEmpty(cityName)){
            return JsonResult.fail("获取价格明细失败，城市为空");
        }

        City city = cityRepository.findByCityEquals(cityName);
        if(null == city){
            return JsonResult.fail("获取价格明细失败，城市有误");
        }

        List<PriceConfig> priceConfigs = priceConfigRepository.findByCityId(city.getCid());
        return JsonResult.success(priceConfigs);
    }

}
