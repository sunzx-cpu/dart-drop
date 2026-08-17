package com.utu.demo.repository;

import com.utu.demo.domain.Cash;
import com.utu.demo.domain.Driver;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;
import java.util.Map;

public interface CashRepository extends JpaRepository<Cash,Integer> {
    Page<Cash> findAllByCashState(Pageable pageable,Integer cashState);

    Cash findByCashId(Integer cashId);

    List<Cash> findAllByCashState(Integer CashState);

    @Query(value = "SELECT * from (SELECT cash_id,account_way,bank,card_number,create_date,last_date,value,user_id,cash_state,ali_nickname,real_name from cash UNION SELECT cash_id,account_way,bank,card_number,create_date,last_date,value,user_id,cash_state,ali_nickname,real_name FROM tempcash) c ORDER BY  c.create_date desc LIMIT ?1,?2",nativeQuery = true)
    List<Map<String,Object>> findAllCashAndTempCash(Integer pageNum, Integer pageSize);

    @Query(value = "SELECT * from (SELECT * from cash UNION SELECT * FROM tempcash) c ORDER BY  c.create_date desc",nativeQuery = true)
    List<Map<String,Object>> findAllCashs();
}
