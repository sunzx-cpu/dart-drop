package com.utu.demo.controller;


import com.utu.demo.domain.*;
import com.utu.demo.repository.*;
import com.utu.demo.service.OrderService;
import com.utu.demo.util.JsonResult;

import com.utu.demo.util.OSSClientUtil;
import com.utu.demo.util.StringUtil;
import org.apache.http.util.TextUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import javax.servlet.http.HttpServletRequest;
import java.math.BigDecimal;
import java.util.*;


@RestController
public class OrderController {
    @Autowired
    private OrderService orderService;
    @Autowired
    private RealTimeLocationRepository realTimeLocationRepository;
    @Autowired
    private FeedBackRepository feedBackRepository;
    @Autowired
    private InvitationLogRepository invitationLogRepository;
    @Autowired
    private UserRepository userRepository;
    @Autowired
    private OrderRepository orderRepository;
    @Autowired
    private DriverRepository driverRepository;
    @Autowired
    private PriceConfigRepository priceConfigRepository;


    private final static Logger logger = LoggerFactory.getLogger(OrderController.class);


    /**
     * 创建订单
     *
     * @param
     * @return
     */
    @PostMapping("/order/createOrder")
    public JsonResult createOrder(@RequestBody Order order,HttpServletRequest request){
        logger.info("isAppointment={}",order.getIsAppointment());
        String ip = getRealIp(request);
        logger.info("ip={}",ip);
        try {
            JsonResult jsonResult = orderService.saveOrder(order,ip);
            return jsonResult;

        } catch (Exception e) {
            e.printStackTrace();
            return JsonResult.fail("订单创建支付失败");
        }
    }

    /**
     * 创建求助订单
     *
     * @param
     * @return
     */
    @PostMapping("/order/createHelpOrder")
    public JsonResult createHelpOrder(@RequestBody HelpOrder helpOrder){
        try {
            JsonResult jsonResult = orderService.saveHelpOrder(helpOrder);
            return jsonResult;
        } catch (Exception e) {
            e.printStackTrace();
            return JsonResult.fail("求助单创建失败");
        }
    }

    /**
     * 车主抢单
     * @param order
     * @return
     */
    @PostMapping("/order/robOrder")
    public JsonResult robOrder(@RequestBody Order order){
        Byte orderType=order.getOrderType();
        logger.info("order={}",order);
//        if(orderType!=null&&orderType==0){
//            try {
//                return orderService.robHelpOrder(order);
//            } catch (Exception e) {
//                e.printStackTrace();
//                return JsonResult.fail("该车主抢单失败");
//            }
//        }
        try {
            return orderService.robOrder(order);
        } catch (Exception e) {
            e.printStackTrace();
            return JsonResult.fail("该车主抢单失败");
        }
    }

    /**
     * 车主抢求助单
     * @param helpOrder
     * @return
     */
    @PostMapping("/order/robHelpOrder")
    public JsonResult robHelpOrder(@RequestBody HelpOrder helpOrder){

        try {
            return orderService.robHelpOrder(helpOrder);
        } catch (Exception e) {
            e.printStackTrace();
            return JsonResult.fail("该车主抢单失败");
        }
    }

    /**
     * 司机取消求助订单
     * @param helpOrder
     * @return
     */
    @PostMapping("/order/cancelHelpOrder")
    public JsonResult cancelHelpOrder(@RequestBody HelpOrder helpOrder){
        try {
            return orderService.cancelHelpOrder(helpOrder);
        } catch (Exception e) {
            e.printStackTrace();
            return JsonResult.fail("取消订单失败");
        }
    }

    /**
     * 用户取消订单
     * @param order
     * @return
     */
    @PostMapping("/order/cancelOrder")
    public JsonResult cancelOrder(@RequestBody Order order){
        logger.info("order={}",order);
        try {
            return orderService.cancelOrder(order);
        } catch (Exception e) {
            e.printStackTrace();
            return JsonResult.fail("取消订单失败");
        }
    }

    /**
     * 司机点击签到
     * @param order
     * @return
     */
    @PostMapping("/order/signAndComplete")

