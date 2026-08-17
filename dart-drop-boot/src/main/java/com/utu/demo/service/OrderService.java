package com.utu.demo.service;

import com.alibaba.fastjson.JSON;
import com.alipay.api.AlipayApiException;
import com.alipay.api.domain.AlipayTradeAppPayModel;
import com.alipay.api.domain.AlipayTradeRefundModel;
import com.alipay.api.request.AlipayTradeAppPayRequest;
import com.alipay.api.request.AlipayTradeRefundRequest;
import com.alipay.api.response.AlipayTradeAppPayResponse;
import com.alipay.api.response.AlipayTradeRefundResponse;
import com.utu.demo.domain.*;
import com.utu.demo.properties.WeixinPayProperties;
import com.utu.demo.repository.*;
import com.utu.demo.util.*;
import com.utu.demo.util.AliPay.AlipayUtil;
import com.utu.demo.util.AliPay.PayUtil;
import com.utu.demo.util.jpush.api.schedule.model.JpushClientUtil;
import com.utu.demo.util.weixinpay.WXPay;
import com.utu.demo.util.weixinpay.common.*;
import com.utu.demo.util.weixinpay.protocol.refund_protocol.RefundReqData;
import com.utu.demo.util.weixinpay.protocol.unifiedorder_protocol.UnifiedorderReqData;
import com.utu.demo.util.weixinpay.protocol.unifiedorder_protocol.UnifiedorderResData;
import org.apache.http.util.TextUtils;
import org.aspectj.weaver.ast.Or;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.RequestBody;


import java.math.BigDecimal;
import java.text.DateFormat;
import java.text.Format;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.*;



@Service
public class OrderService {

    @Autowired
    private OrderRepository orderRepository;
    @Autowired
    private InterReqResDataRepository interReqResDataRepository;
    @Autowired
    private PayorderRepository payorderRepository;
    @Autowired
    private WeixinPayProperties weixinPayProperties;
    @Autowired
    private UserRepository userRepository;
    @Autowired
    private DriverRepository driverRepository;
    @Autowired
    private RealTimeLocationRepository realTimeLocationRepository;
    @Autowired
    private PriceConfigRepository priceConfigRepository;
    @Autowired
    private HelpOrderRepository helpOrderRepository;
    @Autowired
    private PushRepository pushRepository;
    @Autowired
    private CityRepository cityRepository;
    @Autowired
    private InvitationRepository invitationRepository;

    @Value("${cancelTime}")
    private String cancelTime;
    @Value("${distance}")
    private double distance;

    private final static Logger logger = LoggerFactory.getLogger(OrderService.class);

    @Transactional
    public JsonResult saveOrder(@RequestBody Order order, String ip){
        Integer mailId = order.getMailId();
        String sendAddress = order.getSendAddress();
        String sendLongitude = order.getSendLongitude();
        String sendLatitude = order.getSendLatitude();
        String sendPhone = order.getSendAddress();
        String sendHouseNum = order.getSendLongitude();
        String recipientHouseNum = order.getSendLatitude();
        String recipientName = order.getRecipientName();
        String recipientPhone = order.getRecipientPhone();
        String recipientLongitude = order.getRecipientLongitude();
        String recipientLatitude = order.getRecipientLatitude();
        String recipientAddress = order.getRecipientAddress();
        String sendCity = order.getSendCity();
        String sendCounty = order.getSendCounty();
        String recipientCity = order.getRecipientCity();
        String recipientCounty = order.getRecipientCounty();
        String orderDistance = order.getOrderDistance();

        String sendName = order.getSendName();
        Byte orderType = order.getOrderType();
        BigDecimal orderMoney = order.getOrderMoney();
        Byte payType = order.getPayType();
        String body = "";
        if(order.getOrderType()==1){
            if (sendAddress==null||"".equals(sendAddress)){
                return JsonResult.fail("寄件人地址不为空");
            }
            if (sendLongitude==null||"".equals(sendLongitude)){
                return JsonResult.fail("寄件人经度不为空");
            }
            if (sendLatitude==null||"".equals(sendLatitude)){
                return JsonResult.fail("寄件人纬度不为空");
            }
            if (recipientName==null||"".equals(recipientName)){
                return JsonResult.fail("收件人名称不为空");
            }
            if (recipientAddress==null||"".equals(recipientAddress)){
                return JsonResult.fail("收件人地址不为空");
            }
            if (recipientLongitude==null||"".equals(recipientLongitude)){
                return JsonResult.fail("收件人经度不为空");
            }
            if (recipientLatitude==null||"".equals(recipientLatitude)){
                return JsonResult.fail("收件人纬度不为空");
            }
            if (recipientPhone==null||"".equals(recipientPhone)){
                return JsonResult.fail("收件人电话不为空");
            }
            if (StringUtil.isEmpty(sendCity)){
                return JsonResult.fail("发件地址城市不为空");
            }
//            List<City> cities=cityRepository.findByIsOpen(true);
//            for(City city:cities){
//                if(!city.getCity().equals(sendCity)){
//                    return JsonResult.fail(sendCity+"暂未开通此功能");
//                }
//            }
            if (StringUtil.isEmpty(sendCounty)){
                return JsonResult.fail("发件地址区县不为空");
            }
            if (StringUtil.isEmpty(sendHouseNum)){
                return JsonResult.fail("发件门牌号不为空");
            }
            if (StringUtil.isEmpty(recipientHouseNum)){
                return JsonResult.fail("收件门牌号不为空");
            }
        }
//        List<City> cities=cityRepository.findByIsOpen(true);
//        if(cities.size()==0){
//            return JsonResult.fail("暂无开通城市");
//        }
//        for(City city:cities){
//            if(!city.getCity().equals(sendCity)){
//                return JsonResult.fail(sendCity+"暂未开通此功能");
//            }
//        }
        List<City> cities1=cityRepository.findByCity(sendCity);
        if (cities1.size()<=0){
            return JsonResult.fail(sendCity+"暂未开通此功能");
        }
        if (!cities1.get(0).getIsOpen()){
            return JsonResult.fail(sendCity+"暂未开通此功能");
        }
        List<City> cities2=cityRepository.findByCity(recipientCity);
        if (cities2.size()<=0){
            return JsonResult.fail(recipientCity+"暂未开通此功能");
        }
        if (!cities2.get(0).getIsOpen()){
            return JsonResult.fail(recipientCity+"暂未开通此功能");
        }

//        if(!sendCity.equals("杭州市")&&!sendCity.equals("宁波市")){
//            return JsonResult.fail(sendCity+"暂未开通此功能");
//        }
        if (orderMoney==null){
            return JsonResult.fail("订单金额不为空");
        }
        if (payType==null||payType>2){
            return JsonResult.fail("订单支付方式错误");
        }
        if (orderType==null){
            return JsonResult.fail("订单类型不为空");
        }else if (orderType==1){
            body="镖滴速运--专车送";
        }else{
            body="镖滴速运--货运搬家";
        }

        if (StringUtil.isEmpty(recipientCity)){
            return JsonResult.fail("收件地址城市不为空");
        }
//        List<City> cities=cityRepository.findByIsOpen(true);
//        if(!recipientCity.equals("杭州市")&&!recipientCity.equals("宁波市")){
//            return JsonResult.fail(recipientCity+"暂未开通此功能");
//        }
        if (StringUtil.isEmpty(recipientCounty)){
            return JsonResult.fail("收件地址区县不为空");
        }
        if (StringUtil.isEmpty(orderDistance)){
            return JsonResult.fail("订单路程不为空");
        }
        if (StringUtil.isEmpty(sendPhone)){
            return JsonResult.fail("发件手机号不为空");
        }

        if (StringUtil.isEmpty(sendName)){
            return JsonResult.fail("发件人姓名不为空");
        }

        User user = userRepository.findByUserId(mailId);
        if (user==null){
            return JsonResult.fail("非注册用户");
        }

        if(order.getIsAppointment()==false){
            order.setAppointmentDate(new Date());
        }
        order.setCreateTime(new Date());
        order.setOrderNo(UuId.getOrderNo());
        order.setOrderVersion(1);

        //获取城市id
        Integer cityId = cityRepository.findByCityEquals(order.getSendCity()).getCid();
        PriceConfig pcf = getPriceConfig(Integer.valueOf(String.valueOf(orderType)),cityId);

        Byte orderStatus = 0;
        order.setOrderStatus(orderStatus);
        order.setIsBill(false);
        order.setIsPay(false);
        order.setIsHelp(false);
        if(order.getInsuranceMoney()!=null){
            order.setOrderMoney(orderMoney.subtract(order.getInsuranceMoney()));
        }
        //是否返程及返程费用
//        if(order.getBackMoney()!=null){
//            order.setOrderMoney(orderMoney.subtract(order.getBackMoney()));
//            BigDecimal tempMoney=new BigDecimal(0.4);
//              //计算返程费
//            order.setBackDriverMoney(order.getBackMoney().multiply(tempMoney));
//        }
        BigDecimal weightMoney;
        if(order.getWeight()!=null){
            //PriceConfig priceConfig=priceConfigRepository.findPriceConfigById((int)order.getOrderType());
            int goodWeight=order.getWeight().intValue();
            weightMoney=pcf.getSecondWeightCharge();

            if(goodWeight>=pcf.getFristWeight()){
                BigDecimal tempInsuranceMoney=new BigDecimal(goodWeight-pcf.getFristWeight());
                weightMoney=weightMoney.multiply(tempInsuranceMoney);
            }
            orderMoney=orderMoney.add(weightMoney);
        }

        if(order.getGratuity()!=null){
            orderMoney=orderMoney.add(order.getGratuity());
        }

        order.setDriverOrderMoney(order.getOrderMoney().multiply(new BigDecimal(1).subtract(pcf.getPlatformPro())));
        Order or = orderRepository.save(order);
        logger.info("order1={}",or);
        //调用支付 判断支付方式1--支付宝 2--微信支付 3--账户余额
        if(payType==1){
            //支付宝
            // 实例化具体API对应的request类,类名称和接口名称对应,当前调用接口名称：alipay.trade.app.pay
            AlipayTradeAppPayRequest request = new AlipayTradeAppPayRequest();
            AlipayTradeAppPayModel model = new AlipayTradeAppPayModel();
            model.setBody(body);
            model.setSubject("镖滴速运");
            model.setOutTradeNo(or.getOrderNo());
            model.setTimeoutExpress("120m");
            model.setTotalAmount(String.valueOf(orderMoney));
            model.setProductCode("QUICK_MSECURITY_PAY");
            logger.info("发起了一笔交易:" + model);
            Payorder payOrder = new Payorder();
            // 用户id
            payOrder.setUserid(String.valueOf(mailId));
            // 订单号
            payOrder.setOrderid(or.getOrderNo());
            payOrder.setPaytime(new Date());
            BigDecimal pay = new BigDecimal("100");
            // 交易金额
            payOrder.setPayMoney(orderMoney.multiply(pay).intValue());
            payOrder.setPayway("ali_pay");
            payOrder.setPaytype("APP");
            payOrder.setDealType(1);
            payOrder.setPayMsg("订单支付");
            payorderRepository.save(payOrder); // 保存数据
            request.setBizModel(model);
            request.setNotifyUrl(AlipayUtil.ALIPAY_NOTIFYURL);
            try {
                // 这里和普通的接口调用不同，使用的是sdkExecute
                AlipayTradeAppPayResponse response = AlipayUtil.getAlipayClient().sdkExecute(request);
                return JsonResult.result(response.getBody());

            } catch (AlipayApiException e) {

                logger.error("拉取支付宝交易失败：" + e);

                return JsonResult.busy();
            }

        }else if(payType==2) {
            //微信支付
            WXPay.initSDKConfiguration(weixinPayProperties.getKey(), weixinPayProperties.getAppid(), weixinPayProperties.getMchid(), "",
                    weixinPayProperties.getCertpath(), weixinPayProperties.getMchid());
            Configure.setNotifyUrl(weixinPayProperties.getNotifyUrl());
            int fee = orderMoney.multiply(new BigDecimal(100)).intValue();
            Map<String, Object> result = new HashMap();
            UnifiedorderReqData reqData = new UnifiedorderReqData(or.getOrderNo(), fee, body, ip, "APP", "", "", "");
            try {
                result = execWeixinPraypay(reqData,mailId,"订单支付");
                if ("OK".equals(result.get("code"))) {
                    String prepayId = (String) result.get("prepay_id");
                    Map<String, String> returnMap = new HashMap(7);
                    returnMap.put("appid", weixinPayProperties.getAppid());
                    returnMap.put("partnerid", weixinPayProperties.getMchid());
                    returnMap.put("prepayid", prepayId);
                    returnMap.put("package", "Sign=WXPay");
                    returnMap.put("noncestr", RandomStringGenerator.getRandomStringByLength(16));
                    returnMap.put("timestamp", "" + (int) (System.currentTimeMillis() / 1000));
                    returnMap.put("sign", Signature.getSign(returnMap));

                    return JsonResult.success(returnMap);

                }
            } catch (Exception e) {
                e.printStackTrace();
                result.put("msg", "发生异常:" + e.getMessage());
            }
            return JsonResult.fail((String) result.get("msg"));

        }else {
            BigDecimal balance = user.getBalance().subtract(orderMoney);
            int index = balance.compareTo(BigDecimal.ZERO);
            if (index==-1){
                return JsonResult.fail("用户余额不足");
            }else {
                Date date = new Date();
                user.setBalance(balance);
                userRepository.updateUserByIdAndVersion(user.getUserVersion(),false,user.getReceiveCount(),balance,mailId);
                or.setPayTime(date);
                or.setIsPay(true);
                or.setPayType(Byte.valueOf("3"));
                orderRepository.save(or);
                Payorder payOrder = new Payorder();
                // 用户id
                payOrder.setUserid(String.valueOf(mailId));
                // 订单号
                payOrder.setOrderid(or.getOrderNo());
                payOrder.setPaytime(date);
                BigDecimal pay = new BigDecimal("100");
                // 交易金额
                payOrder.setPayMoney(orderMoney.multiply(pay).intValue());
                payOrder.setPayway("balance");
                payOrder.setPaytype("APP");
                payOrder.setDealType(1);
                payOrder.setPaystatus("SUCCESS");
                payOrder.setPayMsg("订单支付");
                payorderRepository.save(payOrder); // 保存数据
                new Thread (new Runnable(){
                    @Override
                    public void run(){
                        //异步逻辑
                        pushAllDriver(sendLongitude,sendLatitude,or);
                    }
                }).start();
                return JsonResult.success("订单支付成功");
            }
        }

    }


