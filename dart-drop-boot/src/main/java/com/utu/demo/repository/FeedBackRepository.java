package com.utu.demo.repository;

import com.utu.demo.domain.FeedBack;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface FeedBackRepository extends JpaRepository<FeedBack,Integer> {

    @Query(value = "SELECT COUNT(*) FROM feed_back", nativeQuery = true)
    int getAllFeedBacNum();


}
