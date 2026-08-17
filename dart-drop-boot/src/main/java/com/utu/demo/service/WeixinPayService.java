package com.utu.demo.service;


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
public class WeixinPayService {

    @Autowired
    private OrderRepository orderRepository;
    @Autowired
    private PayorderRepository payorderRepository;
    @Autowired
    private UserRepository userRepository;


    @Transactional
    public void updateInfor(String orderNo,String tid,int total_fee){
        // 获取支付订单id
        Payorder payorder = payorderRepository.findByOrderid(orderNo);
        if(null != payorder){
            payorder.setPayMoney(total_fee);
            payorder.setPaystatus("SUCCESS");
            payorder.setThriedTraidNo(tid);
            // 修改支付订单状态
            payorderRepository.save(payorder);
        }

        /** 修改订单支付时间 */
        Byte payType = 2;
        orderRepository.updateOrderForPayTime(payorder.getPaytime(),true,payType,orderNo);

        //根据订单号判断是否为充值订单
        boolean b = "rc".equals(orderNo.substring(0,2));
        if (b){
            Integer userId = Integer.parseInt(orderNo.substring(2,8));
            User user = userRepository.findByUserId(userId);
            userRepository.updateUserByIdAndVersion(user.getUserVersion(),false,user.getReceiveCount(),user.getBalance().add(new BigDecimal(total_fee/100)),userId);
        }
    }
}
