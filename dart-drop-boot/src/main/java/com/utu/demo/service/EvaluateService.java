package com.utu.demo.service;

import com.utu.demo.domain.Evaluate;
import com.utu.demo.domain.Soldier;
import com.utu.demo.repository.EvaluateRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;

@Slf4j
@Service
public class EvaluateService {

    @Autowired
    private EvaluateRepository repository;

    public Evaluate save(Evaluate evaluate){
        if(evaluate.getEvaluateId()!= null){
            evaluate.setDel(1);
        }
       return repository.save(evaluate);
    }

    public void update(Evaluate evaluate){
        this.repository.updateEvaluate(evaluate.getEvaluateId() , evaluate.getEvaluateInfo());
    }

    public List<Evaluate> findAllEvaluate(){
        return repository.findAll();
    }

    public Page<Evaluate> findAll(Pageable pageable){
        return repository.findAll(pageable);
    }

    public Evaluate findById(Integer evaluateId){
        Evaluate evaluate = repository.findById(evaluateId).get();
        System.out.println("jhdkjk" +evaluate);
        return repository.findById(evaluateId).get();
    }


}
