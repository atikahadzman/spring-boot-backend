package com.demo.book_backend.repository;

import java.util.Optional;

import org.springframework.data.mongodb.repository.MongoRepository;

import com.demo.book_backend.model.ReadingProgress;

public interface ReadingProgressRepository extends MongoRepository<ReadingProgress, String> {
    Optional<ReadingProgress> findByIdAndBookIdAndUserId(
        String id,
        String bookId,
        String userId
    );

    Optional<ReadingProgress> findByBookIdAndUserId(
        String bookId, 
        String userId
    );
}