    @Transactional
    public JsonResult saveHelpOrder(HelpOrder helpOrder){
        try{
            //订单号
            String orderNo=helpOrder.getOrderNo();

            Order order=orderRepository.findByOrderNo(orderNo);



            if(order==null){
                return JsonResult.fail("查无此单");
            }
            Byte status=2;

            List<HelpOrder> helpOrderList=helpOrderRepository.findAllByOrderNoAndHelpOrderStatusNot(orderNo,status);
            if(helpOrderList.size()>0){
                return JsonResult.fail("此订单已是求助单，无法再次求助");
            }
            //接单人id
            Integer receiveId=order.getReceiveId();
            //订单总距离
            String distance=order.getOrderDistance();
            //求助距离
            String helperDistance=helpOrder.getHelperDistance();
            //求助原因
            String helpReasion=helpOrder.getHelpReasion();
            //发起求助人经度
            String helpLatitude=helpOrder.getHelpLatitude();
            //发起求助人纬度
            String helpLongitude=helpOrder.getHelpLongitude();
            //求助地址城市
            String helpCity=helpOrder.getHelpCity();
            //求助地址县区
            String helpCounty=helpOrder.getHelpCounty();
            //发起求助人地址详细
            String helpAddress=helpOrder.getHelpAddress();
            if(TextUtils.isEmpty(orderNo)){
                return JsonResult.fail("此订单是未接定单，无法求助");
            }
            if(receiveId==null){
                return JsonResult.fail("发起人id为空");
            }
            if(helpLatitude==null){
                return JsonResult.fail("发起求助人经度为空");
            }
            if(helpLongitude==null){
                return JsonResult.fail("发起求助人纬度为空");
            }
            if(TextUtils.isEmpty(helpReasion)){
                return JsonResult.fail("求助单原因为空，无法求助");
            }
            if(distance.equals("")){
                return JsonResult.fail("求助单距离为空，无法求助");
            }
            if(TextUtils.isEmpty(helpCity)){
                return JsonResult.fail("求助地址城市为空，无法求助");
            }
            if(TextUtils.isEmpty(helpCounty)){
                return JsonResult.fail("求助地址县区为空，无法求助");
            }
            if(TextUtils.isEmpty(helpAddress)){
                return JsonResult.fail("求助单详细地址为空，无法求助");
            }
            helpOrder.setHelpReasion(helpReasion);
            helpOrder.setHelpStartMoney(order.getDriverOrderMoney());
            helpOrder.setHelpTime(new Date());
            BigDecimal sumOrderMoney=order.getDriverOrderMoney();
            //计算价格
            Integer driverState=1;
            Driver driver=driverRepository.findByDriverStateAndUser_UserId(driverState,receiveId).get(0);
            if(driver.getIsFiveHundred()!=null&&driver.getIsFiveHundred()){
                sumOrderMoney=order.getOrderMoney();
            }

//            BigDecimal distance = new BigDecimal(order.getDistance());
//            BigDecimal avgMoney=sumOrderMoney.divide(distance,1,BigDecimal.ROUND_UP);
//            //新司机订单金额
//            BigDecimal helperMoney=avgMoney.multiply(avgMoney);
//            //事故司机订单金额
//            BigDecimal newDriverMoney=sumOrderMoney.subtract(helperMoney);
            BigDecimal bigDecimal=new BigDecimal(10);
            //价格28分
            BigDecimal avgMoney=sumOrderMoney.divide(bigDecimal,2);
            BigDecimal eightPersent=new BigDecimal(8);

            //新司机订单金额
            BigDecimal helperMoney=avgMoney.multiply(eightPersent);
            //事故司机订单金额
            BigDecimal newDriverMoney=sumOrderMoney.subtract(helperMoney);
            helpOrder.setHelperOrderMoney(helperMoney);
            helpOrder.setHelpOrderMoney(newDriverMoney);
            helpOrder.setHelpId(receiveId);
            helpOrder.setHelpTime(new Date());
            helpOrder.setHelpRecipientCity(order.getRecipientCity());
            helpOrder.setHelpRecipientCounty(order.getRecipientCounty());
            helpOrder.setHelpRecipientAddress(order.getRecipientAddress());
            helpOrder.setHelpRecipientName(order.getRecipientName());
            helpOrder.setHelpRecipientPhone(order.getRecipientPhone());
            helpOrder.setHelpRecipientHouseNum(order.getRecipientHouseNum());
            if(!TextUtils.isEmpty(order.getGoodsPicture1())){
                helpOrder.setHelpGoodsPicture1(order.getGoodsPicture1());
            }
            if(!TextUtils.isEmpty(order.getGoodsPicture2())){
                helpOrder.setHelpGoodsPicture2(order.getGoodsPicture2());
            }
            if(!TextUtils.isEmpty(order.getGoodsPicture3())){
                helpOrder.setHelpGoodsPicture3(order.getGoodsPicture3());
            }
            Byte helpOrderStatus=0;
            helpOrder.setHelpOrderStatus(helpOrderStatus);
            helpOrder.setHelpOrderVersion(1);
            helpOrder.setHelpOrderType(order.getOrderType());
            order.setIsHelp(true);
            orderRepository.save(order);

            HelpOrder newHelpOrder=helpOrderRepository.save(helpOrder);
            User help=userRepository.findByUserId(helpOrder.getHelpId());
            try{
                int res = JpushClientUtil.sendToRegistrationId(help.getRegistrationId(),
                        "您的求助单创建成功", "订单通知", "订单通知",
                        "1");
                Push push=new Push();
                push.setUserId(help.getUserId());
                push.setPushContent("您的求助单创建成功");
                push.setPushUserType(1);
                push.setPushType(1);
                push.setPushStatus(0);
                push.setCreateTime(new Date());
                pushRepository.save(push);
                if (res!=1){
                    JsonResult.fail("极光推送失败");
                }
            }catch (Exception e){
                logger.error("极光推送失败");
            }
            try {
                new Thread (new Runnable(){
                    @Override
                    public void run(){
                        //异步逻辑
                        pushAllHelperDriver(helpLongitude,helpLatitude,helpOrder,order.getMailId());
                    }
                }).start();

            } catch (Exception e) {

                logger.error("司机推送失败：" + e);

                return JsonResult.busy();
            }
            return JsonResult.result(newHelpOrder);

        }catch (Exception e){
            logger.error("创建求助单失败"+e);
            return JsonResult.fail("创建求助单失败");
        }

    }

    @Transactional
    public JsonResult robHelpOrder(HelpOrder helpOrder){
            //此单为求助单

            int id=helpOrder.getId();
            //接单人id
            Integer helperId = helpOrder.getHelperId();
            //接单人经度
            String helperLongitude = helpOrder.getHelperLongitude();
            //接单人纬度
            String helperLatitude = helpOrder.getHelperLatitude();
            //接单人详细地址
            String helperAddress=helpOrder.getHelperAddress();
            String orderNo=helpOrder.getOrderNo();
            String helperCounty=helpOrder.getHelperCounty();
            String helperCity=helpOrder.getHelperCity();
            Integer helpOrderVersion=helpOrder.getHelpOrderVersion();

            if(orderNo==null){
                return JsonResult.fail("订单id不能为空");
            }
            //求助单接单时间
            Date helpReceiveTime = new Date();
            Order order=orderRepository.findByOrderNo(orderNo);
            //寄件人
            Integer mailId = order.getMailId();
            Integer orderVersion = helpOrder.getHelpOrderVersion();
//            if (id == null) {
//                return JsonResult.fail("求助单id不能为空");
//            }
            if (helperAddress == null) {
                return JsonResult.fail("帮助人详细地址不能为空");
            }
            if (helperId == null) {
                return JsonResult.fail("接单人id不能为空");
            }
            if (helperCounty == null) {
                return JsonResult.fail("帮助人地址不能为空");
            }
            if (helpOrderVersion == null) {
                return JsonResult.fail("版本控制不能为空");
            }
            if (helperCity == null) {
                return JsonResult.fail("帮助人地址城市");
            }
            if (helperLongitude == null) {
                return JsonResult.fail("接单人经度不能为空");
            }
            if (helperLatitude == null) {
                return JsonResult.fail("接单人纬度不能为空");
            }
            if (mailId == null) {
                return JsonResult.fail("寄件用户ID不为空");
            }
//            if (orderVersion == null) {
//                return JsonResult.fail("订单版本不为空");
//            }
            if (orderNo == null || "".equals(orderNo)) {
                return JsonResult.fail("订单号ID不为空");
            }

            //判断接单人是否为注册车主
            User user = userRepository.findByUserId(helperId);
            if (user == null) {
                return JsonResult.fail("非注册用户");
            }
            if (!user.getIsDriver()) {
                return JsonResult.fail("非认证车主");
            }
            if (user.getReceiveCount() > 2) {
                return JsonResult.fail("您进行中的订单不能超过三单");
            }
            User mailUser = userRepository.findByUserId(mailId);
            if (mailUser == null) {
                return JsonResult.fail("无此寄件用户");
            }
            //根据订单号和版本查订单，判断是否已被接单
            HelpOrder or = helpOrderRepository.findByIdAndHelpOrderVersion(id, orderVersion);
            if (or == null) {
                return JsonResult.fail("订单已被别人抢先接单");
            }

            if (or.getHelperId()!=null){
                return JsonResult.fail("订单已被别人抢先接单");
            }else {
                //判断支付时间是否为空，以此来判断是否为已支付成功的订单
                if(or.getHelpOrderStatus()!=0){
                    return JsonResult.fail("此订单非进行中订单");
                }
                //接单人经度
                //接单人纬度
                //求助单接单时间
                HelpOrder tempHelpOrder=helpOrderRepository.findById(id).get();
                tempHelpOrder.setHelperId(helperId);
                tempHelpOrder.setHelperLatitude(helperLatitude);
                tempHelpOrder.setHelperLongitude(helperLongitude);
                tempHelpOrder.setHelpReceiveTime(helpReceiveTime);
                tempHelpOrder.setHelpOrderVersion(2);
                tempHelpOrder.setHelpReceiveTime(new Date());
                HelpOrder newHelpOrder=helpOrderRepository.save(tempHelpOrder);

                if (newHelpOrder!=null){
                    //更新接单司机的单数
                    user.setReceiveCount(user.getReceiveCount()+1);
                    userRepository.save(user);
                    try{
                        User helper=userRepository.findByUserId(helperId);
                        int res = JpushClientUtil.sendToRegistrationId(helper.getRegistrationId(),
                                "求助单接单成功", "订单通知", "订单通知",
                                "1");
                        Push push=new Push();
                        push.setUserId(helper.getUserId());
                        push.setPushContent("求助单接单成功");
                        push.setPushUserType(1);
                        push.setPushType(1);
                        push.setPushStatus(0);
                        push.setCreateTime(new Date());
                        pushRepository.save(push);
                        if (res!=1){
                            JsonResult.fail("极光推送失败");
                        }
                    }catch (Exception e){
                        logger.error("极光推送失败");
                    }
                    return JsonResult.success("抢单成功");
                }else {
                    return JsonResult.fail("抢单失败");
                }
            }

    }

    @Transactional
    public JsonResult robOrder(Order order){

        Integer receiveId = order.getReceiveId();
        String orderNo = order.getOrderNo();
        Integer orderVersion = order.getOrderVersion();
        Integer mailId = order.getMailId();
        String receiveCity = order.getReceiveCity();
        String receiveCounty = order.getReceiveCounty();
        String receiveAddress = order.getReceiveAddress();
        String singleLongitude=order.getSingleLongitude();
        String singleLatitudes=order.getSingleLatitudes();
        if (singleLongitude==null){
            return JsonResult.fail("司机经度不能为空");
        }
        if (singleLatitudes==null){
            return JsonResult.fail("司机纬度不能为空");
        }
        if (receiveId==null){
            return JsonResult.fail("接单用户ID不为空");
        }
        if (mailId==null){
            return JsonResult.fail("寄件用户ID不为空");
        }
        if (orderVersion==null){
            return JsonResult.fail("订单版本不为空");
        }
        if (orderNo==null||"".equals(orderNo)){
            return JsonResult.fail("订单号ID不为空");
        }
        if (StringUtil.isEmpty(receiveCity)){
            return JsonResult.fail("接单时地址城市不为空");
        }
        if (StringUtil.isEmpty(receiveCounty)){
            return JsonResult.fail("接单时地址区县不为空");
        }
        if (StringUtil.isEmpty(receiveAddress)){
            return JsonResult.fail("接单时地址详细不为空");
        }
        //判断接单人是否为注册车主
        User user = userRepository.findByUserId(receiveId);
        if (user==null){
            return JsonResult.fail("非注册用户");
        }
        if (!user.getIsDriver()){
            return JsonResult.fail("非认证车主");
        }
        if(user.getReceiveCount()>2){
            return JsonResult.fail("您进行中的订单不能超过三单");
        }
        User mailUser = userRepository.findByUserId(mailId);
        if(mailUser==null){
            return JsonResult.fail("无此寄件用户");
        }
        //根据订单号和版本查订单，判断是否已被接单
        Order or = orderRepository.findByOrderNoAndOrderVersion(orderNo,orderVersion);
        if (or==null){
            return JsonResult.fail("订单已被别人抢先接单");
        }
        if(or.getOrderStatus()==2){
            return JsonResult.fail("该订单已取消");
        }
        if (or.getReceiveId()!=null){
            return JsonResult.fail("订单已被别人抢先接单");
        }else {
            //判断支付时间是否为空，以此来判断是否为已支付成功的订单
            if(or.getPayTime()==null){
                return JsonResult.fail("此订单未支付成功");
            }
            if(or.getOrderStatus()!=0){
                return JsonResult.fail("此订单非进行中订单");
            }
            logger.info("orderVersion={}",orderVersion);
            logger.info("receiveId={}",receiveId);
            logger.info("orderNo={}",orderNo);

            int r = orderRepository.updateOrderByNoAndVersion(receiveCity,receiveCounty,receiveAddress,orderVersion,receiveId,new Date(),orderNo,singleLongitude,singleLatitudes);
            logger.info("r={}",r);
            if (r==1){
                //更新接单司机的单数
                user.setReceiveCount(user.getReceiveCount()+1);
                userRepository.save(user);
                //更新发件人首单
                User u = userRepository.findByUserId(or.getMailId());
                u.setIsFrist(false);
                userRepository.save(u);
                try{
                    int res = JpushClientUtil.sendToRegistrationId(mailUser.getRegistrationId(),
                            "您订单号为" + or.getOrderNo() + "的订单接单成功", "订单通知", "订单通知",
                            "1");
                    Push push=new Push();
                    push.setUserId(mailUser.getUserId());
                    push.setPushContent("您订单号为" + or.getOrderNo() + "的订单接单成功");
                    push.setCreateTime(new Date());
                    push.setPushUserType(1);
                    push.setPushType(1);
                    push.setPushStatus(0);
                    pushRepository.save(push);
                    if (r!=1){
                        JsonResult.fail("极光推送失败");
                    }
                }catch (Exception e){
                    logger.error("极光推送失败");
                }
                return JsonResult.success("抢单成功");
            }else {
                return JsonResult.fail("抢单失败");
            }
        }
    }


