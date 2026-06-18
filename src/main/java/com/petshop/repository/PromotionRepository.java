package com.petshop.repository;

import com.petshop.model.Promotion;
import java.util.List;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface PromotionRepository extends MongoRepository<Promotion, String> {
    List<Promotion> findByActiveTrue();
    boolean existsByServiceCode(String serviceCode);
}
