package com.utu.demo.repository;

import com.utu.demo.domain.Administrator;
import com.utu.demo.domain.LoginLog;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.transaction.annotation.Transactional;


import java.util.List;


public interface AdministratorRepository extends JpaRepository<Administrator, Integer> {

    Administrator findByAdminName(String name);

    Administrator findByAdminId(Integer aid);

    Administrator findByAdminNameAndPassword(String adminName,String pwd);

    Page<Administrator> findAllByCityId(Integer cityId, Pageable pageable);

    Page<Administrator> findAllByProvinceId(Integer provinceId, Pageable pageable);

    @Transactional
    @Modifying
    @Query(value = "delete from administrator WHERE admin_id =:aid",nativeQuery = true)
    int deleteAdminByAdminId(@Param("aid")Integer aid);


    @Modifying
    @Transactional
    @Query(value = "UPDATE administrator set password =:newPwd WHERE admin_id =:adminId ",nativeQuery = true)
    int updatePassword(@Param("newPwd")String newPwd,@Param("adminId")Integer adminId);

    List<Administrator> findAllByRoleId(Long id);

    @Modifying
    @Transactional
    @Query(value = "UPDATE administrator set role_id = NULL WHERE admin_id =?1 ",nativeQuery = true)
    int updateRoleIdById(Integer adminId);

}
