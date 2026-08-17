package com.utu.demo.repository;


import com.utu.demo.domain.Payorder;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;


public interface PayorderRepository extends JpaRepository<Payorder, Integer> {

    @Query(value = "SELECT * FROM pay_order where orderid = ?1 LIMIT 1",nativeQuery = true)
    Payorder findByOrderid(String orderNo);

    List<Payorder> findByPaystatusAndUseridAndDealTypeInOrderByPaytimeDesc(@Param("paystatus")String paystatus,
                                                          @Param("userid")String userid,@Param("dealType")List<Integer> dealType);

}
