package com.utu.demo.repository;

import com.utu.demo.domain.Soldier;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface SoldierRepository extends JpaRepository<Soldier, Integer> {

    List<Soldier> findByUser_UserId(Integer userId);

    List<Soldier> findAllBySoldierState(Integer soldierState);

    Page<Soldier> findAllBySoldierState(Pageable pageable,Integer soldierState);

    Soldier findBySoldierId(Integer soldierId);
}
