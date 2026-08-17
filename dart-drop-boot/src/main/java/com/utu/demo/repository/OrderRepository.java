package com.utu.demo.repository;


import com.utu.demo.domain.Order;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.transaction.annotation.Transactional;

import javax.persistence.criteria.CriteriaBuilder;
import java.math.BigDecimal;
import java.util.Date;
import java.util.List;
import java.util.Map;


public interface OrderRepository extends JpaRepository<Order, Integer> {
    @Modifying
    @Transactional
    @Query(value = "UPDATE bd_order set pay_time =:payTime,appointment_date =:payTime,is_pay=:isPay,pay_type=:payType WHERE order_no =:orderNo",nativeQuery = true)
    void updateOrderForPayTime(@Param("payTime") Date payTime, @Param("isPay") boolean isPay, @Param("payType") Byte payType, @Param("orderNo") String orderNo);

    Order findByOrderNoAndOrderVersion(String orderNo, Integer orderVersion);

    Order findByOrderNo(String orderNo);

    @Modifying
    @Transactional
    @Query(value = "UPDATE bd_order set receive_city =:receiveCity,receive_county =:receiveCounty,receive_address =:receiveAddress,order_version =:orderVersion +1 , receive_id =:receiveId,receive_time =:receiveTime,single_longitude =:singleLongitude,single_latitudes =:singleLatitudes WHERE order_no =:orderNo and order_version =:orderVersion",nativeQuery = true)
    int updateOrderByNoAndVersion(@Param("receiveCity") String receiveCity, @Param("receiveCounty") String receiveCounty, @Param("receiveAddress") String receiveAddress,
                                  @Param("orderVersion") Integer orderVersion, @Param("receiveId") Integer receiveId,
                                  @Param("receiveTime") Date receiveTime, @Param("orderNo") String orderNo,
                                  @Param("singleLongitude") String singleLongitude, @Param("singleLatitudes") String singleLatitudes);

    Page<Order> findByOrderStatusAndIsPayAndOrderMoneyLessThanAndSendCityIn(Byte orderStatus, boolean isPay, Pageable pageable, BigDecimal orderMoney, List<String> citys);

    Page<Order> findByOrderStatusAndIsPayAndOrderMoneyLessThan(Byte orderStatus, boolean isPay, Pageable pageable, BigDecimal orderMoney);

    Page<Order> findByIsPay(boolean isPay, Pageable pageable);

    Page<Order> findByMailIdAndOrderStatus(Integer mailId, Byte orderStatus, Pageable pageable);

    Page<Order> findByMailIdAndOrderStatusAndPayTimeNotNull(Integer mailId, Byte orderStatus, Pageable pageable);

    Page<Order> findByReceiveIdAndOrderStatus(Integer receiveId, Byte orderStatus, Pageable pageable);

//    Page<Order> findByOrderStatusAndOrderTypeAndIsPayAndMailIdNotAndPayTimeNotNullAndReceiveIdIsNullAndAppointmentDateBetweenAndOrderTypeBefore(Byte orderStatus,Byte driverType,boolean isPay,Integer mailId, Date toTime,Date afterTime,Byte orderType,Pageable pageable);

    Page<Order> findByOrderStatusAndOrderTypeLessThanEqualAndIsPayAndMailIdNotAndPayTimeNotNullAndReceiveIdIsNullAndAppointmentDateBetween(Byte orderStatus, Byte driverType, boolean isPay, Integer mailId, Date fromTime, Date toTime, Pageable pageable);

    Page<Order> findByOrderStatusAndOrderTypeAndIsPayAndMailIdNotAndPayTimeNotNullAndReceiveIdIsNullAndAppointmentDateBetween(Byte orderStatus, Byte driverType, boolean isPay, Integer mailId, Date fromTime, Date toTime, Pageable pageable);

    Page<Order> findByMailIdAndOrderStatusAndIsBill(Integer mailId, Byte orderStatus, boolean isBill, Pageable pageable);

    List<Order> findByMailIdAndOrderStatusAndIsBill(Integer mailId, Byte orderStatus, boolean isBill);

    List<Order> findByMailIdAndOrderStatusOrderByCreateTimeDesc(Integer mailId, Byte orderStatus);

    List<Order> findByOrderStatus(Byte orderStatus);

    List<Order> findByReceiveId(Integer receiveId);

    List<Order> findAllByInvoice_InvoiceId(Integer invoiceId);

