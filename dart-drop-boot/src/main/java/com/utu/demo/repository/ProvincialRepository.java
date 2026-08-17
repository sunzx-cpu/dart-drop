package com.utu.demo.repository;

import com.utu.demo.domain.Provincial;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ProvincialRepository extends JpaRepository <Provincial,Integer>{
    List<Provincial> findByProvince(String province);

    Provincial findByPid(Integer pid);

    List<Provincial> findAll();
}