    public JsonResult driverSignAndComplete(@RequestBody Order order){
        logger.info("order={}",order);
        try {
            return orderService.driverSignAndComplete(order);
        } catch (Exception e) {
            e.printStackTrace();
            return JsonResult.fail("司机点击签到操作失败");
        }
    }

    /**
     * 求助单司机点击签到
     * @param helpOrder
     * @return
     */
    @PostMapping("/order/helpSignAndComplete")
    public JsonResult helpSignAndComplete(@RequestBody HelpOrder helpOrder){
        logger.info("helpOrder={}",helpOrder);
        try {
            return orderService.helpDriverSignAndComplete(helpOrder);
        } catch (Exception e) {
            e.printStackTrace();
            return JsonResult.fail("司机点击签到操作失败");
        }
    }

    /**
     * 订单价格计算
     * @param distance
     * @param date
     * @param userId
     * @return
     */
    @GetMapping("/order/orderPrice")
    public JsonResult orderPrice(BigDecimal distance,
                                 Date date,
                                 Integer userId,
                                 Integer orderType,
                                 BigDecimal insuranceMoney,
                                 Integer weight,
                                 BigDecimal gratuity,
                                 String cityName){
        logger.info("distance={}",distance);
        try {
            return orderService.orderPrice(distance,date,userId,orderType,insuranceMoney,weight,gratuity,cityName);
        } catch (Exception e) {
            e.printStackTrace();
            return JsonResult.fail("订单价格计算失败");
        }
    }

    /**
     * 用户充值
     * @param recharge
     * @param request
     * @return
     */
    @PostMapping("/user/recharge")
    public JsonResult recharge(@RequestBody RechargeEitity recharge,HttpServletRequest request){
        String ip = getRealIp(request);
        Integer userId = recharge.getUserId();
        Integer rechargeType = recharge.getRechargeType();
        Integer money = recharge.getMoney();
        if (userId==null){
            return JsonResult.fail("用户Id不为空");
        }
        if (rechargeType==null){
            return JsonResult.fail("充值方式不为空");
        }
        if (money==null){
            return JsonResult.fail("充值金额不为空");
        }
        try {
            return orderService.recharge(userId,money,rechargeType,ip);
        } catch (Exception e) {
            e.printStackTrace();
            return JsonResult.fail("用户充值失败");
        }
    }

    /**
     * 用户订单查询
     * @param pageNum
     * @param size
     * @param mailId
     * @return
     */
    @GetMapping("/order/queryOrdersByMailId")
    public JsonResult queryOrdersByMailId(Integer pageNum,Integer size,Integer mailId,Byte orderStatus){
        if (pageNum==null){
            //pageNum==0 时是第一页
            return JsonResult.fail("页数不为空");
        }
        if (size==null){
            return JsonResult.fail("每页条数不为空");
        }
        if (mailId==null){
            return JsonResult.fail("用户Id不为空");
        }
        try {
            return orderService.queryOrdersByMailIdAndStatus(pageNum,size,mailId,orderStatus);
        } catch (Exception e) {
            e.printStackTrace();
            return JsonResult.fail("用户订单查询失败");
        }
    }

    /**
     * 司机订单查询
     * @param pageNum
     * @param size
     * @param receiveId
     * @param orderStatus
     * @return
     */
    @GetMapping("/order/queryOrdersByReceiveId")
    public JsonResult queryOrdersByReceiveId(Integer pageNum,Integer size,Integer receiveId,Byte orderStatus){
        if (pageNum==null){
            //pageNum==0 时是第一页
            return JsonResult.fail("页数不为空");
        }
        if (size==null){
            return JsonResult.fail("每页条数不为空");
        }
        if (receiveId==null){
            return JsonResult.fail("接单者Id不为空");
        }
        try {
            return orderService.queryOrdersByReceiveIdAndStatus(pageNum,size,receiveId,orderStatus);
        } catch (Exception e) {
            e.printStackTrace();
            return JsonResult.fail("司机订单查询失败");
        }
    }

