package com.kedu.board.model;

import java.time.LocalDateTime;

public class Post {
    private final long id;
    private final String title;
    private final String content;
    private final String author;
    private final LocalDateTime createdAt;

    public Post(long id, String title, String content, String author, LocalDateTime createdAt) {
        this.id = id;
        this.title = title;
        this.content = content;
        this.author = author;
        this.createdAt = createdAt;
    }

    public long getId() { return id; }
    public String getTitle() { return title; }
    public String getContent() { return content; }
    public String getAuthor() { return author; }
    public LocalDateTime getCreatedAt() { return createdAt; }
}