    @Transactional
    public JsonResult cancelHelpOrder(HelpOrder helpOrder){
//           Integer orderVersion=helpOrder.getHelpOrderVersion();
//           String helperId=helpOrder.getOrderNo();//陈
           Integer helperId=helpOrder.getHelperId();//黄
           Integer id = helpOrder.getId();
           String orderNo = helpOrder.getOrderNo();
           Order order=orderRepository.findByOrderNo(orderNo);
           User help=userRepository.findByUserId(helpOrder.getHelpId());

           if (helperId==null){
               return JsonResult.fail("用户ID不为空");
           }
           if (id==null){
            return JsonResult.fail("求助单id不为空");
           }
           if (orderNo==null||"".equals(orderNo)){
               return JsonResult.fail("订单号ID不为空");
           }
           HelpOrder helpOrderList=helpOrderRepository.findById(id).get();
           if(helpOrderList.getHelpReceiveTime()!=null){
               return JsonResult.fail("司机已接单，无法取消");
           }
        try{
           Byte newStatus=2;
           helpOrderList.setHelpOrderStatus(newStatus);
           helpOrderList.setHelpTime(null);
           helpOrderList.setHelpReceiveTime(null);
           helpOrderList.setHelperId(null);
           helpOrderRepository.save(helpOrderList);
           order.setIsHelp(false);
           Order or=orderRepository.save(order);
            if(or.getReceiveId()!=null){
                User receiver = userRepository.findByUserId(or.getReceiveId());
                if (receiver!=null){
                    userRepository.updateUserByIdAndVersion(receiver.getUserVersion(),false,
                            receiver.getReceiveCount()-1,receiver.getBalance(),or.getReceiveId());
                }else {
                    return JsonResult.fail("接单司机查询无结果");
                }
            }
       }catch (Exception e){
            return JsonResult.fail("订单取消失败");
       }


        try {
            JpushClientUtil.sendToRegistrationId(help.getRegistrationId(),
                    "您的求助订单取消成功", "通知", "通知",
                    "1");
            Push push=new Push();
            push.setUserId(help.getUserId());
            push.setPushContent("您的求助订单取消成功");
            push.setCreateTime(new Date());
            push.setPushUserType(1);
            push.setPushType(1);
            push.setPushStatus(0);
            pushRepository.save(push);
        }catch (Exception e){
//            return JsonResult.success("订单取消成功,但极光推送失败");
            return JsonResult.success("订单取消成功");//黄
        }
        return JsonResult.success("求助订单取消成功");

    }


    @Transactional
    public JsonResult cancelOrder(Order order){
        Integer mailId = order.getMailId();
        String orderNo = order.getOrderNo();
        if (mailId==null){
            return JsonResult.fail("用户ID不为空");
        }
        if (orderNo==null||"".equals(orderNo)){
            return JsonResult.fail("订单号ID不为空");
        }
        User user = userRepository.findByUserId(mailId);
        String registrationId = user.getRegistrationId();
        Order or = orderRepository.findByOrderNo(orderNo);
        Payorder payorder = payorderRepository.findByOrderid(orderNo);
        if (payorder==null){
            return JsonResult.fail("无此订单付款记录");
        }
        if (or == null){
            return JsonResult.fail("无此订单");
        }else {
            if(or.getOrderStatus()!=0||or.getSignTime()!=null){
                return JsonResult.fail("此订单为不可取消订单");
            }
            if(!mailId.equals(or.getMailId())){
                return JsonResult.fail("用户ID不一致");
            }

            //退款金额
            BigDecimal refundAmount=or.getOrderMoney();

            //获取城市id
            Integer cityId = cityRepository.findByCityEquals(or.getSendCity()).getCid();
            PriceConfig pcf = getPriceConfig(Integer.valueOf(String.valueOf(or.getOrderType())),cityId);
            //逻辑判断是否扣钱
            //情况一：未接单情况，不扣钱
            //情况二：已接单但不超过5分钟，不扣钱
            if(or.getReceiveId()!=null&&or.getReceiveTime()!=null){
                Date now = new Date();
                Date receiveTime = or.getReceiveTime();
                long tm = now.getTime() - receiveTime.getTime();
                long ct = Integer.parseInt(cancelTime)*60000;
                logger.info("receiveTime={}",receiveTime.getTime());
                logger.info("tm={}",tm);
                logger.info("ct={}",ct);
                logger.info("cancelTime={}",cancelTime);
                //情况三：已接单并且已超过5分钟，扣钱5元  cancelTime deductMoney
                if(tm>ct){
                    logger.info("操过5分钟订单【{}】",JSON.toJSONString(or));
                    //refundAmount = or.getOrderMoney().subtract(pcf.getDeductMoney());
                }
            }
            if(or.getPayType()==1){
                //alipay包装参数
                AlipayTradeRefundModel model = new AlipayTradeRefundModel();
                // 商户订单号
                model.setOutTradeNo(payorder.getOrderid());
                // 支付宝订单号
                model.setTradeNo(payorder.getThriedTraidNo());
                model.setRefundAmount(refundAmount+"");
                model.setRefundReason("用户取消订单退款");
                logger.info("model={}",model.toString());
                //支付宝退款
                boolean boo = tradeRefund(model);
                if (boo){
                    Payorder p = new Payorder();
                    p.setOrderid(payorder.getOrderid());
                    p.setUserid(String.valueOf(mailId));
                    // 订单号
                    p.setPaytime(new Date());
                    BigDecimal pay = new BigDecimal("100");
                    // 交易金额
                    p.setPayMoney(refundAmount.multiply(pay).intValue());
                    p.setPayway("ali_pay");
                    p.setPaytype("APP");
                    p.setDealType(5);
                    p.setPaystatus("SUCCESS");
                    p.setPayMsg("订单退款");
                    payorderRepository.save(p); // 保存数据
                    Byte orderStatus = 2;
                    or.setOrderStatus(orderStatus);
                    orderRepository.save(or);
                    if(or.getReceiveId()!=null){
                        User receiver = userRepository.findByUserId(or.getReceiveId());
                        if (receiver!=null){
                            userRepository.updateUserByIdAndVersion(receiver.getUserVersion(),false,
                                    receiver.getReceiveCount()-1,receiver.getBalance(),or.getReceiveId());
                        }else {
                            return JsonResult.fail("接单司机查询无结果");
                        }
                    }
                    try {
                        JpushClientUtil.sendToRegistrationId(registrationId,
                                "您订单号为" + or.getOrderNo() + "的订单退款成功", "退款通知", "退款通知",
                                "0");
                        Push push=new Push();
                        push.setUserId(user.getUserId());
                        push.setPushContent("您订单号为" + or.getOrderNo() + "的订单退款成功");
                        push.setCreateTime(new Date());
                        push.setPushUserType(0);
                        push.setPushType(1);
                        push.setPushStatus(0);
                        pushRepository.save(push);

                    }catch (Exception e){
                        return JsonResult.success("订单退款成功,但极光推送失败");
                    }
                    return JsonResult.success("订单退款成功");
                }else {
                    return JsonResult.fail("订单退款失败");
                }
            }else if(or.getPayType()==2){
                //微信退款
                return  refundOrder(or,refundAmount+"",payorder,registrationId);
            }else {
                BigDecimal balance = or.getOrderMoney().add(user.getBalance());
                userRepository.updateUserByIdAndVersion(user.getUserVersion(),false,user.getReceiveCount(),balance,mailId);
                Payorder p = new Payorder();
                p.setOrderid(payorder.getOrderid());
                p.setUserid(String.valueOf(mailId));
                // 订单号
                p.setPaytime(new Date());
                BigDecimal pay = new BigDecimal("100");
                // 交易金额
                p.setPayMoney(refundAmount.multiply(pay).intValue());
                p.setPayway("balance");
                p.setPaytype("APP");
                p.setDealType(5);
                p.setPaystatus("SUCCESS");
                p.setPayMsg("订单退款");
                payorderRepository.save(p); // 保存数据

                Byte orderStatus = 2;
                or.setOrderStatus(orderStatus);
                orderRepository.save(or);
                if(or.getReceiveId()!=null){
                    User receiver = userRepository.findByUserId(or.getReceiveId());
                    if (receiver!=null){
                        userRepository.updateUserByIdAndVersion(receiver.getUserVersion(),false,
                                receiver.getReceiveCount()-1,receiver.getBalance(),or.getReceiveId());
                    }else {
                        return JsonResult.fail("接单司机查询无结果");
                    }
                }
                try {
                    if(or.getReceiveId()!=null){
                        User receiver = userRepository.findByUserId(or.getReceiveId());
                        if(receiver.getRegistrationId()!=null){
                            JpushClientUtil.sendToRegistrationId(receiver.getRegistrationId(),
                                    "您接的订单号为" + or.getOrderNo() + "的订单已被用户取消", "通知", "通知",
                                    "1");
                        }
                        Push push=new Push();
                        push.setUserId(receiver.getUserId());
                        push.setPushContent("您接的订单号为" + or.getOrderNo() + "的订单已被用户取消");
                        push.setCreateTime(new Date());
                        push.setPushUserType(1);
                        push.setPushType(1);
                        push.setPushStatus(0);
                        pushRepository.save(push);
                    }
                    JpushClientUtil.sendToRegistrationId(registrationId,
                            "您订单号为" + or.getOrderNo() + "的订单退款成功", "退款通知", "退款通知",
                            "0");
                    Push push=new Push();
                    push.setUserId(user.getUserId());
                    push.setPushContent("您订单号为" + or.getOrderNo() + "的订单退款成功");
                    push.setCreateTime(new Date());
                    push.setPushUserType(0);
                    push.setPushType(1);
                    push.setPushStatus(0);
                    pushRepository.save(push);
                }catch (Exception e){
                    logger.info("极光推送失败");
                }

                return JsonResult.success("订单退款成功");
            }
        }
    }

    @Transactional
    public JsonResult helpDriverSignAndComplete(HelpOrder helpOrder) throws Exception {

        Integer id=helpOrder.getId();
        String helperLongitude = helpOrder.getHelperLongitude();
        String helperLatitude = helpOrder.getHelperLatitude();

        String orderNo = helpOrder.getOrderNo();
        Integer driverButton = helpOrder.getDriverButton();
        if (driverButton==null){
            return JsonResult.fail("司机点击按钮类型不为空");
        }
        if (orderNo==null||"".equals(orderNo)){
            return JsonResult.fail("订单号ID不为空");
        }
        if (StringUtil.isEmpty(helperLongitude)||StringUtil.isEmpty(helperLatitude)){
            return JsonResult.fail("司机经纬度不为空");
        }
        HelpOrder helpOrder1=helpOrderRepository.findById(id).get();
        Integer helperId = helpOrder1.getHelperId();
        Integer helpId=helpOrder1.getHelpId();
        HelpOrder or = helpOrderRepository.findById(id).orElse(null);
        Order order=orderRepository.findByOrderNo(or.getOrderNo());
        if(or.getHelperId()==null){
            return JsonResult.fail("操作失败！");
        }
        if(!helperId.equals(or.getHelperId())){
            return JsonResult.fail("接单者ID不一致");
        }
        Double dis;
        if (driverButton==1){
            dis = LocationUtils.getDistance(Double.parseDouble(helperLatitude),Double.parseDouble(helperLongitude),
                    Double.parseDouble(or.getHelpLatitude()),Double.parseDouble(or.getHelpLongitude()));
            logger.info("dis={}",dis+"");
//            if (dis>distance){
//                return JsonResult.fail("不在签到范围内");
//            }
            or.setHelpSignTime(new Date());
            if(or.getHelpOrderStatus()==2){
                return JsonResult.fail("该订单已经取消，不能签到");
            }
            helpOrderRepository.save(or);
            return JsonResult.success("操作成功");
        }else if(driverButton==2){
            dis = LocationUtils.getDistance(Double.parseDouble(helperLatitude),Double.parseDouble(helperLongitude),
                    Double.parseDouble(order.getRecipientLatitude()),Double.parseDouble(order.getRecipientLongitude()));
            logger.info("dis={}",dis+"");
//            if (dis>distance){
//                return JsonResult.fail("不在完成范围内");
//            }
            or.setHelpCompleteTime(new Date());
            Byte status = 1;
            or.setHelpOrderStatus(status);
            order.setOrderStatus(status);
            order.setCompleteTime(new Date());
            orderRepository.save(order);

            //更新用户余额及接单数
            User user = userRepository.findByUserId(helperId);
            User helpUser=userRepository.findByUserId(helpId);
            Integer receiveCount = user.getReceiveCount()-1;
            //PriceConfig pcf = priceConfigRepository.getOne(1);
            BigDecimal helpBlance = helpUser.getBalance().add(or.getHelpOrderMoney());
            BigDecimal helperBlance=user.getBalance().add(or.getHelperOrderMoney());
            logger.info("balance={}",helpBlance);
            logger.info("balance={}",helperBlance);
            int r = userRepository.updateUserByIdAndVersion(helpUser.getUserVersion(),false,receiveCount,helpBlance,helpId);
            int r2 = userRepository.updateUserByIdAndVersion(user.getUserVersion(),false,receiveCount,helperBlance,helperId);
            if (r+r2>1){
                Payorder payorder = new Payorder();
                payorder.setUserid(String.valueOf(or.getHelpId()));
                payorder.setPayMoney((or.getHelpOrderMoney()).multiply(new BigDecimal(100)).intValue());
                payorder.setPaytime(new Date());
                payorder.setDealType(2);
                payorder.setOrderid(or.getOrderNo());
                payorder.setPayMsg("车主收入");
                payorder.setPaystatus("SUCCESS");
                payorderRepository.save(payorder);
                Payorder payorder2 = new Payorder();
                payorder2.setUserid(String.valueOf(or.getHelperId()));
                payorder2.setPayMoney((or.getHelperOrderMoney()).multiply(new BigDecimal(100)).intValue());
                payorder2.setPaytime(new Date());
                payorder2.setDealType(2);
                payorder2.setOrderid(or.getOrderNo());
                payorder2.setPayMsg("车主收入");
                payorder2.setPaystatus("SUCCESS");
                payorderRepository.save(payorder2);
                return JsonResult.success("操作成功");
            }else {
                throw new Exception("用户账户更新异常");
            }

        }else {
            return JsonResult.fail("司机点击按钮类型错误");
        }
    }