    /**
     * 司机获取周边的订单
     * @param pageNum
     * @param size
     * @param lat
     * @param lng
     * @return
     */
    @GetMapping("/order/queryNearOrder")
    public JsonResult queryNearOrder(Integer userId,Integer types,Integer pageNum,Integer size,String lat,String lng,String orderType){
        if (pageNum==null){
            return JsonResult.fail("页数不为空");
        }
        if (size==null){
            return JsonResult.fail("每页条数不为空");
        }
        if (types==null){
            return JsonResult.fail("请求类型不为空");
        }
        if (userId==null){
            return JsonResult.fail("用户Id不为空");
        }
        if (lat==null||"".equals(lat)||lng==null||"".equals(lng)){
            return JsonResult.fail("司机经纬度不为空");
        }
        User user = userRepository.findByUserId(userId);

        if (user==null){
            return JsonResult.fail("用户不存在");
        }else {
            if(!user.getIsDriver()){
                return JsonResult.fail("用户不是司机");
            }
        }
        List<Driver> driverList=driverRepository.findByUser_UserId(user.getUserId());
        String driverType="";
        if(driverList.size()>0){
            for(Driver driver:driverList){
                if(driver.getDriverState()==1){
                    driverType=driver.getCarType();
                }
            }
        }
        if(driverType.equals("")){
            return JsonResult.fail("司机类型不能为空");
        }
        try {
            int i = types;
            switch(i){
                case 1:
                    return orderService.nearOrder(userId,pageNum,size,lat,lng,driverType,orderType);
                case 2:
                    return orderService.nearOrder1(userId,pageNum,size,lat,lng,1,driverType,orderType);
                case 3:
                    return orderService.nearOrder1(userId,pageNum,size,lat,lng,2,driverType,orderType);
                default:
                    return JsonResult.fail("司机获取周边的订单查询失败");
            }

        } catch (Exception e) {
            e.printStackTrace();
            return JsonResult.fail("司机获取周边的订单查询失败");
        }
    }

    /**
     * 余额明细
     * @param userId userType(1--用户 2--司机)
     * @return
     */
    @GetMapping("/order/queryBalanceDetail")
        public JsonResult queryBalanceDetail(Integer userId,Integer userType ){
        try {
            return orderService.queryBalanceDetail(userId,userType);
        } catch (Exception e) {
            e.printStackTrace();
            return JsonResult.fail("获取余额明细失败");
        }
    }

    /**
     * 获取可开发票订单
     * @param userId
     * @return
     */
    @GetMapping("/order/queryOrderInvoice")
    public JsonResult queryOrderInvoice(Integer pageNum, Integer size,Integer userId){
        if (userId==null){
            return JsonResult.fail("用户ID不能为空");
        }
        try {
            return orderService.queryOrderInvoice(pageNum, size,userId);
        } catch (Exception e) {
            e.printStackTrace();
            return JsonResult.fail("获取可开发票订单失败");
        }
    }

    /**
     * 传送实时位置
     * @param
     * @return
     */
    @PostMapping("/order/sendRealTimeLocation")
    public JsonResult sendRealTimeLocation(@RequestBody RealTimeLocation realTimeLocation){
        String realTimeLongitude = realTimeLocation.getRealTimeLongitude();
        String realTimeLatitude = realTimeLocation.getRealTimeLatitude();
        String realTimeAddress = realTimeLocation.getRealTimeAddress();
        Integer userId = realTimeLocation.getUserId();
        if (StringUtil.isEmpty(realTimeLongitude)){
            return JsonResult.fail("传送实时位置经度不为空");
        }
        if (StringUtil.isEmpty(realTimeLatitude)){
            return JsonResult.fail("传送实时位置纬度不为空");
        }
        if (StringUtil.isEmpty(realTimeAddress)){
            return JsonResult.fail("传送实时位置地址不为空");
        }
        if (userId==null){
            return JsonResult.fail("传送实时位置司机Id不为空");
        }
        try {
            Integer count=realTimeLocationRepository.countByUserId(userId);
            realTimeLocation.setCreateTime(new Date());
            if(count==0){
                realTimeLocationRepository.save(realTimeLocation);
            } else if(count==1){
                RealTimeLocation driverRealLocation=realTimeLocationRepository.findByUserId(userId);
                realTimeLocation.setId(driverRealLocation.getId());
                realTimeLocationRepository.save(realTimeLocation);
            } else{
                JsonResult.fail("传送实时位置失败");
                logger.error("司机实时位置大于一条");
            }

            realTimeLocationRepository.save(realTimeLocation);
            return JsonResult.success("传送实时位置成功");
        } catch (Exception e) {
            e.printStackTrace();
            return JsonResult.fail("传送实时位置失败");
        }
    }

