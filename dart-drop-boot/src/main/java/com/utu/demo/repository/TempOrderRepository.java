package com.utu.demo.repository;

import com.utu.demo.domain.TempOrder;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import javax.persistence.Id;

public interface TempOrderRepository extends JpaRepository<TempOrder, Integer> {

    @Query(value = "SELECT * FROM temporder LIMIT ?1,?2",nativeQuery = true)
    TempOrder findOneByRandom(Integer first,Integer last);
}