    @Transactional
    public JsonResult driverSignAndComplete(Order order) throws Exception {
        String driverLongitude = order.getDriverLongitude();
        String driverLatitude = order.getDriverLatitude();
        Integer receiveId = order.getReceiveId();
        String orderNo = order.getOrderNo();
        Integer driverButton = order.getDriverButton();

        if (receiveId==null){
            return JsonResult.fail("接单者ID不为空");
        }
        if (driverButton==null){
            return JsonResult.fail("司机点击按钮类型不为空");
        }
        if (orderNo==null||"".equals(orderNo)){
            return JsonResult.fail("订单号ID不为空");
        }
        if (StringUtil.isEmpty(driverLongitude)||StringUtil.isEmpty(driverLatitude)){
            return JsonResult.fail("司机经纬度不为空");
        }

        Order or = orderRepository.findByOrderNo(orderNo);
        if(!or.getIsHelp()){
            if(!receiveId.equals(or.getReceiveId())){
                return JsonResult.fail("接单者ID不一致");
            }
        }

        double dis;
        if (driverButton==1){
            dis = LocationUtils.getDistance(Double.parseDouble(driverLatitude),Double.parseDouble(driverLongitude),
                    Double.parseDouble(or.getSendLatitude()),Double.parseDouble(or.getSendLongitude()));
            logger.info("dis={}",dis+"");
//            if (dis>distance){
//                return JsonResult.fail("不在签到范围内");
//            }
            if(or.getOrderStatus()==2){
                return JsonResult.fail("该订单已经取消，不能签到");
            }
            if(or.getIsAppointment()){
                Date appointmentDate=or.getAppointmentDate();
                Date date=new Date();
                long nd = 1000 * 24 * 60 * 60;
                long nh = 1000 * 60 * 60;
                long nm = 1000 * 60;
                // long ns = 1000;
                // 获得两个时间的毫秒时间差异
                long diff = appointmentDate.getTime() - date.getTime();
                // 计算差多少天
                long day = diff / nd;
                // 计算差多少小时
                long hour = diff % nd / nh;
                // 计算差多少分钟
                long min = diff % nd % nh / nm;
                // 计算差多少秒//输出结果
                if(day>0||hour>=2){
                    return JsonResult.fail("不能提前两小时签到");
                }
            }
            or.setSignTime(new Date());
            orderRepository.save(or);
            return JsonResult.success("操作成功");
        }else if(driverButton==2){
            //结束按钮
            dis = LocationUtils.getDistance(Double.parseDouble(driverLatitude),Double.parseDouble(driverLongitude),
                    Double.parseDouble(or.getRecipientLatitude()),Double.parseDouble(or.getRecipientLongitude()));
            logger.info("dis={}",dis+"");
//            if (dis>distance){
//                return JsonResult.fail("不在完成范围内");
//            }
            or.setCompleteTime(new Date());
            Byte status = 1;
            or.setOrderStatus(status);
            or.setCompleteTime(new Date());
            orderRepository.save(or);
            //更新用户余额及接单数
            User user = userRepository.findByUserId(receiveId);
            Integer driverState=1;
            Driver driver=driverRepository.findByDriverStateAndUser_UserId(driverState,user.getUserId()).get(0);
            if(driver.getIsFiveHundred()!=null&&driver.getIsFiveHundred()){
                or.setDriverOrderMoney(or.getOrderMoney());
            }
            Integer receiveCount = user.getReceiveCount()-1;
            //获取城市id
            Integer cityId = cityRepository.findByCityEquals(or.getSendCity()).getCid();
            PriceConfig pcf = getPriceConfig(Integer.valueOf(String.valueOf(or.getOrderType())),cityId);
            BigDecimal balance;
            if(driver.getIsFiveHundred()!=null&&driver.getIsFiveHundred()){
                balance = user.getBalance().add(or.getOrderMoney());
            }else{
                balance = user.getBalance().add(or.getOrderMoney().multiply(new BigDecimal(1).subtract(pcf.getPlatformPro())));
            }

            logger.info("balance={}",balance);
            int r = userRepository.updateUserByIdAndVersion(user.getUserVersion(),false,receiveCount,balance,receiveId);
            if (r==1){
                if(driver.getIsFiveHundred()!=null&&driver.getIsFiveHundred()){
                    or.setDriverOrderMoney(or.getOrderMoney());
                }
                Payorder payorder = new Payorder();
                payorder.setUserid(String.valueOf(or.getReceiveId()));
                payorder.setPayMoney((or.getDriverOrderMoney()).multiply(new BigDecimal(100)).intValue());
                payorder.setPaytime(new Date());
                payorder.setDealType(2);
                payorder.setOrderid(or.getOrderNo());
                payorder.setPayMsg("车主收入");
                payorder.setPaystatus("SUCCESS");
                payorderRepository.save(payorder);
                List<Invitation> invitations = invitationRepository.findByInvitationUserId(driver.getUser().getUserId());
                if(invitations.size()>0){
                    if(!invitations.get(0).getIsFinish()){
                        Payorder payorder1 = new Payorder();
                        payorder1.setUserid(String.valueOf(invitations.get(0).getUserId()));
                        payorder1.setPayMoney((new BigDecimal(5).multiply(new BigDecimal(100)).intValue()));
                        payorder1.setPaytime(new Date());
                        payorder1.setDealType(6);
                        payorder1.setOrderid(or.getOrderNo());
                        payorder1.setPayMsg("邀请收入");
                        payorder1.setPaystatus("SUCCESS");
                        payorderRepository.save(payorder1);
                        User user1=userRepository.findByUserId(Integer.parseInt(payorder1.getUserid()));
                        user1.setBalance(user1.getBalance().add(new BigDecimal(5)));
                        userRepository.save(user1);
                        Invitation invitation=invitations.get(0);
                        invitation.setIsFinish(true);
                        invitationRepository.save(invitation);
                    }
                }
                return JsonResult.success("操作成功");
            }else {
                throw new Exception("用户账户更新异常");
            }
        }
//        else if(driverButton==3){
            //返程按钮
//            or.setBackTime(new Date());
//            orderRepository.save(or);
//            User user = userRepository.findByUserId(receiveId);
//            Integer driverState=1;
//            Driver driver=driverRepository.findByDriverStateAndUser_UserId(driverState,user.getUserId()).get(0);
//            BigDecimal balance;
//            PriceConfig pcf = priceConfigRepository.getOne(1);
//            if(driver.getIsFiveHundred()!=null&&driver.getIsFiveHundred()){
//                balance = user.getBalance().add(or.getBackMoney());
//            }else{
//                balance = user.getBalance().add(or.getBackMoney().multiply(new BigDecimal(1).subtract(pcf.getPlatformPro())));
//            }
//            user.setBalance(balance);
//            User newUser = userRepository.save(user);
//            if (newUser!=null){
//                if(driver.getIsFiveHundred()!=null&&driver.getIsFiveHundred()){
//                    or.setDriverOrderMoney(or.getOrderMoney());
//                }
//                Payorder payorder = new Payorder();
//                payorder.setUserid(String.valueOf(or.getReceiveId()));
//                payorder.setPayMoney((or.getDriverOrderMoney()).multiply(new BigDecimal(100)).intValue());
//                payorder.setPaytime(new Date());
//                payorder.setDealType(2);
//                payorder.setOrderid(or.getOrderNo());
//                payorder.setPayMsg("车主收入");
//                payorder.setPaystatus("SUCCESS");
//                payorderRepository.save(payorder);
//                return JsonResult.success("操作成功");
//            }else {
//                throw new Exception("用户账户更新异常");
//            }
//        }
        else {
            return JsonResult.fail("司机点击按钮类型错误");
        }

    }

    public JsonResult orderPrice(BigDecimal distance, Date date, Integer userId,Integer orderType,BigDecimal insuranceMoney,Integer weight,BigDecimal gratuity,String cityName){
        if (distance==null){
            return JsonResult.fail("路线距离不为空");
        }
        if (userId==null){
            return JsonResult.fail("用户Id不为空");
        }
        if(StringUtil.isEmpty(cityName)){
            return JsonResult.fail("城市不为空");
        }
        City city = cityRepository.findByCityEquals(cityName);
        if(null == city){
            return JsonResult.fail("城市有误");
        }
        if (date==null){
            date = new Date();
        }

        BigDecimal weightMoney=new BigDecimal(0);

        logger.info("date={}",date);
        PriceDetail priceDetail = new PriceDetail();
        priceDetail.setFrist(false);
        priceDetail.setHaveAdd(false);
        priceDetail.setPreferential(false);
        //向上取整
        int dis = distance.setScale(0,BigDecimal.ROUND_UP).intValue();
        BigDecimal basicPrice = new BigDecimal(0);
        BigDecimal addPrice= new BigDecimal(0);
        BigDecimal orderMoney = new BigDecimal(0);
        PriceConfig pcf = getPriceConfig(orderType, city.getCid());
        int fristDis =pcf.getFristDis();
        int secondDis =pcf.getSecondDis();
        if(dis<fristDis+1){
            basicPrice = pcf.getFristCharge();
        }else if(dis>fristDis&&dis<secondDis+1){
            basicPrice = pcf.getFristCharge().add(new BigDecimal(dis-fristDis).multiply(pcf.getSecondCharge()));
        }else {
            BigDecimal bp = pcf.getFristCharge().add(new BigDecimal(secondDis-fristDis).multiply(pcf.getSecondCharge()));
            basicPrice = bp.add(new BigDecimal(dis-secondDis).multiply(pcf.getThirdCharge()));
        }
        //判断是否是VIP
        User user = userRepository.findByUserId(userId);
        if (user==null){
            return JsonResult.fail("查无此用户");
        }
//        if (user.getIsFrist()){
//            //首单十元
//            basicPrice = new BigDecimal(0);
//            priceDetail.setFrist(true);
//            orderMoney = basicPrice;
//        }else {
            //夜间订单加价
            String format = "HH:mm:ss";
            boolean b1 = false;
            boolean b2 = false;
            try {
                DateFormat dateFormat = new  SimpleDateFormat("HH:mm:ss");
                String nt = dateFormat.format(date);
                Date nowTime = new SimpleDateFormat(format).parse(nt);
                Date startTime1 = new SimpleDateFormat(format).parse("22:00:00");
                Date endTime1 = new SimpleDateFormat(format).parse("23:59:59");
                Date startTime2 = new SimpleDateFormat(format).parse("00:00:00");
                Date endTime2= new SimpleDateFormat(format).parse("06:59:59");
                b1 = JudgeDate.isEffectiveDate(nowTime,startTime1,endTime1);
                b2 = JudgeDate.isEffectiveDate(nowTime,startTime2,endTime2);
            } catch (ParseException e) {
                e.printStackTrace();
            }
            if(b1||b2){
                addPrice= pcf.getAddCharge();
                priceDetail.setHaveAdd(true);
            }

            BigDecimal preferentialPrice = new BigDecimal(0.00);
            if(user.getIsVip()){
                preferentialPrice = basicPrice.multiply(new BigDecimal(1).subtract(pcf.getVipPro()));
                priceDetail.setPreferential(true);
                priceDetail.setPreferentialPrice(preferentialPrice);
            }
            logger.info("preferentialPrice={}",preferentialPrice);
            orderMoney = (basicPrice.add(addPrice)).subtract(preferentialPrice);
            logger.info("orderMoney={}",orderMoney);
//        }
        //加返程费
//        if(isBack){
//            BigDecimal temp=new BigDecimal(0.4);
//            BigDecimal backMoney=orderMoney.multiply(temp);
//            orderMoney=orderMoney.add(orderMoney.multiply(backMoney));
//        }
        //加保险钱
        if(insuranceMoney!=null){
            orderMoney=orderMoney.add(insuranceMoney);
        }
        //加重量钱
        if(weight!=null){
            //物品重量
            int goodWeight=weight.intValue();
            if(goodWeight>pcf.getFristWeight()){
                BigDecimal tempWeight=new BigDecimal(goodWeight-pcf.getFristWeight());
                weightMoney=pcf.getSecondWeightCharge().multiply(tempWeight).add(pcf.getFristWeightCharge());
            }else{
                weightMoney=pcf.getFristWeightCharge();
            }
            orderMoney=orderMoney.add(weightMoney);
        }

        //小费
        if(gratuity!=null){
            orderMoney=orderMoney.add(gratuity);
        }

//        if(backMoney!=null){
//            orderMoney=orderMoney.add(backMoney);
//        }
        priceDetail.setOrderMoney(orderMoney);
        priceDetail.setBasicPrice(basicPrice);
        return JsonResult.success(priceDetail);
    }

    /**
     * @author lmm
     * @description 获取不同车型不同地区的价格配置
     **/
    private PriceConfig getPriceConfig(Integer orderType, Integer cityId) {
        PriceConfig pcf;
        if(orderType==1){
            pcf = priceConfigRepository.findByCarTypeAndCityId(1,cityId);
        }else if(orderType==2){
            pcf = priceConfigRepository.findByCarTypeAndCityId(2,cityId);
        } else if(orderType==3){
            pcf = priceConfigRepository.findByCarTypeAndCityId(3,cityId);
        }else if(orderType==4){
            pcf = priceConfigRepository.findByCarTypeAndCityId(4,cityId);
        }else if(orderType==5){
            pcf = priceConfigRepository.findByCarTypeAndCityId(5,cityId);
        }else if(orderType==6){
            pcf = priceConfigRepository.findByCarTypeAndCityId(6,cityId);
        }else if(orderType==7){
            pcf = priceConfigRepository.findByCarTypeAndCityId(7,cityId);
        }else if(orderType==8){
            pcf = priceConfigRepository.findByCarTypeAndCityId(8,cityId);
        }else{
            pcf = priceConfigRepository.findByCarTypeAndCityId(9,cityId);
        }
        return pcf;
    }