    /**
     * 获取订单详情
     * @param userType
     * @param orderNo
     * @return
     */
    @GetMapping("/order/getOrderInfo")
    public JsonResult getOrderInfo(Integer userType,String orderNo,Integer userId){
        if(userType==null||(userType!=1&&userType!=2)){
            return JsonResult.fail("用户类型不正确");
        }
        if(StringUtil.isEmpty(orderNo)){
            return JsonResult.fail("订单号不为空");
        }
        try {
            return orderService.getOrderInfo(userType,orderNo,userId);
        } catch (Exception e) {
            e.printStackTrace();
            return JsonResult.fail("获取订单详情失败");
        }
    }


    /**
     * 保存意见反馈
     * @param feedBack
     * @return
     */
    @PostMapping("/order/insertFeedBack")
    public JsonResult insertFeedBack(FeedBack feedBack){
        Integer userId = feedBack.getUserId();
        if (userId==null){
            return JsonResult.fail("用户ID不能为空");
        }
        try {
            Integer count=0;
            if(feedBack.getFile()!=null&&feedBack.getFile().size()>0){
                for(MultipartFile file:feedBack.getFile()){
                    OSSClientUtil ossClientUtil=new OSSClientUtil();
                    String path=ossClientUtil.uploadImages(file);
                    if(count==0){
                        feedBack.setFeedBackImgOne(path);
                    }
                    if(count==1){
                        feedBack.setFeedBackImgTwo(path);
                    }
                    if(count==2){
                        feedBack.setFeedBackImgThree(path);
                    }
                    count++;
                }
            }

            feedBack.setCreateTime(new Date());
            feedBackRepository.save(feedBack);
            return JsonResult.success("保存意见反馈成功");
        } catch (Exception e) {
            e.printStackTrace();
            return JsonResult.fail("保存意见反馈失败");
        }
    }

    /**
     * 保存邀请记录
     * @param invitationLog
     * @return
     */
    @PostMapping("/order/insertInvitationLog")
    public JsonResult insertInvitationLog(@RequestBody InvitationLog invitationLog){
        Integer userId = invitationLog.getUserId();
        String fillCode = invitationLog.getFillCode();
        User user = userRepository.findByUserId(userId);
        if (user!=null){
            if(user.getIsInviteCode()){
                return JsonResult.fail("已填写过邀请码");
            }
            if(invitationLog.getFillCode().equals(user.getInviteCode())){
                return JsonResult.fail("不能填写自己的邀请码");
            }
        }else {
            return JsonResult.fail("用户不存在");
        }
        User u = userRepository.findByInviteCode(fillCode);
        if (u==null){
            return JsonResult.fail("邀请码不存在");
        }

        if (userId==null){
            return JsonResult.fail("用户ID不能为空");
        }
        if (fillCode==null|| Integer.parseInt(fillCode)<100888){
            return JsonResult.fail("填写邀请码不正确");
        }
        try {
            invitationLog.setCreateTime(new Date());
            invitationLogRepository.save(invitationLog);
            user.setIsInviteCode(true);
            userRepository.save(user);
            return JsonResult.success("保存邀请记录成功");
        } catch (Exception e) {
            e.printStackTrace();
            return JsonResult.fail("保存邀请记录失败");
        }
    }

    /**
     * 保存商品照片
     * @param files
     * @return
     */
    @PostMapping("/order/insertGoodsImg")
    public JsonResult insertGoodsImg(@RequestBody List<MultipartFile> files){
        List<String> urlList = new ArrayList<>();
        if (files.size()<1){
            return JsonResult.fail("图片不能为空");
        }
        try {
            for (MultipartFile pic : files) {
                OSSClientUtil ossClientUtil=new OSSClientUtil();
                String path=ossClientUtil.uploadImages(pic);
                logger.info("path={}",path);
                urlList.add(path);
            }
            return JsonResult.success(urlList);
        } catch (Exception e) {
            e.printStackTrace();
            return JsonResult.fail("保存商品照片失败");
        }
    }

