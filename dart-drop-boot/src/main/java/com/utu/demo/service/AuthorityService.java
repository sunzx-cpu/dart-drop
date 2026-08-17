package com.utu.demo.service;

import com.utu.demo.model.Authority;
import com.utu.demo.repository.AuthorityRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AuthorityService {

    @Autowired
    private AuthorityRepository repository;

    /**
     * 通过角色id 查询角色 拥有的权限
     * @param id
     * @return
     */
    public List<Authority> findAuthorityByRoleId(Long id) {
        return repository.findAllByRoleId(id);
    }

    /**
     * 查询所有
     * @return
     */
    public List<Authority> selectAllAuth() {
        return repository.findAllByOrderByCreateDate();
    }
}
