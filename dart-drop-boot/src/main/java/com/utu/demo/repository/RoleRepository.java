package com.utu.demo.repository;

import com.utu.demo.model.Role;
import com.utu.demo.model.RoleVo;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;


public interface RoleRepository extends JpaRepository<Role, Long> {

    @Query(value = "select r.*" +
            "    from role r" +
            "    where 1=1" +
            "    GROUP BY r.id" +
            "    ORDER BY ?#{#pageable}",
            countQuery="select count(*)" +
                    "    from role r" +
                    "    where 1=1" +
                    "    GROUP BY r.id", nativeQuery = true)
    Page<Role> selectAllRole(Pageable pageable);

    @Query(value = "select r.*,IF(count(a.admin_name)=0,'',count(a.admin_name)) as num,IFNULL(group_concat(a.admin_name),'') as account" +
            "    from role r" +
            "    LEFT JOIN administrator a ON r.id = a.role_id" +
            "    where 1=1 "+
            "    GROUP BY r.id" +
            "    ORDER BY ?#{#pageable}",
            countQuery="select count(*)" +
                    "    from role r" +
                    "    LEFT JOIN administrator a ON r.id = a.role_id" +
                    "    where 1=1" +
                    "    GROUP BY r.id", nativeQuery = true)
    Page<Object[]> selectAllRole1(Pageable pageable);

    @Query(value = " select r .*,IF(count(a.admin_name)=0,'',count(a.admin_name)) as num,IFNULL(group_concat(a.admin_name),'') as account" +
            "    from role r" +
            "    LEFT JOIN administrator a ON r.id = a.role_id" +
            "    where r.id = ?1 GROUP BY r.id",nativeQuery = true)
    RoleVo selectAccountById(Long id);

    @Query(value = "select * from role where ISNULL(role_sign)",nativeQuery = true)
    List<Role> queryRoleAll();
}
