package com.utu.demo.repository;

import com.utu.demo.domain.Driver;
import com.utu.demo.domain.TempDriver;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TempDriverRepository extends JpaRepository<TempDriver,Integer> {
    List<TempDriver> findByDriverState(Integer driverState);

    Long countByDriverState(Integer driverState);

}
