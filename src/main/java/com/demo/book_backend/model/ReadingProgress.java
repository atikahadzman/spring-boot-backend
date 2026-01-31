package com.demo.book_backend.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import lombok.Data;

@Document(collection = "readingprogress")
@Data
public class ReadingProgress {
    @Id
    private String id;
    private String userId;
    private String bookId;
    private String status;
    private int currentPage;
    private Long startedAt;
    private Long lastReadAt;
    private Long completedAt;
}
