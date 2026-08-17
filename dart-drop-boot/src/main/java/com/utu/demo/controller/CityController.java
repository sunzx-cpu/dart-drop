package com.utu.demo.controller;

import com.utu.demo.domain.Administrator;
import com.utu.demo.domain.City;
import com.utu.demo.domain.Provincial;
import com.utu.demo.repository.AdministratorRepository;
import com.utu.demo.repository.CityRepository;
import com.utu.demo.repository.ProvincialRepository;
import com.utu.demo.util.JsonResult;
import org.apache.http.HttpRequest;
import org.apache.http.util.TextUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.ModelAndView;

import java.util.ArrayList;
import java.util.List;

@RestController
public class CityController {
    @Autowired
    private AdministratorRepository administratorRepository;

    @Autowired
    private CityRepository cityRepository;

    @Autowired
    private ProvincialRepository provincialRepository;
    /**
     * 后台城市显示
     * @param name
     * @return
     */
    @RequestMapping("/city")
    public ModelAndView showCity(String name,String provinceName,HttpRequest httpRequest){

        Administrator administrator = administratorRepository.findByAdminName(name);
        ModelAndView modelAndView=new ModelAndView("city");
        List<Provincial> provincials=provincialRepository.findAll();
        List<City> cities = new ArrayList<>();
        Provincial provincial;
        if(!TextUtils.isEmpty(provinceName)){
            cities=cityRepository.findByProvincial_Province(provinceName);
            modelAndView.addObject("provinceName",provinceName);
            provincial=provincialRepository.findByProvince(provinceName).get(0);
            modelAndView.addObject("pid",provincial.getPid());
//            modelAndView.addObject("",);
        }else{
            cities=cityRepository.findByProvincial_Province("浙江省");
            modelAndView.addObject("pid",12);
        }
        int count=0;
        for(City city:cities){
            if(city.getIsOpen()){
                count++;
            }
        }
        if(count==cities.size()){
            modelAndView.addObject("allSelect",true);
        }else{
            modelAndView.addObject("allSelect",false);
        }
        modelAndView.addObject("adminInfo",administrator);
        modelAndView.addObject("cities",cities);
        modelAndView.addObject("provincials",provincials);
        return modelAndView;
    }

    @RequestMapping("/selectCity")
    public City selectCity(String city,HttpRequest httpRequest){
        City cities=cityRepository.findByCity(city).get(0);
            if(cities.getIsOpen()){
                cities.setIsOpen(false);
            }else{
                cities.setIsOpen(true);
            }

        City newCity=cityRepository.save(cities);
        return  newCity;
    }

    @RequestMapping("/unSelectCity")
    public City unSelectCity(String city,HttpRequest httpRequest){
        City cities=cityRepository.findByCity(city).get(0);
            cities.setIsOpen(false);
        City newCity=cityRepository.save(cities);
        return  newCity;
    }

    @RequestMapping("/selectAllCity")
    public List<City> selectAllCity(Integer pid,HttpRequest httpRequest){
        List<City> cities=cityRepository.findByProvincial_Pid(pid);
        List<City> newCities=new ArrayList<>();
        for (City city:cities){
            city.setIsOpen(true);
            City newCity=cityRepository.save(city);
            newCities.add(newCity);
        }
        return  newCities;
    }

    @RequestMapping("/unSelectAllCity")
    public List<City> unSelectAllCity(Integer pid,HttpRequest httpRequest){
        List<City> cities=cityRepository.findByProvincial_Pid(pid);
        List<City> newCities=new ArrayList<>();
        for (City city:cities){
            city.setIsOpen(false);
            City newCity=cityRepository.save(city);
            newCities.add(newCity);
        }
        return  newCities;
    }
}
