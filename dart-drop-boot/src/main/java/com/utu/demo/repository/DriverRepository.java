package com.utu.demo.repository;

import com.utu.demo.domain.Driver;
import com.utu.demo.domain.User;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Map;


public interface DriverRepository extends JpaRepository<Driver,Integer>, JpaSpecificationExecutor<Driver> {

    Driver findByDriverId(Integer driverId);

    Page<Driver> findAllByDriverStateAndCityAndDriverNameAndUser_UserPhone(Pageable pageable,Integer driverState,String driverCity,String driverName,String driverTel);

    List<Driver> findAllByDriverState(Integer driverState);
    @Query(value = "SELECT * FROM driver where user_id = ?1 LIMIT 1",nativeQuery = true)
    Driver findByUserId(Integer userId);

    List<Driver>findAllByDriverStateAndCityAndDriverNameAndUser_UserPhone(Integer driverState,String driverCity,String driverName,String driverTel);

    List<Driver>findAllByCityAndDriverNameAndUser_UserPhone(String driverCity,String driverName,String driverTel);

    Page<Driver> findAllByCityAndDriverNameAndUser_UserPhone(Pageable pageable,String driverCity,String driverName,String driverTel);

    List<Driver> findByUser_UserId(Integer userId);

    List<Driver> findByDriverStateAndUser_UserId(Integer driverState,Integer userId);

    List<Driver> findByDriverStateAndCity(Integer driverState,String city);


    @Query(value = "select COUNT(driver_id) from driver where DATE_FORMAT(create_date,'%Y-%m-%d') =:yesteday",nativeQuery = true)
    int findYestedayDrivers (@Param("yesteday")String yesteday);

    List<Driver> findByDriverState(Integer driverState);

    Long countByDriverState(Integer driverState);

    void deleteByDriverId(Integer driverId);

    @Override
    Page<Driver> findAll(Specification<Driver> specification, Pageable pageable);
    @Override
    List<Driver> findAll(Specification<Driver> var1);

    @Query(value = "select * from (SELECT d.driver_id,d.driver_name,d.id_card,u.sex,u.user_phone,d.license_type,d.create_date,d.last_date,d.car_num,d.city,d.car_type,d.driver_state from driver d ,`user` u WHERE u.user_id=d.user_id union SELECT driver_id,driver_name,id_card,sex,phone,license_type,create_date,last_date,car_num,city as t_city,car_type,driver_state from tempdriver) t WHERE t.city IN (:citys) ORDER BY t.create_date desc LIMIT :pageNum ,:pageSize",nativeQuery = true)
    List<Map<String,Object>> findAllDriverAndTempDriver(@Param("citys")List<String> citys,@Param("pageNum") Integer pageNum,@Param("pageSize") Integer pageSize);

    @Query(value = "select * from (SELECT d.driver_id,d.driver_name,d.id_card,u.sex,u.user_phone,d.license_type,d.create_date,d.last_date,d.car_num,d.city,d.car_type,d.driver_state from driver d ,`user` u WHERE u.user_id=d.user_id union SELECT driver_id,driver_name,id_card,sex,phone,license_type,create_date,last_date,car_num,city as t_city,car_type,driver_state from tempdriver) t WHERE t.city IN (:citys) ORDER BY t.create_date",nativeQuery = true)
    List<Map<String,Object>> findAllDriver(@Param("citys")List<String> citys);

    @Query(value = "select * from (SELECT d.driver_id,d.driver_name,d.id_card,u.sex,u.user_phone,d.license_type,d.create_date,d.last_date,d.car_num,d.city,d.car_type,d.driver_state from driver d ,`user` u WHERE u.user_id=d.user_id union SELECT driver_id,driver_name,id_card,sex,phone,license_type,create_date,last_date,car_num,city as t_city,car_type,driver_state from tempdriver) t ORDER BY t.create_date desc LIMIT ?1 ,?2",nativeQuery = true)
    List<Map<String,Object>> findAllDriverAndTempDriver(Integer pageNum,Integer pageSize);

    @Query(value = "select * from (SELECT d.driver_id,d.driver_name,d.id_card,u.sex,u.user_phone,d.license_type,d.create_date,d.last_date,d.car_num,d.city,d.car_type,d.driver_state from driver d ,`user` u WHERE u.user_id=d.user_id union SELECT driver_id,driver_name,id_card,sex,phone,license_type,create_date,last_date,car_num,city as t_city,car_type,driver_state from tempdriver) t ORDER BY t.create_date",nativeQuery = true)
    List<Map<String,Object>> findAllDriver();

    Page<Driver> findAllByCity(String city,Specification<Driver> specification, Pageable pageable);

    Page<Driver> findAllByCityIn(List<String> city,Specification<Driver> specification, Pageable pageable);

    @Transactional
    int deleteByUser(User user);

    /**
     * 获取已注册司机数量
     * @return
     */
    @Query(value = "SELECT COUNT(*) FROM driver", nativeQuery = true)
    int getAllDriverNum();

}
