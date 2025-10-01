package com.kedu.board;

import com.kedu.board.model.Post;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;

public class BoardService {
    private final List<Post> posts = Collections.synchronizedList(new ArrayList<>());
    private final AtomicLong seq = new AtomicLong(1);

    public Post add(String title, String content, String author) {
        if (title == null || title.isBlank()) throw new IllegalArgumentException("title required");
        if (content == null || content.isBlank()) throw new IllegalArgumentException("content required");
        if (author == null || author.isBlank()) author = "anonymous";
        Post p = new Post(seq.getAndIncrement(), title.trim(), content.trim(), author.trim(), LocalDateTime.now());
        posts.add(0, p); // newest first
        return p;
    }

    public List<Post> list() {
        return List.copyOf(posts);
    }

    public void clear() {
        posts.clear();
        seq.set(1);
    }
}
