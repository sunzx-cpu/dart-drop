package com.utu.demo.repository;


import com.utu.demo.domain.TempUser;
import com.utu.demo.domain.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;


public interface UserRepository extends JpaRepository<User, Integer> {


    User findByUserPhone(String phone);

    User findByUserId(Integer userId);

    User findUserByUserId(Integer userId);

    @Modifying
    @Transactional
    @Query(value = "UPDATE user set user_version =:userVersion +1 ,is_frist =:isFrist , receive_count =:receiveCount,balance =:balance WHERE user_id =:userId and user_version =:userVersion",nativeQuery = true)
    int updateUserByIdAndVersion(@Param("userVersion")Integer userVersion,@Param("isFrist")boolean isFrist, @Param("receiveCount")Integer receiveCount, @Param("balance")BigDecimal balance, @Param("userId")Integer userId);

    User findByInviteCode(String inviteCode);

    @Query(value = "select COUNT(user_id) from user where DATE_FORMAT(register_time,'%Y-%m-%d') =:yesteday",nativeQuery = true)
    int findYestedayUsers (@Param("yesteday")String yesteday);

    List<User> findByIsDriver(Boolean isDriver);

    @Query(value = "SELECT * from (SELECT t.user_id,t.user_phone,t.balance,t.is_driver,t.nick_name,t.real_name,t.sex,t.is_vip,t.is_frist,t.register_time,t.last_date from `tempuser` t UNION SELECT u.user_id,u.user_phone,u.balance,u.is_driver,u.nick_name,u.real_name,u.sex,u.is_vip,u.is_frist,u.register_time,u.last_date FROM `user` u) a ORDER BY a.register_time desc LIMIT ?1,?2",nativeQuery = true)
    List<Map<String,Object>> findAllUser(Integer pageNum,Integer pageSize);

    @Query(value = "SELECT * from (SELECT t.user_id,t.user_phone,t.balance,t.is_driver,t.nick_name,t.real_name,t.sex,t.is_vip,t.is_frist,t.register_time,t.last_date from `tempuser` t UNION SELECT u.user_id,u.user_phone,u.balance,u.is_driver,u.nick_name,u.real_name,u.sex,u.is_vip,u.is_frist,u.register_time,u.last_date FROM `user` u) a where a.user_phone like CONCAT('%',?1,'%') ORDER BY a.register_time desc LIMIT ?2,?3",nativeQuery = true)
    List<Map<String,Object>> findAllUser(String userPhone,Integer pageNum,Integer pageSize);

    @Query(value = "SELECT count(*) from (SELECT t.user_id,t.user_phone,t.balance,t.is_driver,t.nick_name,t.real_name,t.sex,t.is_vip,t.is_frist,t.register_time,t.last_date from `tempuser` t UNION SELECT u.user_id,u.user_phone,u.balance,u.is_driver,u.nick_name,u.real_name,u.sex,u.is_vip,u.is_frist,u.register_time,u.last_date FROM `user` u) a",nativeQuery = true)
    Integer countAllUser();

    @Query(value = "SELECT count(*) from (SELECT t.user_id,t.user_phone,t.balance,t.is_driver,t.nick_name,t.real_name,t.sex,t.is_vip,t.is_frist,t.register_time,t.last_date from `tempuser` t UNION SELECT u.user_id,u.user_phone,u.balance,u.is_driver,u.nick_name,u.real_name,u.sex,u.is_vip,u.is_frist,u.register_time,u.last_date FROM `user` u) a where a.user_phone like %?1% ",nativeQuery = true)
    Integer countAllUser(String userPhone);

    @Transactional
    int deleteByUserPhone(String userPhone);

    /**
     * 根据用户手机号码查询用户是否是否已经注册
     * @param userPhone
     * @return
     */
    @Query(value = "SELECT * FROM user WHERE user_phone =:userPhone" ,nativeQuery = true)
    List<User> getUserListByPhone(@Param("userPhone")String userPhone);

    /**
     * 获取被邀请注册用户数量
     * @param invitedType
     * @return
     */
    @Query(value = "select COUNT(user_id) from user where is_invited =:invitedType", nativeQuery = true)
    int findUserByIsInvited(Integer invitedType);

    /**
     * 获取注册用户总数量
     * @return
     */
    @Query(value = "SELECT COUNT(*) FROM user", nativeQuery = true)
    int getAllUserNum();

}
