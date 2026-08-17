package com.utu.demo.repository;

import com.utu.demo.domain.Push;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

public interface PushRepository  extends JpaRepository<Push,Integer> {

    /**
     * 根据推送用户id、用户类型、推送类型获取推送列表
     * @param userId
     * @param pushUserType
     * @param pushType
     * @return List<Push></>
     *
     */
    List<Push> findPushByUserIdAndPushUserTypeAndPushTypeOrderByCreateTime(Integer userId,Integer pushUserType,Integer pushType);

    /**
     * 根据推送用户id、用户类型、推送类型获取推送列表
     * @param userId
     * @param pushUserType
     * @return
     */
    List<Push> findPushByUserIdAndPushUserType(Integer userId,Integer pushUserType);

    @Transactional
    int deleteByUserId(Integer userId);
}
