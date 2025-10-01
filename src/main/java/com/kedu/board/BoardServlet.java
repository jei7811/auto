package com.kedu.board;

import com.kedu.board.model.Post;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.List;

@WebServlet(name = "BoardServlet", urlPatterns = {"/board"})
public class BoardServlet extends HttpServlet {

    private BoardService service;

    @Override
    public void init() throws ServletException {
        super.init();
        this.service = new BoardService();
        // Seed one post
        service.add("환영합니다", "간단한 게시판 예제입니다.", "admin@www.kedu.com");
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String action = req.getParameter("action");
        if ("write".equals(action)) {
            req.getRequestDispatcher("/WEB-INF/jsp/form.jsp").forward(req, resp);
            return;
        }
        List<Post> posts = service.list();
        req.setAttribute("posts", posts);
        req.getRequestDispatcher("/WEB-INF/jsp/list.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.setCharacterEncoding("UTF-8");
        String title = req.getParameter("title");
        String content = req.getParameter("content");
        String author = req.getParameter("author");
        try {
            service.add(title, content, author);
            resp.sendRedirect(req.getContextPath() + "/board");
        } catch (IllegalArgumentException e) {
            req.setAttribute("error", e.getMessage());
            req.getRequestDispatcher("/WEB-INF/jsp/form.jsp").forward(req, resp);
        }
    }
}
