package com.utu.demo.repository;

import com.utu.demo.domain.Evaluate;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.transaction.annotation.Transactional;

public interface EvaluateRepository extends JpaRepository<Evaluate,Integer>, JpaSpecificationExecutor<Evaluate> {

    @Modifying
    @Transactional
    @Query(value = "update evaluate set evaluate_info = :evaluateInfo where evaluate_id = :evaluateId",nativeQuery = true)
    void updateEvaluate(@Param("evaluateId") Integer evaluateId, @Param("evaluateInfo") String evaluateInfo);

    @Override
    Page<Evaluate> findAll(Specification<Evaluate> specification, Pageable pageable);
}
