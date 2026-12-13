package com.example.demo11.repository;

import com.example.demo11.model.User;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;


@Repository
public interface UserRepository extends MongoRepository<User, String> {
    User findByUserEmail(String userEmail);
}
