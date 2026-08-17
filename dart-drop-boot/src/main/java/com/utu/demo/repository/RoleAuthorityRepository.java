package com.utu.demo.repository;

import com.utu.demo.model.RoleAuthority;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

public interface RoleAuthorityRepository extends JpaRepository<RoleAuthority, Long>{

    //通过roleId删除数据
    @Modifying
    @Transactional
    @Query(value = "DELETE FROM role_authority where role_id = ?1",nativeQuery = true)
    int deleteByRoleId(Long roleId);

    //通过roleId查询所拥有的权限
    @Query(value = "select auth_id as authId from role_authority where role_id = ?1",nativeQuery = true)
    List<Long> findAuthIdByRoleId(Long id);


}
