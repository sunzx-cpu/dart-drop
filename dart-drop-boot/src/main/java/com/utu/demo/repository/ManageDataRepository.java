package com.utu.demo.repository;


import com.utu.demo.domain.ManageData;
import com.utu.demo.domain.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;


public interface ManageDataRepository extends JpaRepository<ManageData, Integer> {

    @Modifying
    @Transactional
    @Query(value = "UPDATE manage_data set data1 =:data1 , data2 =:data2 ,data3 =:data3 ,data4 =:data4 ,data5 =:data5 ,data6 =:data6 , data7 =:data7 ,data8 =:data8 ,data9 =:data9 ,data10 =:data10 WHERE id = 1 ", nativeQuery = true)
    int updateManageDataById(@Param("data1") Integer data1,
                             @Param("data2") Integer data2,
                             @Param("data3") Integer data3,
                             @Param("data4") Integer data4,
                             @Param("data5") Integer data5,
                             @Param("data6") Integer data6,
                             @Param("data7") Integer data7,
                             @Param("data8") Integer data8,
                             @Param("data9") Integer data9,
                             @Param("data10") Integer data10);

}
