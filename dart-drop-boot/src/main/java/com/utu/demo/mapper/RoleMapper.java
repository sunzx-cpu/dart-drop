package com.utu.demo.mapper;

import com.utu.demo.model.Role;
import com.utu.demo.model.RoleVo;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Map;

@Repository
public interface RoleMapper {
      int deleteByPrimaryKey(Long id);
//
//    int insert(Role record);
//
//    int insertSelective(Role record);
//
//    Role selectByPrimaryKey(Long id);
//
//    int updateByPrimaryKeySelective(Role record);
//
//    int updateByPrimaryKey(Role record);
//
//    List<RoleVo> selectAllRole();

    RoleVo selectAccountById(Long id);

//    Role selectRoleByRoleId(Long id);
//
//    List<Role> findRoleAll();
//
//    Map<String,Object> findRoleById(Long id);
}