    public JsonResult nearOrder(Integer userId,Integer pageNum,Integer size,String lat,String lng,String driverType,String orderType){
        double latr = Double.parseDouble(lat);
        double lngr = Double.parseDouble(lng);
        //创建时间升序排序
        Sort sort = new Sort(Sort.Direction.ASC,"createTime");
        Pageable pageable = PageRequest.of(pageNum,size,sort);
        Byte status = 0;
        Date date1 = new Date();
        Date date2=new Date();
        Format f = new SimpleDateFormat("yyyy-MM-dd");
        Calendar c = Calendar.getInstance();
        c.setTime(new Date());
        String myString = f.format(c.getTime());
        logger.info("myString={}",myString);
        try {
            SimpleDateFormat sdf2 =new SimpleDateFormat( "yyyy-MM-dd HH:mm:ss" );
            date1 =sdf2.parse(myString+" 23:59:59");
            date2=sdf2.parse(myString+" 00:00:00");
            logger.info("date1={}",date1);
        } catch (ParseException e) {
            e.printStackTrace();
        }
        Page<Order> orders ;
        Integer driverState=1;
        Driver driver=driverRepository.findByDriverStateAndUser_UserId(driverState,userId).get(0);

        if(orderType.equals("1")||orderType.equals("8")||orderType.equals("9")) {
            orders = orderRepository.findByOrderStatusAndOrderTypeAndIsPayAndMailIdNotAndPayTimeNotNullAndReceiveIdIsNullAndAppointmentDateBetween(status, Byte.parseByte(orderType), true, userId, date2, date1, pageable);
        }else{
            orders = orderRepository.findByOrderStatusAndOrderTypeAndIsPayAndMailIdNotAndPayTimeNotNullAndReceiveIdIsNullAndAppointmentDateBetween(status, Byte.parseByte(driverType), true, userId, date2, date1, pageable);
        }
            for (Order order : orders) {
                if (driver.getIsFiveHundred() != null && driver.getIsFiveHundred()) {
                    order.setDriverOrderMoney(order.getOrderMoney());
                }

            }
//        }
//        }else{
//                orders = orderRepository.findByOrderStatusAndOrderTypeLessThanEqualAndIsPayAndMailIdNotAndPayTimeNotNullAndReceiveIdIsNullAndAppointmentDateBetween(status,Byte.parseByte(driverType),true,userId,date2,date1,pageable);
//                for(Order order:orders){
//                    if(driver.getIsFiveHundred()!=null&&driver.getIsFiveHundred()){
//                        order.setDriverOrderMoney(order.getOrderMoney());
//                    }
//                }
//        }
        Byte findOrderStatus=0;
        List<HelpOrder> helpOrderList;
        if(orderType.equals("1")||orderType.equals("8")||orderType.equals("9")){
            helpOrderList=helpOrderRepository.findByHelpOrderStatusAndHelperIdIsNullAndHelpOrderType(findOrderStatus,Byte.parseByte(orderType));
        }else{
            helpOrderList=helpOrderRepository.findByHelpOrderStatusAndHelperIdIsNullAndHelpOrderType(findOrderStatus,Byte.parseByte(driverType));
        }

        List<Order> tempOrderList=new ArrayList<>();

        for(int i=0;i<helpOrderList.size();i++){
            Order order=orderRepository.findByOrderNo(helpOrderList.get(i).getOrderNo());
            if((!orderType.equals("2")&&!order.getOrderType().toString().equals(orderType))||userId.equals(helpOrderList.get(i).getHelpId())||userId.equals(order.getMailId())){
                helpOrderList.remove(helpOrderList.get(i));
                i--;
            }else{
                Order order1=new Order();
                order1.setSendLatitude(helpOrderList.get(i).getHelpLatitude());
                order1.setSendLongitude(helpOrderList.get(i).getHelpLongitude());
                order1.setOrderDistance(helpOrderList.get(i).getHelperDistance());
                order1.setSendAddress(helpOrderList.get(i).getHelpAddress());
                order1.setRecipientAddress(helpOrderList.get(i).getHelpRecipientAddress());
                order1.setOrderNo(helpOrderList.get(i).getOrderNo());
                order1.setOrderType(order.getOrderType());
                order1.setMailId(order.getMailId());
                order1.setHelpOrderId(helpOrderList.get(i).getId());
                order1.setIsHelp(true);
                order1.setOrderVersion((helpOrderList.get(i).getHelpOrderVersion()));
                order1.setDriverOrderMoney(helpOrderList.get(i).getHelperOrderMoney());
                Order order2=orderRepository.findByOrderNo(helpOrderList.get(i).getOrderNo());
                order1.setMailId(order2.getMailId());
                order1.setReceiveId(helpOrderList.get(i).getHelpId());
                tempOrderList.add(order1);
            }
        }
        List<Order> orderList = orders.getContent();
        if(pageNum!=0){
            return JsonResult.success(getOrderList(orderList,latr,lngr));
        }
        orderList=new ArrayList<>(orderList);
        if(tempOrderList.size()>0){
            orderList.addAll(tempOrderList);
        }

        if(orderType.equals("1")||orderType.equals("8")||orderType.equals("9")){
            if(orderList.size()>0){
                for (int i=0;i<orderList.size();i++){
                    if(orderList.get(i).getOrderType()!=1&&orderList.get(i).getOrderType()!=8&&orderList.get(i).getOrderType()!=9){
                        orderList.remove(i);
                        i--;
                    }
                }
            }
        }
//        else{
//            if(orderList.size()>0){
//                for (int i=0;i<orderList.size();i++){
//                    if(orderList.get(i).getOrderType()==1||orderList.get(i).getOrderType()==8||orderList.get(i).getOrderType()==9){
//                        orderList.remove(i);
//                        i--;
//                    }
//                }
//            }
//        }
        return JsonResult.success(getOrderList(orderList,latr,lngr));
    }

    public JsonResult nearOrder1(Integer userId,Integer pageNum,Integer size,String lat,String lng,Integer addDays,String driverType,String orderType){
        double latr = Double.parseDouble(lat);
        double lngr = Double.parseDouble(lng);
        Sort sort = new Sort(Sort.Direction.ASC,"createTime"); //创建时间升序排序
        Pageable pageable = PageRequest.of(pageNum,size,sort);
        Byte status = 0;
        Date date1 = new Date();
        Date date2 = new Date();
        Format f = new SimpleDateFormat("yyyy-MM-dd");
        Calendar c = Calendar.getInstance();
        c.setTime(new Date());
        c.add(Calendar.DAY_OF_MONTH, addDays);
        String myString = f.format(c.getTime());
        logger.info("myString={}",myString);
        try {
            SimpleDateFormat sdf2 =   new SimpleDateFormat( "yyyy-MM-dd HH:mm:ss" );
            date1 = sdf2.parse(myString+" 23:59:59");
            date2 = sdf2.parse(myString+" 00:00:00");
//            date1 = DateFormat.getDateTimeInstance().parse(myString+" 00:00:00");
//            date2 = DateFormat.getDateTimeInstance().parse(myString+" 23:59:59");

        } catch (ParseException e) {
            e.printStackTrace();
        }
        logger.info("date1={}",date1);
        logger.info("date2={}",date2);
        Page<Order> orders;
        if(orderType.equals("1")||orderType.equals("8")||orderType.equals("9")){
            orders = orderRepository.findByOrderStatusAndOrderTypeAndIsPayAndMailIdNotAndPayTimeNotNullAndReceiveIdIsNullAndAppointmentDateBetween(status,Byte.parseByte(orderType),true,userId,date2,date1,pageable);
        }else{
            orders = orderRepository.findByOrderStatusAndOrderTypeAndIsPayAndMailIdNotAndPayTimeNotNullAndReceiveIdIsNullAndAppointmentDateBetween(status,Byte.parseByte(driverType),true,userId,date2,date1,pageable);
        }
        List<Order> orderList = orders.getContent();
        orderList=new ArrayList<>(orderList);
        if(orderType.equals("1")){
            if(orderList.size()>0){
                for (int i=0;i<orderList.size();i++){
                    if(orderList.get(i).getOrderType()!=1){
                        orderList.remove(i);
                        i--;

                    }
                }
            }
        }else{
            if(orderList.size()>0){
                for (int i=0;i<orderList.size();i++){
                    if(orderList.get(i).getOrderType()==1){
                        orderList.remove(i);
                        i--;
                    }
                }
            }
        }
        logger.info("orderList={}",orderList.size());
        return JsonResult.success(getOrderList(orderList,latr,lngr));

    }

    public JsonResult recharge(Integer userId,Integer money,Integer rechargeType,String ip){
        String orderNo = "rc"+userId+UuId.getOrderNo();
        String body = "镖滴速运--充值";
        if(rechargeType==1){
            //支付宝
            // 实例化具体API对应的request类,类名称和接口名称对应,当前调用接口名称：alipay.trade.app.pay
            AlipayTradeAppPayRequest request = new AlipayTradeAppPayRequest();
            AlipayTradeAppPayModel model = new AlipayTradeAppPayModel();
            model.setBody(body);
            model.setSubject("镖滴速运");
            model.setOutTradeNo(orderNo);
            model.setTimeoutExpress("120m");
            model.setTotalAmount(String.valueOf(money));
            model.setProductCode("QUICK_MSECURITY_PAY");
            logger.info("发起了一笔交易:" + model);
            Payorder payOrder = new Payorder();
            // 用户id
            payOrder.setUserid(String.valueOf(userId));
            // 订单号
            payOrder.setOrderid(orderNo);
            payOrder.setPaytime(new Date());
            // 交易金额
            payOrder.setPayMoney(money*100);
            payOrder.setPayway("ali_pay");
            payOrder.setPaytype("APP");
            payOrder.setPayMsg("APP充值");
            payOrder.setDealType(3);
            payorderRepository.save(payOrder); // 保存数据
            request.setBizModel(model);
            request.setNotifyUrl(AlipayUtil.ALIPAY_NOTIFYURL);
            try {
                // 这里和普通的接口调用不同，使用的是sdkExecute
                AlipayTradeAppPayResponse response = AlipayUtil.getAlipayClient().sdkExecute(request);
                return JsonResult.result(response.getBody());
            } catch (AlipayApiException e) {
                logger.error("拉取支付宝交易失败：" + e);
            }
        }else{
            //微信支付
            WXPay.initSDKConfiguration(weixinPayProperties.getKey(), weixinPayProperties.getAppid(), weixinPayProperties.getMchid(), "",
                    weixinPayProperties.getCertpath(), weixinPayProperties.getMchid());
            Configure.setNotifyUrl(weixinPayProperties.getNotifyUrl());
            int fee = new BigDecimal(100*money).intValue();
            Map<String, Object> result = new HashMap();
            UnifiedorderReqData reqData = new UnifiedorderReqData(orderNo, fee, body, ip, "APP", "", "", "");
            Map<String, String> returnMap = new HashMap(7);
            try {
                result = execWeixinPraypay(reqData,userId,"APP充值");
                if ("OK".equals(result.get("code"))) {
                    String prepayId = (String) result.get("prepay_id");
                    returnMap.put("appid", weixinPayProperties.getAppid());
                    returnMap.put("partnerid", weixinPayProperties.getMchid());
                    returnMap.put("prepayid", prepayId);
                    returnMap.put("package", "Sign=WXPay");
                    returnMap.put("noncestr", RandomStringGenerator.getRandomStringByLength(16));
                    returnMap.put("timestamp", "" + (int) (System.currentTimeMillis() / 1000));
                    returnMap.put("sign", Signature.getSign(returnMap));
                    return JsonResult.success(returnMap);

                }else {
                    return JsonResult.fail("支付失败");
                }
            } catch (Exception e) {
                e.printStackTrace();
                logger.error("msg={}", "发生异常:" + e.getMessage());
            }
        }
        return JsonResult.fail("支付失败");
    }

    public JsonResult queryOrdersByMailIdAndStatus(Integer pageNum, Integer size, Integer mailId,Byte orderStatus){
        Sort sort = new Sort(Sort.Direction.DESC,"createTime"); //创建时间降序排序
        Pageable pageable = PageRequest.of(pageNum,size,sort);
        List<Order> tempOrderList=new ArrayList<>();
        Page<Order> orders = orderRepository.findByMailIdAndOrderStatusAndPayTimeNotNull(mailId,orderStatus,pageable);
        for(Order order:orders){
            if(order.getInsuranceMoney()!=null){
                order.setOrderMoney(order.getOrderMoney().add(order.getInsuranceMoney()));
            }
        }
//        List<HelpOrder> helpOrderList=helpOrderRepository.findByHelpOrderStatusAndHelpId(orderStatus,mailId);
//        if(helpOrderList.size()>0){
//            for(HelpOrder helpOrder:helpOrderList){
//                Order order=orderRepository.findByOrderNo(helpOrder.getOrderNo());
//                Order order1=new Order();
//                order1.setSendLatitude(helpOrder.getHelpLatitude());
//                order1.setSendLongitude(helpOrder.getHelpLongitude());
//                order1.setOrderDistance(helpOrder.getHelperDistance());
//                order1.setDriverOrderMoney(helpOrder.getHelperOrderMoney());
//                order1.setSendAddress(helpOrder.getHelpAddress());
//                order1.setRecipientAddress(helpOrder.getHelpRecipientAddress());
//                order1.setOrderNo(helpOrder.getOrderNo());
//                order1.setOrderType(order.getOrderType());
//                order1.setMailId(order.getMailId());
//                order1.setHelpOrderId(helpOrder.getId());
//                order1.setIsHelp(true);
//                order1.setOrderVersion((helpOrder.getHelpOrderVersion()));
//                order1.setCreateTime(helpOrder.getHelpTime());
//                order1.setIsAppointment(order.getIsAppointment());
//                order1.setHelpOrderId(order.getId());
//                if(order.getAppointmentDate()!=null){
//                    order1.setAppointmentDate(order.getAppointmentDate());
//                }
//                tempOrderList.add(order1);
//            }
//        }
        List<Order> orderList = orders.getContent();

//        orderList=new ArrayList<>(orderList);
//        if(tempOrderList.size()>0){
//            orderList.addAll(tempOrderList);
//        }

        //Map<String,Object> map = new HashMap<>();0
        //map.put("orderList",orderList);
        //map.put("pageable",pageable);
        return JsonResult.success(orderList);
    }

    public JsonResult queryOrdersByReceiveIdAndStatus(Integer pageNum, Integer size, Integer receiveId,Byte orderStatus){
        Sort sort = new Sort(Sort.Direction.DESC,"createTime"); //创建时间降序排序
        Pageable pageable = PageRequest.of(pageNum,size,sort);
        List<Order> tempOrderList=new ArrayList<>();
        Page<Order> orders = orderRepository.findByReceiveIdAndOrderStatus(receiveId,orderStatus,pageable);
        List<HelpOrder> helpOrderList=helpOrderRepository.findByHelpOrderStatusAndHelperId(orderStatus,receiveId);
        if(helpOrderList.size()>0&&pageNum==0){
            for(HelpOrder helpOrder:helpOrderList){
                Order order=orderRepository.findByOrderNo(helpOrder.getOrderNo());
                Order order1=new Order();
                order1.setSendLatitude(helpOrder.getHelpLatitude());
                order1.setSendLongitude(helpOrder.getHelpLongitude());
                order1.setOrderDistance(helpOrder.getHelperDistance());
                order1.setDriverOrderMoney(helpOrder.getHelperOrderMoney());
                order1.setSendAddress(helpOrder.getHelpAddress());
                order1.setRecipientAddress(helpOrder.getHelpRecipientAddress());
                order1.setOrderNo(helpOrder.getOrderNo());
                order1.setOrderType(order.getOrderType());
                order1.setMailId(order.getMailId());
                order1.setHelpOrderId(helpOrder.getId());
                order1.setIsHelp(true);
                order1.setOrderVersion((helpOrder.getHelpOrderVersion()));
                order1.setCreateTime(helpOrder.getHelpTime());
                order1.setIsAppointment(order.getIsAppointment());
                order1.setIsMyHelpOrder(false);
                if(order.getAppointmentDate()!=null){
                    order1.setAppointmentDate(order.getAppointmentDate());
                }
                if(helpOrder.getHelpSignTime()!=null){
                    order1.setSignTime(helpOrder.getHelpSignTime());
                }
                if(helpOrder.getHelpCompleteTime()!=null){
                    order1.setCompleteTime(helpOrder.getHelpCompleteTime());
                }

                tempOrderList.add(order1);
            }
        }


        List<Order> orderList = orders.getContent();
        orderList=new ArrayList<>(orderList);
        for (Order order:orderList){
            if(order.getIsHelp()==true){
                order.setIsMyHelpOrder(true);
            }else{
                order.setIsMyHelpOrder(false);
            }
        }
        if(tempOrderList.size()>0){
            orderList.addAll(tempOrderList);
        }
        return JsonResult.success(orderList);

    }

