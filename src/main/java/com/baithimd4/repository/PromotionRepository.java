package com.baithimd4.repository;

import com.baithimd4.model.Promotion;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface PromotionRepository extends JpaRepository<Promotion, Long> {
    List<Promotion> findByDiscountAmountGreaterThanEqualOrderByStartDateDesc(Long amount);
    List<Promotion> findAllByOrderByStartDateDesc();
}
