package com.utu.demo.service;

import com.utu.demo.domain.Cash;
import com.utu.demo.domain.Payorder;
import com.utu.demo.domain.User;
import com.utu.demo.repository.CashRepository;
import com.utu.demo.repository.PayorderRepository;
import com.utu.demo.repository.UserRepository;
import com.utu.demo.util.UuId;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

@Service
public class CashService {
    @Autowired
    private CashRepository cashRepository;
    @Autowired
    private UserRepository userRepository;
    @Autowired
    private PayorderRepository payorderRepository;

    private final static Logger logger = LoggerFactory.getLogger(CashService.class);

    @Transactional
    public Cash saveCash(Cash cash){
        User user=userRepository.findUserByUserId(cash.getUser().getUserId());
        BigDecimal result=user.getBalance().subtract(cash.getValue());
        user.setBalance(result);
        userRepository.save(user);
        cash.setCreateDate(new Date());
        cash.setCashState(0);

        Cash cash1 = cashRepository.save(cash);

        //存入PayOrder表
        Payorder payorder = new Payorder();
        payorder.setDealType(4);
        payorder.setIsrefund(false);
        payorder.setPayMoney(cash.getValue().intValue()*100);
        payorder.setPayMsg("提现");
        payorder.setUserid(user.getUserId()+"");
        payorder.setOrderid("tx"+cash1.getCashId());
        payorder.setPaystatus("SUCCESS");
        payorder.setPaytime(new Date());
        payorderRepository.save(payorder);
        return cash1;
    }

    public Page<Cash> findAll(Pageable pageable){
        return cashRepository.findAll(pageable);
    }
    public Page<Cash> findAllByCashState(Pageable pageable,Integer cashState){
        return cashRepository.findAllByCashState(pageable,cashState);
    }

    public Cash findByCashId(Integer cashId){
        return cashRepository.findByCashId(cashId);
    }
    @Transactional
    public Cash save(Cash cash){
        if (cash.getCashState()==2){
            User user=userRepository.findUserByUserId(cash.getUser().getUserId());
            user.setBalance(user.getBalance().add(cash.getValue()));
            userRepository.save(user);
            //更改资金记录状态 PayOrder
            Payorder po = payorderRepository.findByOrderid("tx"+cash.getCashId());
            po.setPaystatus("fail");
            po.setIsrefund(true);
            payorderRepository.save(po);
        }
        return cashRepository.save(cash);
    }

    public List<Cash> findAllByCashState(Integer cashState){
        return cashRepository.findAllByCashState(cashState);
    }

    public List<Cash> findAll(){
        return cashRepository.findAll();
    }
}