    public JsonResult queryBalanceDetail(Integer userId,Integer userType){
        List<Integer> dealType = new ArrayList<>();
        if (userType==1){
            dealType.add(1);
            dealType.add(3);
            dealType.add(5);
            dealType.add(6);
        }else {
            dealType.add(2);
            dealType.add(4);
            dealType.add(6);
        }
        List<Payorder> payOrders = payorderRepository.findByPaystatusAndUseridAndDealTypeInOrderByPaytimeDesc("SUCCESS",userId+"",dealType);
        return JsonResult.success(payOrders);
    }

    public JsonResult queryOrderInvoice(Integer pageNum, Integer size,Integer userId){
        Byte orderStatus = 1;
        Sort sort = new Sort(Sort.Direction.DESC,"createTime"); //创建时间降序排序
        List<Order> orders = new ArrayList<>();
        if (pageNum<0){
            orders = orderRepository.findByMailIdAndOrderStatusAndIsBill(userId,orderStatus,false);
        }else {
            Pageable pageable = PageRequest.of(pageNum,size,sort);
            Page<Order> ors = orderRepository.findByMailIdAndOrderStatusAndIsBill(userId,orderStatus,false,pageable);
            orders = ors.getContent();
        }
        Map<String,Object> m = new HashMap<>();
        Map<String, Object> map = new TreeMap<String, Object>(
                new Comparator<String>() {
                    public int compare(String obj1, String obj2) {
                        // 降序排序
                        return obj2.compareTo(obj1);
                    }
                });
        for (Order order:orders) {
            DateFormat dateFormat = new  SimpleDateFormat("yyyy-MM");
            String nt = dateFormat.format(order.getCreateTime());
            OrderInvoice orderInvoice = new OrderInvoice();
            orderInvoice.setCreateTime(order.getCreateTime());
            orderInvoice.setOrderMoney(order.getOrderMoney());
            orderInvoice.setOrderNo(order.getOrderNo());
            orderInvoice.setSendAddress(order.getSendAddress());
            orderInvoice.setRecipientAddress(order.getRecipientAddress());
            logger.info("nt={}",nt);
            boolean flag=map.containsKey(nt);
            logger.info("flag={}",flag);
            if (!flag){
                List<OrderInvoice> ors  = new ArrayList<>();
                logger.info("ors={}",ors);
                ors.add(orderInvoice);
                map.put(nt,ors);
                logger.info("!map={}",map);
            }else {
                List<OrderInvoice> ors1 =(List<OrderInvoice>)map.get(nt);
                ors1.add(orderInvoice);
                map.put(nt,ors1);
                logger.info("map={}",map);

            }

        }
        List<SortOrder> sortOrders = new ArrayList<>();

        Iterator titer=map.entrySet().iterator();
        while(titer.hasNext()){
            SortOrder sortOrder = new SortOrder();
            Map.Entry ent=(Map.Entry )titer.next();
            String keyt=ent.getKey().toString();
            List<OrderInvoice> valuet =(List<OrderInvoice>)ent.getValue();
            System.out.println(keyt+"*"+valuet);
            sortOrder.setOrderInvoices(valuet);
            sortOrder.setSortDate(keyt);
            sortOrders.add(sortOrder);
        }
        m.put("orderSort",sortOrders);
        logger.info("m={}",m);
        return JsonResult.success(m);

    }

    public JsonResult getOrderInfo(Integer userType,String orderNo,Integer userId) {
        Map<String, Object> map = new HashMap<>();
        Order order = orderRepository.findByOrderNo(orderNo);
        logger.info("order={}", order);
        if (order == null) {
            return JsonResult.fail("查无此订单");
        }
        Integer receiveId = order.getReceiveId();
        //普通用户（消费者）
        if (userType == 1) {
            User receiver = userRepository.findByUserId(receiveId);
            Driver driver = driverRepository.findByUserId(receiveId);
            if (receiver == null) {
                return JsonResult.fail("查无此司机信息");
            }
            if (order.getIsHelp()){
                //用户求助单
                map.put("isHelp", true);
                Byte status = 0;
                List<HelpOrder> helpOrderList = helpOrderRepository.findByOrderNoAndHelpOrderStatus(orderNo, status);
                if(helpOrderList.size()==0){
                    status = 1;
                    helpOrderList = helpOrderRepository.findByOrderNoAndHelpOrderStatus(orderNo, status);
                }
                HelpOrder helpOrder = helpOrderList.get(0);
                Integer helperId = helpOrder.getHelperId();
                User helpReceiver = userRepository.findByUserId(helperId);
                Driver helpDriver = driverRepository.findByUserId(helperId);
                if(helperId!=null){
                    map.put("driverTel", helpReceiver.getUserPhone());
                    map.put("userPortrait", helpReceiver.getUserPortrait());
                    String driverName = helpDriver.getDriverName().substring(0, 1) + "师傅";
                    map.put("driverName", driverName);
                    map.put("carNum", helpDriver.getCarNum());
                    if(order.getInsuranceMoney()!=null){
                        order.setOrderMoney(order.getOrderMoney().add(order.getInsuranceMoney()));
                    }
                    map.put("orderMoney", order.getOrderMoney());
                }else{
                    map.put("driverTel", receiver.getUserPhone());
                    map.put("userPortrait", receiver.getUserPortrait());
                    String driverName = driver.getDriverName().substring(0, 1) + "师傅";
                    map.put("driverName", driverName);
                    map.put("carNum", driver.getCarNum());
                    if(order.getInsuranceMoney()!=null){
                        order.setOrderMoney(order.getOrderMoney().add(order.getInsuranceMoney()));
                    }
                    map.put("orderMoney", order.getOrderMoney());
                }

            }else{
                //用户非求助单
                map.put("driverTel", receiver.getUserPhone());
                map.put("userPortrait", receiver.getUserPortrait());
                String driverName = driver.getDriverName().substring(0, 1) + "师傅";
                map.put("driverName", driverName);
                map.put("carNum", driver.getCarNum());
                if(order.getInsuranceMoney()!=null){
                    order.setOrderMoney(order.getOrderMoney().add(order.getInsuranceMoney()));
                }
                map.put("orderMoney", order.getOrderMoney());
                map.put("orderType",order.getOrderType());
            }
        } else {
            //司机哥
            Integer mailId = order.getMailId();
            User mailer = userRepository.findByUserId(mailId);
            if (mailer == null) {
                return JsonResult.fail("查无此用户信息");
            }
            if (order.getIsHelp()){

                //司机端是求助单
                map.put("isHelp", true);
                Byte status = 0;
                List<HelpOrder> helpOrderList = helpOrderRepository.findByOrderNoAndHelpOrderStatus(orderNo, status);
                if(helpOrderList.size()==0){
                    status = 1;
                    helpOrderList = helpOrderRepository.findByOrderNoAndHelpOrderStatus(orderNo, status);
                }
                HelpOrder helpOrder = helpOrderList.get(0);
                map.put("helpOrderMoney",helpOrder.getHelpOrderMoney());
                map.put("helperOrderMoney",helpOrder.getHelperOrderMoney());
                Integer helperId = helpOrder.getHelperId();
                Integer helpId=helpOrder.getHelpId();
                User helpReceiver = userRepository.findByUserId(helperId);
                if(helpOrder.getHelpId().equals(userId)){
                    map.put("isMyHelpOrder",true);

                }else{
                    map.put("isMyHelpOrder",false);
                }
                if(helpReceiver!=null){
                    //求助单已经被接单
                    if(helpOrder.getHelpId().equals(userId)){
                        //发起求助人
                        Driver helperDriver = driverRepository.findByUserId(helperId);
                        map.put("driverTel", helpReceiver.getUserPhone());
                        map.put("userPortrait", helpReceiver.getUserPortrait());
                        String driverName = helperDriver.getDriverName().substring(0, 1) + "师傅";
                        map.put("driverName", driverName);
                        map.put("carNum", helperDriver.getCarNum());
                        map.put("helperCity", helpOrder.getHelperCity());
                        map.put("helperCounty", helpOrder.getHelperCounty());
                        map.put("helperAddress", helpOrder.getHelperAddress());
                        map.put("helperLongitude", helpOrder.getHelperLongitude());
                        map.put("helperLatitude", helpOrder.getHelperLatitude());
                        map.put("isMyHelpOrder",true);
                        map.put("helpCity", helpOrder.getHelperCity());
                        map.put("helpCounty", helpOrder.getHelperCounty());
                        map.put("helpAddress", helpOrder.getHelperAddress());
                        map.put("helpLongitude", helpOrder.getHelperLongitude());
                        map.put("helpLatitude", helpOrder.getHelperLatitude());
                        map.put("mailPhone", order.getSendPhone());
                        if(helpOrder.getHelpSignTime()!=null){
                            String signTime = helpOrder.getHelpSignTime().toString();
                            String newSignTime = signTime.substring(0, signTime.length() - 2);
                            map.put("helpSignTime", newSignTime);
                        }
                    }else{
                        //帮助人
                        User toHelpReceiver = userRepository.findByUserId(helpId);
                        Driver helpDriver = driverRepository.findByUserId(helpId);
                        User user=userRepository.findByUserId(order.getMailId());
                        map.put("driverTel", toHelpReceiver.getUserPhone());
                        if(helpOrder.getHelpSignTime()!=null){
                            map.put("userPortrait", user.getUserPortrait());
                        }else{
                            map.put("userPortrait", toHelpReceiver.getUserPortrait());
                        }

                        String driverName = helpDriver.getDriverName().substring(0, 1) + "师傅";
                        map.put("driverName", driverName);
                        map.put("carNum", helpDriver.getCarNum());
                        map.put("recipientPhone", order.getRecipientPhone());
                        map.put("mailPhone", order.getSendPhone());
                        map.put("userName", mailer.getNickName());
                        map.put("helperCity", helpOrder.getHelperCity());
                        map.put("helperCounty", helpOrder.getHelperCounty());
                        map.put("helperAddress", helpOrder.getHelperAddress());
                        map.put("helperLongitude", helpOrder.getHelperLongitude());
                        map.put("helperLatitude", helpOrder.getHelperLatitude());
                        map.put("isMyHelpOrder",false);
                        map.put("helpCity", helpOrder.getHelperCity());
                        map.put("helpCounty", helpOrder.getHelperCounty());
                        map.put("helpAddress", helpOrder.getHelperAddress());
                        map.put("helpLongitude", helpOrder.getHelperLongitude());
                        map.put("helpLatitude", helpOrder.getHelperLatitude());
                    }
                    map.put("isMyHelpOrder",true);
                    map.put("isHelpReceive",true);

                }else{
                    //司机端求助单未被接单
                    map.put("recipientPhone", order.getRecipientPhone());
                    map.put("mailPhone", order.getSendPhone());
                    map.put("userPortrait", mailer.getUserPortrait());
                    map.put("userName", mailer.getNickName());
                    map.put("isHelpReceive",false);
                }
                map.put("orderMoney", order.getOrderMoney());

            }else{
                //司机端不是求助单
                map.put("recipientPhone", order.getRecipientPhone());
                map.put("mailPhone", order.getSendPhone());
                map.put("userPortrait", mailer.getUserPortrait());
                map.put("userName", mailer.getNickName());
                map.put("isHelp", false);
                map.put("driverOrderMoney",order.getDriverOrderMoney());
                map.put("orderType",order.getOrderType());
                  }
//            if (order.getIsHelp()) {
//                Byte helpOrderStatus = 0;
//                List<HelpOrder> helpOrderList = helpOrderRepository.findByOrderNoAndHelpOrderStatus(orderNo, helpOrderStatus);
//                HelpOrder helpOrder = helpOrderList.get(0);
//                String helpTime = helpOrder.getHelpTime().toString();
//                String newHelpTime = helpTime.substring(0, helpTime.length() - 2);
//                map.put("helpOrderId", helpOrder.getId());
//                map.put("helpTime", newHelpTime);
//                System.out.println(newHelpTime);
//            }

        }
        //用户端签到时间
        if(order.getSignTime()!=null){
            String signTime = order.getSignTime().toString();
            String newSignTime = signTime.substring(0, signTime.length() - 2);
            map.put("signTime", newSignTime);
        }

        map.put("orderStatus", order.getOrderStatus());
        //四个点
        map.put("receiveCity", order.getReceiveCity());
        map.put("receiveCounty", order.getReceiveCounty());
        map.put("receiveAddress", order.getReceiveAddress());
        map.put("sendCity", order.getSendCity());
        map.put("sendCounty", order.getSendCounty());
        map.put("sendAddress", order.getSendAddress());
        map.put("recipientCity", order.getRecipientCity());
        map.put("recipientCounty", order.getRecipientCounty());
        map.put("recipientAddress", order.getRecipientAddress());
        map.put("receiveCity", order.getReceiveCity());
        map.put("receiveCounty", order.getReceiveCounty());
        map.put("receiveAddress", order.getReceiveAddress());

        map.put("completeTime", order.getCompleteTime());
        map.put("orderType", order.getOrderType());
        map.put("appointmentDate", order.getAppointmentDate());
        map.put("orderMoney", order.getOrderMoney());
        map.put("sendName", order.getSendName());
        map.put("sendPhone", order.getSendPhone());
        map.put("sendLongitude", order.getSendLongitude());
        map.put("sendLatitude", order.getSendLatitude());
        map.put("recipientLongitude", order.getRecipientLongitude());
        map.put("recipientLatitude", order.getRecipientLatitude());
        map.put("singleLongitude", order.getSingleLongitude());
        map.put("singleLatitudes", order.getSingleLatitudes());
        //货车
        if (order.getOrderType() != 1) {
            map.put("isCarry", order.getIsCarry());
        }
        //用户端是求助单
        if (order.getIsHelp()) {
            map.put("isHelp", true);
            Byte status = 0;
            List<HelpOrder> helpOrderList = helpOrderRepository.findByOrderNoAndHelpOrderStatus(orderNo, status);
            if(helpOrderList.size()==0){
                status = 1;
                helpOrderList = helpOrderRepository.findByOrderNoAndHelpOrderStatus(orderNo, status);
            }
            HelpOrder helpOrder = helpOrderList.get(0);
            if(helpOrder.getHelpId().equals(userId)){
                //求助人
                map.put("isMyHelpOrder",true);

            }else{
                //帮助人
                map.put("isMyHelpOrder",false);
            }
            //用户端是求助单未接单
            if(helpOrder.getHelperId()==null){
                RealTimeLocation rtl = realTimeLocationRepository.findByUserId(helpOrder.getHelpId());
                //赋值求助司机实时位置
                map.put("driverCity", rtl.getRealTimeCity());
                map.put("driverCounty", rtl.getRealTimeCounty());
                map.put("driverAddress", rtl.getRealTimeAddress());
                map.put("driverLongitude", rtl.getRealTimeLongitude());
                map.put("driverLatitude", rtl.getRealTimeLatitude());
            }else{
                //用户端是求助单已接单
                RealTimeLocation rtl = realTimeLocationRepository.findByUserId(helpOrder.getHelperId());
                if(helpOrder.getHelpOrderStatus()==1){
                    map.put("driverCity", order.getRecipientCity());
                    map.put("driverCounty", order.getRecipientCounty());
                    map.put("driverAddress", order.getRecipientAddress());
                    map.put("driverLongitude", order.getRecipientLongitude());
                    map.put("driverLatitude", order.getRecipientLatitude());
                }else{
                    //赋值帮助司机实时位置
                    map.put("driverCity", rtl.getRealTimeCity());
                    map.put("driverCounty", rtl.getRealTimeCounty());
                    map.put("driverAddress", rtl.getRealTimeAddress());
                    map.put("driverLongitude", rtl.getRealTimeLongitude());
                    map.put("driverLatitude", rtl.getRealTimeLatitude());
                }

            }
            map.put("helpCity", helpOrder.getHelpCity());
            map.put("helpCounty", helpOrder.getHelpCounty());
            map.put("helpAddress", helpOrder.getHelpAddress());
            map.put("helpLongitude", helpOrder.getHelpLongitude());
            map.put("helpLatitude", helpOrder.getHelpLatitude());
            if(helpOrder.getHelpSignTime()!=null){
                String signTime = helpOrder.getHelpSignTime().toString();
                String newSignTime = signTime.substring(0, signTime.length() - 2);
                map.put("helpSignTime", newSignTime);
            }
            String helpTime = helpOrder.getHelpTime().toString();
            String newHelpTime = helpTime.substring(0, helpTime.length() - 2);
            map.put("helpOrderId", helpOrder.getId());
            map.put("helpTime", newHelpTime);

            RealTimeLocation rtl = realTimeLocationRepository.findByUserId(helpOrder.getHelpId());
            if (rtl != null) {
                if (order.getOrderStatus() == 1) {
//                    map.put("driverCity", order.getRecipientCity());
//                    map.put("driverCounty", order.getRecipientCounty());
//                    map.put("driverAddress", order.getRecipientAddress());
//                    map.put("driverLongitude", order.getRecipientLongitude());
//                    map.put("driverLatitude", order.getRecipientLatitude());
                    map.put("helperCity", order.getRecipientCity());
                    map.put("helperCountry", order.getRecipientCounty());
                    map.put("helperAddress", order.getRecipientAddress());
                    map.put("helperLongitude", order.getRecipientLongitude());
                    map.put("helperLatitude", order.getRecipientLatitude());
                } else {
                    map.put("helperCity", rtl.getRealTimeCity());
                    map.put("helperCountry", rtl.getRealTimeCounty());
                    map.put("helperAddress", rtl.getRealTimeAddress());
                    map.put("helperLongitude", rtl.getRealTimeLongitude());
                    map.put("helperLatitude", rtl.getRealTimeLatitude());
//                    map.put("driverCity", rtl.getRealTimeCity());
//                    map.put("driverCounty", rtl.getRealTimeCounty());
//                    map.put("driverAddress", rtl.getRealTimeAddress());
//                    map.put("driverLongitude", rtl.getRealTimeLongitude());
//                    map.put("driverLatitude", rtl.getRealTimeLatitude());
                }
            }
        }else{
            RealTimeLocation rtl = realTimeLocationRepository.findByUserId(order.getReceiveId());
            if (rtl != null) {
                if (order.getOrderStatus() == 1) {
                    map.put("driverCity", order.getRecipientCity());
                    map.put("driverCounty", order.getRecipientCounty());
                    map.put("driverAddress", order.getRecipientAddress());
                    map.put("driverLongitude", order.getRecipientLongitude());
                    map.put("driverLatitude", order.getRecipientLatitude());
//                    map.put("helperCity", order.getRecipientCity());
//                    map.put("helperCountry", order.getRecipientCounty());
//                    map.put("helperAddress", order.getRecipientAddress());
//                    map.put("helperLongitude", order.getRecipientLongitude());
//                    map.put("helperLatitude", order.getRecipientLatitude());
                } else {
//                    map.put("helperCity", rtl.getRealTimeCity());
//                    map.put("helperCountry", rtl.getRealTimeCounty());
//                    map.put("helperAddress", rtl.getRealTimeAddress());
//                    map.put("helperLongitude", rtl.getRealTimeLongitude());
//                    map.put("helperLatitude", rtl.getRealTimeLatitude());
                    map.put("driverCity", rtl.getRealTimeCity());
                    map.put("driverCounty", rtl.getRealTimeCounty());
                    map.put("driverAddress", rtl.getRealTimeAddress());
                    map.put("driverLongitude", rtl.getRealTimeLongitude());
                    map.put("driverLatitude", rtl.getRealTimeLatitude());
                }
            }
        }
        return JsonResult.success(map);
    }

