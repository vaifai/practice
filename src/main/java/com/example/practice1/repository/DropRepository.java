package com.example.practice1.repository;


import com.example.practice1.models.Drop;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface DropRepository extends MongoRepository<Drop, String> {
    // inherits findById, save, etc.
}
