package com.utu.demo.service;

import com.utu.demo.domain.Order;
import com.utu.demo.domain.Payorder;
import com.utu.demo.domain.User;
import com.utu.demo.repository.OrderRepository;
import com.utu.demo.repository.PayorderRepository;
import com.utu.demo.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.Date;

@Service
public class AliPayService {
    @Autowired
    private OrderRepository orderRepository;
    @Autowired
    private PayorderRepository payorderRepository;
    @Autowired
    private UserRepository userRepository;
    @Autowired
    private OrderService orderService;
    @Transactional
    public void updateInform(String trade_no,String out_trade_no){

        Payorder pay = payorderRepository.findByOrderid(out_trade_no);
        if (pay != null) {
            pay.setPaystatus("SUCCESS");
            pay.setThriedTraidNo(trade_no);
            // 将预支付订单修改为支付订单
            payorderRepository.save(pay);
        }
        /** 修改订单支付时间 */
        Byte payType = 1;
        orderRepository.updateOrderForPayTime(pay.getPaytime(),true,payType,out_trade_no);
        Order order=orderRepository.findByOrderNo(out_trade_no);
        new Thread (new Runnable(){
            @Override
            public void run(){
                //异步逻辑
                orderService.pushAllDriver(order.getSendLongitude(),order.getSendLatitude(),order);
            }
        }).start();
        //根据订单号判断是否为充值订单
        boolean b = "rc".equals(out_trade_no.substring(0,2));
        if (b){
            Integer userId = Integer.parseInt(out_trade_no.substring(2,8));
            User user = userRepository.findByUserId(userId);
            userRepository.updateUserByIdAndVersion(user.getUserVersion(),false,user.getReceiveCount(),user.getBalance().add(new BigDecimal(pay.getPayMoney()/100)),userId);
        }

    }

}