    @Query(value = "select * from (SELECT o.order_no,o.send_city,o.send_county,o.send_house_num,o.recipient_city,o.recipient_county,o.recipient_address,o.goods,o.pay_time,o.sign_time,o.complete_time,o.pay_type,o.order_type,o.send_address,o.receive_address,o.recipient_name,o.recipient_phone,o.is_appointment,o.order_money,o.order_status,o.receive_id,o.receive_time,o.send_name,o.mail_id from bd_order o union SELECT t.order_no,t.send_city AS t_send_city,t.send_county,t.send_house_num,t.recipient_city,t.recipient_county,t.recipient_address,t.goods,t.pay_time,t.sign_time,t.complete_time,t.pay_type,t.order_type,t.send_address,t.receive_address,t.recipient_name,t.recipient_phone,t.is_appointment,t.order_money,t.order_status,t.receive_id,t.receive_time,t.send_name,t.mail_id from temporder t) r WHERE r.send_city IN (:citys) ORDER BY r.pay_time desc LIMIT :pageNum ,:pageSize",nativeQuery = true)
    List<Map<String,Object>> findAllOrder(@Param("citys")List<String> citys,@Param("pageNum") Integer pageNum,@Param("pageSize") Integer pageSize);
    @Query(value = "select * from (SELECT o.order_no,o.send_city,o.send_county,o.send_house_num,o.recipient_city,o.recipient_county,o.recipient_address,o.goods,o.pay_time,o.sign_time,o.complete_time,o.pay_type,o.order_type,o.send_address,o.receive_address,o.recipient_name,o.recipient_phone,o.is_appointment,o.order_money,o.order_status,o.receive_id,o.receive_time,o.send_name,o.mail_id from bd_order o union SELECT t.order_no,t.send_city AS t_send_city,t.send_county,t.send_house_num,t.recipient_city,t.recipient_county,t.recipient_address,t.goods,t.pay_time,t.sign_time,t.complete_time,t.pay_type,t.order_type,t.send_address,t.receive_address,t.recipient_name,t.recipient_phone,t.is_appointment,t.order_money,t.order_status,t.receive_id,t.receive_time,t.send_name,t.mail_id from temporder t) r WHERE r.send_city IN (:citys) ORDER BY r.pay_time",nativeQuery = true)
    List<Map<String,Object>> findAllOrderAndTempOrder(@Param("citys")List<String> citys);

    @Query(value = "select * from (SELECT o.order_no,o.send_city,o.send_county,o.send_house_num,o.recipient_city,o.recipient_county,o.recipient_address,o.goods,o.pay_time,o.sign_time,o.complete_time,o.pay_type,o.order_type,o.send_address,o.receive_address,o.recipient_name,o.recipient_phone,o.is_appointment,o.order_money,o.order_status,o.receive_id,o.receive_time,o.send_name,o.mail_id from bd_order o union SELECT t.order_no,t.send_city AS t_send_city,t.send_county,t.send_house_num,t.recipient_city,t.recipient_county,t.recipient_address,t.goods,t.pay_time,t.sign_time,t.complete_time,t.pay_type,t.order_type,t.send_address,t.receive_address,t.recipient_name,t.recipient_phone,t.is_appointment,t.order_money,t.order_status,t.receive_id,t.receive_time,t.send_name,t.mail_id from temporder t) r ORDER BY r.pay_time desc LIMIT ?1 ,?2",nativeQuery = true)
    List<Map<String,Object>> findAllOrder(Integer pageNum,Integer pageSize);
    @Query(value = "select * from (SELECT o.order_no,o.send_city,o.send_county,o.send_house_num,o.recipient_city,o.recipient_county,o.recipient_address,o.goods,o.pay_time,o.sign_time,o.complete_time,o.pay_type,o.order_type,o.send_address,o.receive_address,o.recipient_name,o.recipient_phone,o.is_appointment,o.order_money,o.order_status,o.receive_id,o.receive_time,o.send_name,o.mail_id from bd_order o union SELECT t.order_no,t.send_city AS t_send_city,t.send_county,t.send_house_num,t.recipient_city,t.recipient_county,t.recipient_address,t.goods,t.pay_time,t.sign_time,t.complete_time,t.pay_type,t.order_type,t.send_address,t.receive_address,t.recipient_name,t.recipient_phone,t.is_appointment,t.order_money,t.order_status,t.receive_id,t.receive_time,t.send_name,t.mail_id from temporder t) r ORDER BY r.pay_time",nativeQuery = true)
    List<Map<String,Object>> findAllOrderAndTempOrder();


}
