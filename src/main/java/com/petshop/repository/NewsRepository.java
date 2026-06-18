package com.petshop.repository;

import com.petshop.model.News;
import java.util.List;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface NewsRepository extends MongoRepository<News, String> {
    List<News> findAllByOrderByCreatedAtDesc();
}
