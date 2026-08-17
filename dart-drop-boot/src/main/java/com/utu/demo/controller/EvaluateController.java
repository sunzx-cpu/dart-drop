package com.utu.demo.controller;

import com.utu.demo.domain.Administrator;
import com.utu.demo.domain.DataForGrid;
import com.utu.demo.domain.Evaluate;
import com.utu.demo.domain.Soldier;
import com.utu.demo.repository.AdministratorRepository;
import com.utu.demo.repository.EvaluateRepository;
import com.utu.demo.service.EvaluateService;
import com.utu.demo.util.StringUtil;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.ModelAndView;

import javax.persistence.criteria.CriteriaBuilder;
import javax.persistence.criteria.CriteriaQuery;
import javax.persistence.criteria.Predicate;
import javax.persistence.criteria.Root;
import javax.servlet.http.HttpServletRequest;
import java.util.ArrayList;
import java.util.List;

@Slf4j
@RestController
public class EvaluateController {

    @Autowired
    private EvaluateService service;

    @Autowired
    private EvaluateRepository evaluateRepository;

    @Autowired
    private AdministratorRepository administratorRepository;

    @RequestMapping("/evaluate/save")
    public String save(Evaluate evaluate){
        service.save(evaluate);
        return "evaluate";
    }

    @RequestMapping("/evaluate/delete")
    public String delete(Evaluate evaluate){
        service.save(evaluate);
        return "evaluate";
    }

    @RequestMapping("/evaluate/update")
    public String update(Evaluate evaluate){
        service.update(evaluate);
        return "evaluate";
    }

    @RequestMapping("/evaluate/findById")
    public Evaluate findById(Integer evaluateId){
        return service.findById(evaluateId);
    }


    @RequestMapping("/evaluate")
    public ModelAndView findAll(@RequestParam(value = "pageNumber", required = false)String pageNumber,
                                @RequestParam(value = "driverName", required = false) String driverName,
                                String name){
        Administrator administrator = administratorRepository.findByAdminName(name);

        Integer size=10;
        Integer pageNum;

        if(pageNumber==null){
            pageNum=0;
        }else{
            pageNum=Integer.parseInt(pageNumber);
        }

        Sort sort = new Sort(Sort.Direction.DESC,"createTime"); //创建时间降序排序
        Pageable pageable = PageRequest.of(pageNum,size,sort);


        Specification<Evaluate> driverTempSpecification=new Specification<Evaluate>() {
            @Override
            public Predicate toPredicate(Root<Evaluate> root, CriteriaQuery<?> criteriaQuery, CriteriaBuilder criteriaBuilder) {
                List<Predicate> predicates = new ArrayList<>();

                if(!"".equals(driverName)&&null!=driverName){
                    predicates.add(criteriaBuilder.like(root.get("driver").get("driverName"),"%"+driverName+"%"));
                }
                return criteriaBuilder.and(predicates.toArray(new Predicate[predicates.size()]));
            }
        };


        Page<Evaluate> evaluates = evaluateRepository.findAll(driverTempSpecification , pageable);

        ModelAndView modelAndView=new ModelAndView("evaluate");
        modelAndView.addObject("evaluates",evaluates);
        modelAndView.addObject("adminInfo",administrator);
        modelAndView.addObject("driverName",driverName);

        List<Evaluate> evaluateList = service.findAllEvaluate();
        int count = evaluateList.size()/10;
        if(evaluateList.size()%10>0){
            count++;
        }
        modelAndView.addObject("count","共"+count+"页");
        modelAndView.addObject("page",pageable.getPageNumber()+1);
        List<Integer> pageNums=new ArrayList<>();
        for(int i=1;i<=count;i++){
            pageNums.add(i);
        }
        modelAndView.addObject("pageNums",pageNums);

        return modelAndView;
    }


}



