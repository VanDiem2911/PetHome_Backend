package com.petshop.repository;

import com.petshop.model.PetService;
import java.util.List;
import java.util.Optional;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface PetServiceRepository extends MongoRepository<PetService, String> {
    List<PetService> findByActiveTrueOrderBySortOrderAsc();
    Optional<PetService> findByCode(String code);
}
