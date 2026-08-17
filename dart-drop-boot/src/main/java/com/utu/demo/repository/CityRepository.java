package com.utu.demo.repository;

import com.utu.demo.domain.City;
import com.utu.demo.domain.Provincial;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface CityRepository extends JpaRepository<City,Integer> {

    List<City> findByProvincial_Province(String province);

    List<City> findByCity(String city);

    List<City> findByProvincial_Pid(Integer pid);

    List<City> findByIsOpen(Boolean isOpen);

    @Query(value = "select c.city from city c where c.pid=?1",nativeQuery = true)
    List<String> findCityByProvinceId(Integer pid);

    List<City> findByProvincial(Provincial pro);

    City findByCid(Integer cid);

    City findByCityEquals(String cityName);
}
