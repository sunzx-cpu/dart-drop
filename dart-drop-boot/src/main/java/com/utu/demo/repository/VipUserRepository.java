package com.utu.demo.repository;

import com.utu.demo.domain.Driver;
import com.utu.demo.domain.VipUser;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface VipUserRepository extends JpaRepository<VipUser,Integer> {

    VipUser findByVipUserId(Integer vipUserId);
    List<VipUser> findAllByVipState(Integer vipState);
    Page<VipUser> findAllByVipState(Pageable pageable,Integer vipState);
    List<VipUser> findByUser_UserId(Integer userId);

}
