package com.utu.demo.repository;

import com.utu.demo.domain.HelpOrder;
import org.hibernate.criterion.Order;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface HelpOrderRepository extends JpaRepository<HelpOrder,Integer> {

    List<HelpOrder> findAllByOrderNoAndHelpOrderStatusNot(String orderNo,Byte helpOrderStatus);

    List<HelpOrder> findByHelpOrderStatusAndHelperIdIsNull(Byte orderStatus);

    List<HelpOrder> findByOrderNoAndHelpOrderStatus(String orderNo,Byte HelpOrderStatus);

    HelpOrder findByIdAndHelpOrderVersion(int id,Integer orderVersion);
    List<HelpOrder> findByHelpOrderStatusAndHelperId(Byte orderStatus,Integer helperId);
    List<HelpOrder> findByHelpOrderStatusAndHelpId(Byte orderStatus,Integer helpId);

    List<HelpOrder> findByHelpOrderStatusAndHelperIdIsNullAndHelpOrderTypeLessThanEqual(Byte orderStatus,Byte orderType);
    List<HelpOrder> findByHelpOrderStatusAndHelperIdIsNullAndHelpOrderType(Byte orderStatus,Byte orderType);


}
