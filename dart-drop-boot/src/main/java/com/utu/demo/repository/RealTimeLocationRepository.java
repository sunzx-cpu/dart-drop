package com.utu.demo.repository;

import com.utu.demo.domain.RealTimeLocation;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface RealTimeLocationRepository extends JpaRepository<RealTimeLocation, Integer> {

    @Query(value = "SELECT * FROM real_time_location where user_id = ?1 order by create_time desc LIMIT 1",nativeQuery = true)
    RealTimeLocation findByUserId(Integer userId);

    Integer countByUserId(Integer userId);

    RealTimeLocation findRealTimeLocationById(Integer id);


}