    public JsonResult selectOrder(String orderNo,Integer userId){
        Map<String,Object> map = new HashMap<>();
        logger.info("orderNo={}",orderNo);
        Order order = orderRepository.findByOrderNo(orderNo);
        logger.info("order={}",order);
        if (order==null){
            return JsonResult.fail("查无此订单");
        }else {
            if(!order.getIsHelp()) {
                User user = userRepository.findByUserId(order.getMailId());
                map.put("orderNo", orderNo);
                map.put("mailNick", user.getNickName());
                map.put("userPortrait", user.getUserPortrait());
                map.put("sendPhone", order.getSendPhone());
                map.put("sendAddress", order.getSendAddress());
                map.put("sendHouseNum", order.getSendHouseNum());
                map.put("recipientAddress", order.getRecipientAddress());
                map.put("recipientHouseNum", order.getRecipientHouseNum());
                map.put("orderMoney", order.getOrderMoney());
                map.put("orderDistance", order.getOrderDistance());
                map.put("goodsPicture1", order.getGoodsPicture1());
                map.put("goodsPicture2", order.getGoodsPicture2());
                map.put("goodsPicture3", order.getGoodsPicture3());
                map.put("orderVersion", order.getOrderVersion());
                map.put("mailId", order.getMailId());
                map.put("isAppointment", order.getIsAppointment());
                map.put("sendCounty", order.getSendCounty());
                map.put("recipientCounty", order.getRecipientCounty());
                String createTime = order.getCreateTime().toString();
                createTime = createTime.substring(0, createTime.length() - 2);
                map.put("createTime",createTime);
                map.put("sendLatitude",order.getSendLatitude());
                map.put("sendLongitude",order.getSendLongitude());
                map.put("orderMoney",order.getOrderMoney());
                map.put("driverOrderMoney",order.getDriverOrderMoney());
                //是否返程
//                if(order.getBackMoney()!=null){
//                    map.put("backMoney",order.getBackMoney());
//                }
                //贵重物品（保险金额）
                if(order.getInsuranceMoney()!=null){
                    map.put("insuranceMoney",order.getInsuranceMoney());
                }
                //用户要求车型
                if(order.getRequirementCarType()!=null){
                    map.put("requirementCarType",order.getRequirementCarType());
                }
                //用户物品/备注
                if(order.getGoods()!=null){
                    map.put("remarks",order.getGoods());
                }
                //发单时间
                if(order.getInsuranceMoney()!=null){
                    map.put("insuranceMoney",order.getInsuranceMoney());
                }
                if(order.getWeight()!=null){
                    map.put("weight",order.getWeight());
                }
                if(order.getGratuity()!=null){
                    map.put("gratuity",order.getGratuity());
                }
                Integer driverState=1;
                Driver driver=driverRepository.findByDriverStateAndUser_UserId(driverState,userId).get(0);
                if(driver.getIsFiveHundred()!=null&&driver.getIsFiveHundred()){
                    order.setDriverOrderMoney(order.getOrderMoney());
                    map.put("driverOrderMoney", order.getDriverOrderMoney());
                }
            }
                String appointmentDate = order.getAppointmentDate().toString();
                appointmentDate = appointmentDate.substring(0, appointmentDate.length() - 2);
                System.out.println(appointmentDate);
                map.put("appointmentDate", appointmentDate);
                map.put("orderType", order.getOrderType());
                map.put("isHelp",false);
            }
            if(order.getOrderType()!=1){
                map.put("isCarry",order.getIsCarry());
                map.put("followNo",order.getFollowNo());
            }
            if(order.getWeight()!=null){
                map.put("weight",order.getWeight());
            }
            Byte status=0;
            if(order.getIsHelp()){
                List<HelpOrder> helpOrderList=helpOrderRepository.findByOrderNoAndHelpOrderStatus(orderNo,status);
                HelpOrder helpOrder=helpOrderList.get(0);
                map.put("isHelp",order.getIsHelp());
                map.put("helpReasion",helpOrder.getHelpReasion());
                map.put("id",helpOrder.getId());
                User user = userRepository.findByUserId(helpOrder.getHelpId());
                map.put("orderNo", orderNo);
                map.put("mailNick", user.getNickName());
                map.put("helpOrderVersion", helpOrder.getHelpOrderVersion());
                map.put("userPortrait", user.getUserPortrait());
                map.put("sendPhone", user.getUserPhone());
                map.put("sendAddress", helpOrder.getHelpAddress());
                map.put("recipientAddress", order.getRecipientAddress());
                map.put("recipientHouseNum", order.getRecipientHouseNum());
                map.put("orderMoney", order.getOrderMoney());
                map.put("orderDistance", helpOrder.getHelperDistance());
                map.put("goodsPicture1", order.getGoodsPicture1());
                map.put("goodsPicture2", order.getGoodsPicture2());
                map.put("goodsPicture3", order.getGoodsPicture3());
                map.put("orderVersion", helpOrder.getHelpOrderVersion());
                map.put("mailId", order.getMailId());
                map.put("isAppointment", order.getIsAppointment());
                map.put("sendCounty", order.getSendCounty());
                map.put("recipientCounty", order.getRecipientCounty());
                map.put("driverOrderMoney", helpOrder.getHelperOrderMoney());
                String helpTime = helpOrder.getHelpTime().toString();
                helpTime = helpTime.substring(0, helpTime.length() - 2);
                System.out.println(helpTime);
                map.put("helpTime", helpTime);
                map.put("helpLatitude", helpOrder.getHelpLatitude());
                map.put("helpLongitude", helpOrder.getHelpLongitude());
                map.put("orderMoney",order.getOrderMoney());
                map.put("helpOrderMoney", helpOrder.getHelpOrderMoney());
                map.put("helperOrderMoney", helpOrder.getHelperOrderMoney());
                //贵重物品（保险金额）
                if(order.getInsuranceMoney()!=null){
                    map.put("insuranceMoney",order.getInsuranceMoney());
                }
                //用户要求车型
                if(order.getRequirementCarType()!=null){
                    map.put("requirementCarType",order.getRequirementCarType());
                }
                //用户物品/备注
                if(order.getGoods()!=null){
                    map.put("remarks",order.getGoods());
                }
                String appointmentDate = order.getAppointmentDate().toString();
                appointmentDate = appointmentDate.substring(0, appointmentDate.length() - 2);
                System.out.println(appointmentDate);
                map.put("appointmentDate", appointmentDate);
                map.put("orderType", order.getOrderType());
            }else{
                map.put("isHelp",false);
                map.put("helpReasion",null);
            }
            return JsonResult.success(map);
    }


    /**
     * 微信统一下订单接口
     * @param reqData
     * @return
     * @throws Exception
     */
    private Map execWeixinPraypay(UnifiedorderReqData reqData ,Integer mailId,String payMsg) throws Exception {
        Map result = new HashMap();
        String responseStr = WXPay.unifiedorderService(reqData);
        InterReqResData data=new InterReqResData("wxpay", "创建预支付订单", reqData.toMap().toString(), responseStr);
        interReqResDataRepository.save(data);// 保存接口调用数据
        UnifiedorderResData resData = (UnifiedorderResData) Util.getObjectFromXML(responseStr,
                UnifiedorderResData.class);
        if ("SUCCESS".equals(resData.getReturn_code())) {
            if (Signature.checkIsSignValidFromResponseString(responseStr)) {// 验证签名
                if ("SUCCESS".equals(resData.getResult_code())) {
                    if ("MWEB".equals(reqData.getTrade_type()))
                        result.put("mweb_url", resData.getMweb_url());
                    if ("NATIVE".equals(reqData.getTrade_type()))
                        result.put("code_url", resData.getCode_url());
                    result.put("prepay_id", resData.getPrepay_id());
                    result.put("code", "OK");
                    Payorder payorder = new Payorder();
                    payorder.setOrderid(reqData.getOut_trade_no());
                    payorder.setPayMoney(reqData.getTotal_fee());
                    payorder.setPaytime(new Date());
                    payorder.setPayway("wx_pay");
                    payorder.setPayMsg(payMsg);
                    payorder.setPaytype(reqData.getTrade_type());
                    payorder.setPrepayid(resData.getPrepay_id());
                    payorder.setUserid(String.valueOf(mailId));
                    if(payMsg=="订单支付"){
                        payorder.setDealType(1);
                    }else{
                        payorder.setDealType(3);
                    }

                    logger.info("payoeder={}",payorder);
                    payorderRepository.save(payorder); // 保存数据
                } else {
                    result.put("msg", resData.getErr_code_des());
                    result.put("code", "FAIL");
                }
            } else {
                result.put("msg", "微信返回数据签名验证失败");
                result.put("code", "FAIL");
            }
        } else {
            result.put("msg", resData.getReturn_msg());
            result.put("code", "FAIL");
        }
        return result;
    }

    /**
     * 支付宝退款接口
     * @param model 接收退款时的参数
     */
    private boolean tradeRefund(AlipayTradeRefundModel model)  {

        // 统一收单交易退款接口
        AlipayTradeRefundRequest alipayRequest = new AlipayTradeRefundRequest();
        // 只需要传入业务参数
        Map<String, Object> param = new HashMap<String, Object>();
        // 商户订单号
        param.put("out_trade_no", model.getOutTradeNo());
        // 支付宝订单号
        param.put("trade_no", model.getTradeNo());
        // 退款金额
        param.put("refund_amount", model.getRefundAmount());
        // 退款原因
        param.put("refund_reason", model.getRefundReason());
        // 随机号
        param.put("out_request_no", PayUtil.getRefundNo());
        // 将接收到的数据转换json成字符串
        alipayRequest.setBizContent(JSON.toJSONString(param));
        // 接收支付宝退款信息
        Map<String, Object> restmap = new HashMap<String, Object>();
        // 查询状态
        boolean flag = false;

        // 调用退款接口
        AlipayTradeRefundResponse alipayResponse = null;
        try {
            alipayResponse = AlipayUtil.getAlipayClient().execute(alipayRequest);
            if (alipayResponse.isSuccess()) {
                // 调用成功，则处理业务逻辑
                if ("10000".equals(alipayResponse.getCode())) {
                    // 订单创建成功
                    flag = true;
                    logger.info("订单退款结果：退款成功");
                } else {
                    logger.info("订单查询失败：" + alipayResponse.getMsg() + ":" + alipayResponse.getSubMsg());
                }
            }

        } catch (AlipayApiException e) {
            e.printStackTrace();
            return flag;
        }
        return flag;
    }

