package com.utu.demo.repository;

import com.utu.demo.domain.PriceConfig;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;


public interface PriceConfigRepository extends JpaRepository<PriceConfig, Integer> {
//    @Query(value = "select * from price_config where id=?1" ,nativeQuery = true)
    PriceConfig findPriceConfigById(Integer id);

    List<PriceConfig> findByCityId(Integer cityId);

    PriceConfig findByCarTypeAndCityId(Integer carType,Integer cityId);
}
