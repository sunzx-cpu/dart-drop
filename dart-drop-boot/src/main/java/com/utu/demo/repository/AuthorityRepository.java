package com.utu.demo.repository;

import com.utu.demo.model.Authority;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface AuthorityRepository extends JpaRepository<Authority, Long> {

    //通过等级查询权限信息
    List<Authority> findAllByAuthLevel(Integer authLevel);

    //通过id查询子集
    List<Authority> findAllByParentId(Long id);

    @Query(value = "  SELECT a.id,a.auth_name,a.parent_id,a.auth_sign,a.auth_level,a.auth_type_id,a.create_date,a.memo" +
            "    FROM authority a" +
            "    LEFT JOIN role_authority ra ON ra.auth_id = a.id" +
            "    WHERE ra.role_id = :roleId" +
            "    ORDER BY a.create_date ASC",nativeQuery = true)
    List<Authority> findAllByRoleId(@Param("roleId") Long roleId);

    List<Authority> findAllByOrderByCreateDate();


}