    /**
     * 微信退款接口
     * @param order 订单编号 refundFee 退款金额  payorder 预支付订单的prepayid, 验证用的
     */
    public JsonResult refundOrder(Order order, String refundFee, Payorder payorder,String registrationId) {
        int fee = new BigDecimal(refundFee).multiply(new BigDecimal(100)).intValue();
        final Map<String, Object> result = new HashMap<String, Object>();
        BigDecimal totalFee = order.getOrderMoney();
        int total = totalFee.multiply(new BigDecimal(100)).intValue();
        RefundReqData reqData = new RefundReqData("", order.getOrderNo(), "", order.getOrderNo(), total, fee, "", "");
        try {
            String responseStr = WXPay.requestRefundService(reqData);
            InterReqResData data=new InterReqResData("wxpay", "退款申请", reqData.toMap().toString(), responseStr);
            interReqResDataRepository.save(data);// 保存接口调用数据
            Map<String, Object> xml = XMLParser.getMapFromXML(responseStr);
            if ("SUCCESS".equals(xml.get("return_code"))) {
                if (!Signature.checkIsSignValidFromResponseString(responseStr)) {
                    return JsonResult.fail("退款失败,微信返回数据签名验证失败");
                }
                if ("SUCCESS".equals(xml.get("result_code"))) {
                    final String out_trade_no = (String) xml.get("out_trade_no");
                    String refund_id = (String) xml.get("refund_id");
                    int refund_fee = Integer.parseInt((String) xml.get("refund_fee"));
                    int total_fee = Integer.parseInt((String) xml.get("total_fee"));
                    result.put("orderNo", out_trade_no);
                    result.put("refundNo", out_trade_no);
                    result.put("thridrefundNo", refund_id);
                    result.put("refundWay", "wx_pay");
                    result.put("refundFee", refund_fee);
                    result.put("totalFee", total_fee);

                    Payorder p = new Payorder();
                    p.setOrderid(payorder.getOrderid());
                    p.setUserid(String.valueOf(payorder.getUserid()));
                    // 订单号
                    p.setPaytime(new Date());
                    BigDecimal pay = new BigDecimal("100");
                    // 交易金额
                    p.setPayMoney(fee);
                    p.setPayway("wx_pay");
                    p.setPaytype("APP");
                    p.setDealType(5);
                    p.setPaystatus("SUCCESS");
                    p.setPayMsg("订单退款");
                    payorderRepository.save(p); // 保存数据
                    Byte orderStatus = 2;
                    order.setOrderStatus(orderStatus);
                    orderRepository.save(order);
                    if(order.getReceiveId()!=null){
                        User receiver = userRepository.findByUserId(order.getReceiveId());
                        if (receiver!=null){
                            userRepository.updateUserByIdAndVersion(receiver.getUserVersion(),false,
                                    receiver.getReceiveCount()-1,receiver.getBalance(),order.getReceiveId());
                        }else {
                            return JsonResult.fail("接单司机查询无结果");
                        }
                    }
                    JpushClientUtil.sendToRegistrationId(registrationId,
                            "您订单号为" + order.getOrderNo() + "的订单退款成功", "退款通知", "退款通知",
                            "0");
                    Push push=new Push();
                    push.setUserId(order.getMailId());
                    push.setPushContent("您订单号为" + order.getOrderNo() + "的订单退款成功");
                    push.setCreateTime(new Date());
                    push.setPushUserType(0);
                    push.setPushType(1);
                    push.setPushStatus(0);
                    pushRepository.save(push);
                    return JsonResult.result(result);
                } else {
                    return JsonResult.fail((String) xml.get("err_code_des"));
                }
            } else {
                return JsonResult.fail((String) xml.get("return_msg"));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return JsonResult.result(result);

    }

    public List<Map<String,Object>> orderSorting(List<Map<String,Object>> orderList1){
        int size = orderList1.size();
        for (int i = 0; i < orderList1.size()-1; i++) {// ---》for循环选取第一个数
            for (int j = 0; j < size-1-i; j++) {// 原数组中，取出第一个数之后，相邻的另外一个数
                //比较两个整数的大小
                if ((int)orderList1.get(j).get("distance")>(int)orderList1.get(j+1).get("distance")) {
                    Map<String,Object> temp = orderList1.get(j);
                    //使用list集合的set方法，找到位置并将数字赋值到该位置
                    orderList1.set(j, orderList1.get(j+1));
                    orderList1.set(j+1,temp);
                }
            }
        }
        return orderList1;
    }


    public Map<String,Object> orderToMap(Order order){
        Map<String,Object> map = new HashMap<>();
        User user=new User();
        if(order.getIsHelp()!=null&&order.getIsHelp()==true){
            map.put("isHelp",order.getIsHelp());
            user = userRepository.findByUserId(order.getReceiveId());
        }else{
            user = userRepository.findByUserId(order.getMailId());
        }
        map.put("userPortrait",user.getUserPortrait());
        map.put("orderDistance",order.getOrderDistance());
        map.put("sendAddress",order.getSendAddress());
        map.put("recipientAddress",order.getRecipientAddress());
        map.put("orderMoney",order.getOrderMoney());
        map.put("orderNo",order.getOrderNo());
        map.put("isAppointment",order.getIsAppointment());
        map.put("distance",order.getDistance());
        map.put("orderVersion",order.getOrderVersion());
        map.put("mailId",order.getMailId());
        map.put("driverOrderMoney",order.getDriverOrderMoney());
        map.put("helpOrderVersion",order.getOrderVersion());

        if(order.getHelpOrderId()!=null){
            map.put("id",order.getHelpOrderId());
        }
        if(order.getOrderType()!=1){
            map.put("isCarry",order.getIsCarry());
        }
        return map;
    }

    public Page<Order> findOrderList(Integer pageNum, Integer size, Integer userId,Byte orderStatus){
        Sort sort = new Sort(Sort.Direction.ASC,"createTime"); //创建时间降序排序
        Pageable pageable = new PageRequest(pageNum,size,sort);
        Page<Order> orders = orderRepository.findByMailIdAndOrderStatus(userId,orderStatus,pageable);
        return orders;
    }

    public List<Map<String,Object>> getOrderList(List<Order> orderList,double latr,double lngr){
        List<Map<String,Object>> orderList1 = new ArrayList<>();
        List<Map<String,Object>> orderList2 = new ArrayList<>();
        List<Map<String,Object>> orderList3 = new ArrayList<>();
        List<Map<String,Object>> orderList4 = new ArrayList<>();
        List<Map<String,Object>> orderList5 = new ArrayList<>();
        List<Map<String,Object>> orderList6 = new ArrayList<>();
        for (Order or: orderList) {
            logger.info("s={}",latr+"/"+lngr+"/"+
                    Double.parseDouble(or.getSendLatitude())+"/"+Double.parseDouble(or.getSendLongitude()));
            double dis = LocationUtils.getDistance(latr,lngr,
                    Double.parseDouble(or.getSendLatitude()),Double.parseDouble(or.getSendLongitude()));
            int distc = (int)dis;
            logger.info("distc={}",dis);
            or.setDistance(distc);
            logger.info("orderList11.size()={}",orderList1.size());
            if (distc<3000){
                orderList1.add(orderToMap(or));
//                logger.info("orderList1.size()={}",orderList1.size());
//                if (orderList1.size()>5||(orderList1.size()+orderList2.size())>6){
//                    //冒泡算法
//                    orderList1.addAll(orderList2);
//                    orderList1 = orderSorting(orderList1);
//                    return orderList1;
//                }
            }else if(distc>3000&&distc<6000){
                orderList2.add(orderToMap(or));
            }else if(distc>6000&&distc<20000){
                orderList3.add(orderToMap(or));
            }
//            else if(distc>10000&&distc<15000){
//                orderList4.add(orderToMap(or));
//            }else if(distc>15000&&distc<20000){
//                orderList5.add(orderToMap(or));
//            }else {
//                orderList6.add(orderToMap(or));
//            }
        }
        logger.info("orderList1.size()={}",orderList1.size());
        logger.info("orderList2.size()={}",orderList2.size());
        if (orderList2.size()>0){
            orderList1.addAll(orderList2);
        }
        logger.info("orderList3.size()={}",orderList3.size());
        if (orderList3.size()>0){
            orderList1.addAll(orderList3);
        }
        logger.info("orderList4.size()={}",orderList4.size());
        if (orderList4.size()>0){
            orderList1.addAll(orderList4);
        }
        logger.info("orderList5.size()={}",orderList5.size());
        if (orderList5.size()>0){
            orderList1.addAll(orderList5);
        }
        logger.info("orderList6.size()={}",orderList6.size());
        if (orderList6.size()>0){
            orderList1.addAll(orderList6);
        }
        orderList1 = orderSorting(orderList1);
        return orderList1;
    }

    public Order findOrderByOrderNo(String orderNo){
        return orderRepository.findByOrderNo(orderNo);
    }


    public void pushAllDriver(String sendLongitude, String sendLatitude,Order order){
        List<Driver> driverList=driverRepository.findByDriverStateAndCity(1,order.getSendCity());
        for(Driver driver :driverList){
            try {
                RealTimeLocation realTimeLocation=realTimeLocationRepository.findByUserId(driver.getUser().getUserId());

                if(null != realTimeLocation){
                    Double dis = LocationUtils.getDistance(Double.parseDouble(realTimeLocation.getRealTimeLatitude()),Double.parseDouble(realTimeLocation.getRealTimeLongitude()),
                            Double.parseDouble(sendLatitude),Double.parseDouble(sendLongitude));
                    logger.info("dis={}",dis+"");
                    if (dis<20000&&(!order.getMailId().equals(driver.getUser().getUserId()))){
                        if(order.getIsAppointment()){
                            JpushClientUtil.sendToRegistrationId(driver.getUser().getRegistrationId(), order.getSendAddress()+"-"+order.getRecipientAddress()+"  预约"+order.getDriverOrderMoney() + "元。快来抢单啦！", "通知", "通知", "2");
                        }else {
                            JpushClientUtil.sendToRegistrationId(driver.getUser().getRegistrationId(), order.getSendAddress() + "-" + order.getRecipientAddress() + "  即时" + order.getDriverOrderMoney() + "元。快来抢单啦！", "通知", "通知", "2");
                        }
                        /*if(order.getOrderType()==9){
                            if(order.getIsAppointment()){
                                JpushClientUtil.sendToRegistrationId(driver.getUser().getRegistrationId(), order.getSendAddress()+"-"+order.getRecipientAddress()+"  预约"+order.getDriverOrderMoney()+"元。快来抢单啦！", "通知", "通知", "2");
                            }else{
                                JpushClientUtil.sendToRegistrationId(driver.getUser().getRegistrationId(), order.getSendAddress()+"-"+order.getRecipientAddress()+"  即时"+order.getDriverOrderMoney()+"元。快来抢单啦！", "通知", "通知", "2");
                            }

                        }else if(driver.getCarType().equals("1")&&(order.getOrderType()==1||(order.getOrderType()==8))){
                            if(order.getIsAppointment()){
                                JpushClientUtil.sendToRegistrationId(driver.getUser().getRegistrationId(), order.getSendAddress()+"-"+order.getRecipientAddress()+"  预约"+order.getDriverOrderMoney()+"元。快来抢单啦！", "通知", "通知", "2");
                            }else {
                                JpushClientUtil.sendToRegistrationId(driver.getUser().getRegistrationId(), order.getSendAddress() + "-" + order.getRecipientAddress() + "  即时" + order.getDriverOrderMoney() + "元。快来抢单啦！", "通知", "通知", "2");
                            }
                        }else  if((order.getOrderType().toString().equals(driver.getCarType()))){
                            if(order.getIsAppointment()){
                                JpushClientUtil.sendToRegistrationId(driver.getUser().getRegistrationId(), order.getSendAddress()+"-"+order.getRecipientAddress()+"  预约"+order.getDriverOrderMoney()+"元。快来抢单啦！", "通知", "通知", "2");
                            }else {
                                JpushClientUtil.sendToRegistrationId(driver.getUser().getRegistrationId(), order.getSendAddress() + "-" + order.getRecipientAddress() + "  即时" + order.getDriverOrderMoney() + "元。快来抢单啦！", "通知", "通知", "2");
                            }
                        }*/
                    }
                }
            }catch (Exception e){
                System.out.println(e);
            }

        }
    }


    public void pushAllHelperDriver(String helpLongitude,String helpLatitude,HelpOrder helpOrder,Integer userId){
        List<Driver> driverList=driverRepository.findByDriverState(1);
        for(Driver driver :driverList){
            try {
                RealTimeLocation realTimeLocation=realTimeLocationRepository.findByUserId(driver.getUser().getUserId());

                Double dis = LocationUtils.getDistance(Double.parseDouble(realTimeLocation.getRealTimeLatitude()),Double.parseDouble(realTimeLocation.getRealTimeLongitude()),
                        Double.parseDouble(helpLongitude),Double.parseDouble(helpLatitude));
                logger.info("dis={}",dis+"");
                if (dis<10000&&(!helpOrder.getHelpId().equals(driver.getUser().getUserId()))&&(!driver.getUser().getUserId().equals(userId))){
                    if(helpOrder.getHelpOrderType()==9){
                        JpushClientUtil.sendToRegistrationId(driver.getUser().getRegistrationId(), helpOrder.getHelpAddress()+"-"+helpOrder.getHelpRecipientAddress()+"  即时"+helpOrder.getHelperOrderMoney()+"元。快来抢单啦！", "通知", "通知", "2");
                    }else if(driver.getCarType().equals("1")&&(helpOrder.getHelpOrderType()==1||(helpOrder.getHelpOrderType()==8))){
                        JpushClientUtil.sendToRegistrationId(driver.getUser().getRegistrationId(), helpOrder.getHelpAddress()+"-"+helpOrder.getHelpRecipientAddress()+"  即时"+helpOrder.getHelperOrderMoney()+"元。快来抢单啦！", "通知", "通知", "2");
                    }else  if((helpOrder.getHelpOrderType().toString().equals(driver.getCarType()))){
                        JpushClientUtil.sendToRegistrationId(driver.getUser().getRegistrationId(), helpOrder.getHelpAddress()+"-"+helpOrder.getHelpRecipientAddress()+"  即时"+helpOrder.getHelperOrderMoney()+"元。快来抢单啦！", "通知", "通知", "2");
                    }
                }
            }catch (Exception e){
                System.out.println(e);
            }

        }
    }
}
