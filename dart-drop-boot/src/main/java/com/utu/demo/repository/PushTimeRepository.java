package com.utu.demo.repository;

import com.utu.demo.domain.PushTime;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PushTimeRepository  extends JpaRepository<PushTime,Integer> {
}
