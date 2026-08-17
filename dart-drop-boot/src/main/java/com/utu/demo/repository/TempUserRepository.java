package com.utu.demo.repository;

import com.utu.demo.domain.TempUser;
import com.utu.demo.domain.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface TempUserRepository extends JpaRepository<TempUser, Integer>{
    @Query(value = "SELECT * FROM tempuser UNION SELECT * FROM user ",nativeQuery = true)
    List<TempUser> findAllUser();
}
