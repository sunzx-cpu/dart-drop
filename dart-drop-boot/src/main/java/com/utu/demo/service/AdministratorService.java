package com.utu.demo.service;

import com.utu.demo.domain.Administrator;
import com.utu.demo.repository.AdministratorRepository;
import com.utu.demo.repository.CityRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class AdministratorService {

    @Autowired
    private AdministratorRepository repository;

    @Autowired
    private CityRepository cityRepository;

    public Administrator selectByName(String name){
        return repository.findByAdminName(name);
    }

    public Administrator findByNameAndPwd(String name,String pwd){
        return repository.findByAdminNameAndPassword(name,pwd);
    }

    /**
     * 获取当前账号包含的城市
     * @param account
     * @return
     */
    public List<String> getAccountCitys(Administrator account) {
        List<String> citys = new ArrayList<>();
        if (account.getProvinceId() == null) {
            if (account.getCityId() == null) {
                citys = null;
            }
        } else {
            if (account.getCityId() != null) {
                String city = cityRepository.findById(account.getCityId()).get().getCity();
                citys.add(city);
            } else {
                citys.addAll(cityRepository.findCityByProvinceId(account.getProvinceId()));
            }
        }
        return citys;
    }
}
