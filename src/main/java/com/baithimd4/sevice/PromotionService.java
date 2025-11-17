package com.baithimd4.sevice;


import com.baithimd4.model.Promotion;
import com.baithimd4.repository.PromotionRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class PromotionService {
    private final PromotionRepository repo;
    public PromotionService(PromotionRepository repo) {
        this.repo = repo;
    }
    public List<Promotion> getAll() { return repo.findAllByOrderByStartDateDesc(); }
    public List<Promotion> searchByDiscount(Long amount) { return repo.findByDiscountAmountGreaterThanEqualOrderByStartDateDesc(amount); }
    public Promotion save(Promotion p) { return repo.save(p); }
    public Optional<Promotion> findById(Long id) { return repo.findById(id); }
    public void deleteById(Long id) { repo.deleteById(id); }
}
