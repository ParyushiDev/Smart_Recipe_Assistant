package com.recipeassistant.backend.dao;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;
import com.recipeassistant.backend.models.User;

import java.util.Optional;

@Repository
public interface UserDao extends  MongoRepository<User, String>{
    Optional<User> findByEmail(String email);

    boolean existsByEmail(String email);
}
