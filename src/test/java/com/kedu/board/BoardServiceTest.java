package com.kedu.board;

import com.kedu.board.model.Post;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;

import java.util.List;

class BoardServiceTest {

    private BoardService service;

    @BeforeEach
    void setUp() {
        service = new BoardService();
        service.clear();
    }

    @Test
    @DisplayName("게시글 추가 후 목록에 최신순으로 노출된다")
    void addAndList() {
        Post p1 = service.add("첫 번째", "내용1", "user1@kedu.com");
        Post p2 = service.add("두 번째", "내용2", "user2@kedu.com");

        List<Post> list = service.list();
        Assertions.assertEquals(2, list.size());
        Assertions.assertEquals(p2.getId(), list.get(0).getId(), "두 번째 글이 먼저 보여야 함");
        Assertions.assertEquals(p1.getId(), list.get(1).getId());
    }

    @Test
    @DisplayName("제목/내용은 필수")
    void validation() {
        Assertions.assertThrows(IllegalArgumentException.class, () -> service.add("", "c", "a"));
        Assertions.assertThrows(IllegalArgumentException.class, () -> service.add("t", "", "a"));
    }
}