    /**
     * 获取订单详情
     * @param orderNo
     * @return
     */
    @GetMapping("/order/selectOrder")
    public JsonResult selectOrder(String orderNo,Integer userId){
        if (StringUtil.isEmpty(orderNo)){
            return JsonResult.fail("订单号不能为空");
        }
        try {
            return orderService.selectOrder(orderNo,userId);
        } catch (Exception e) {
            e.printStackTrace();
            return JsonResult.fail("取消订单失败");
        }
    }

    /**
     * 订单轮询
     * @param orderNo
     * @return
     */
    @GetMapping("/order/pollingOrder")
    public JsonResult pollingOrder(String orderNo,Integer userId){
        if (userId==null){
            return JsonResult.fail("用户ID不能为空");
        }
        try {
            Map<String,Object> map = new HashMap<>();
            boolean isReceive = false;
            Order order ;
            if (StringUtil.isEmpty(orderNo)){
                Byte status = 0;
                List<Order> orders = orderRepository.findByMailIdAndOrderStatusOrderByCreateTimeDesc(userId,status);
                order = orders.get(0);
            }else {
                order = orderRepository.findByOrderNo(orderNo);
            }
            if (order.getReceiveId()!=null){
                isReceive = true;
            }
            if (order==null){
                return JsonResult.fail("查无此订单");
            }
            map.put("isReceive",isReceive);
            map.put("orderNo",order.getOrderNo());
            return JsonResult.success(map);
        } catch (Exception e) {
            e.printStackTrace();
            return JsonResult.fail("订单轮询失败");
        }
    }

    /**
     * 计算保险价格
     * @param commodityMoney
     * @return
     */
    @GetMapping("/order/getInsurance")
    public JsonResult getInsurance(Integer commodityMoney){
        if (commodityMoney==null){
            return JsonResult.fail("商品价格不能为空");
        }
        int shopCommodityMoney=commodityMoney.intValue();
        BigDecimal insuranceMoney=new BigDecimal(0);
        BigDecimal tempInsuranceMoney=new BigDecimal(commodityMoney);
        BigDecimal divisor=new BigDecimal(200);
        if(shopCommodityMoney<=500){
            insuranceMoney=new BigDecimal(1);
        }
        if(shopCommodityMoney>500&&shopCommodityMoney<=1000){
            insuranceMoney=new BigDecimal(2);
        }
        if(shopCommodityMoney>1000){
            insuranceMoney=tempInsuranceMoney.divide(divisor,0,BigDecimal.ROUND_HALF_UP);
        }
            return JsonResult.result(insuranceMoney);
    }


    /**
     * 用户获取二维码
     * @param userId
     * @return
     */
    @GetMapping("/user/getQRCode")
    public JsonResult getQRCode(Integer userId){
        if(userId==null){
            return JsonResult.fail("用户ID不能为空");
        }
        User user=userRepository.findByUserId(userId);
        if(user==null){
            return JsonResult.fail("未查到该用户信息");
        }
        if(TextUtils.isEmpty(user.getQRcode())){
            return JsonResult.fail("未查到该用户二维码");
        }
        return JsonResult.result(user.getQRcode());
    }

    /**
     * 获取用户实际的ip地址
     *
     * @param request
     * @return
     */
    private String getRealIp(HttpServletRequest request) {
        // 获取用户的真实ip地址
        String ip = request.getHeader("x-forwarded-for");
        if (ip == null || ip.length() == 0 || "unknown".equalsIgnoreCase(ip)) {
            ip = request.getHeader("Proxy-Client-IP");
        }
        if (ip == null || ip.length() == 0 || "unknown".equalsIgnoreCase(ip)) {
            ip = request.getHeader("WL-Proxy-Client-IP");
        }
        if (ip == null || ip.length() == 0 || "unknown".equalsIgnoreCase(ip)) {
            ip = request.getRemoteAddr();
        }
        if (ip == null || ip.length() == 0 || "0:0:0:0:0:0:0:1".equals(ip)) {
            ip = "127.0.0.1";
        }
        return ip;
    }

}
