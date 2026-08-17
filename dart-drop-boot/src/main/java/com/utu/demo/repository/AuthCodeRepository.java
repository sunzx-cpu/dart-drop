package com.utu.demo.repository;

import com.utu.demo.domain.AuthCodes;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.transaction.annotation.Transactional;

public interface AuthCodeRepository extends JpaRepository<AuthCodes, Integer> {

    @Query(value = "select * FROM auth_codes WHERE phone_num =:phone",nativeQuery = true)
    AuthCodes findAuthCodeByPhone(@Param("phone") String phone);

    @Modifying
    @Transactional
    @Query(value = "update auth_codes set auth_code = :acode where auth_code_id = :id",nativeQuery = true)
    void updateAuthCodeById(@Param("id") Integer id,@Param("acode") String acode);



}

