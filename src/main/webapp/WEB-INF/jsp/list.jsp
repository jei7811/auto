<%@ page contentType="text/html; charset=UTF-8" %>
<%@ page import="java.util.*, com.kedu.board.model.Post" %>
<!DOCTYPE html>
<html lang="ko">
<head>
  <meta charset="UTF-8">
  <title>kedu 게시판</title>
  <style>
    body { font-family: system-ui, sans-serif; margin: 2rem; }
    header { display:flex; justify-content:space-between; align-items:center; }
    table { width:100%; border-collapse:collapse; margin-top:1rem; }
    th, td { border:1px solid #ddd; padding:0.5rem; }
    th { background:#f4f4f4; }
    .actions { margin-top:1rem; }
    a.button { padding:0.5rem 0.8rem; border:1px solid #333; text-decoration:none; }
  </style>
</head>
<body>
<header>
  <h1><a href="https://www.kedu.com" target="_blank" rel="noopener">www.kedu.com</a> 게시판</h1>
  <a class="button" href="<%=request.getContextPath()%>/board?action=write">글쓰기</a>
</header>

<table>
  <thead>
    <tr>
      <th>ID</th>
      <th>제목</th>
      <th>작성자</th>
      <th>작성일</th>
    </tr>
  </thead>
  <tbody>
  <%
     List<Post> posts = (List<Post>) request.getAttribute("posts");
     if (posts == null || posts.isEmpty()) {
  %>
     <tr><td colspan="4" style="text-align:center;">게시글이 없습니다.</td></tr>
  <%
     } else {
       for (Post p : posts) {
  %>
     <tr>
       <td><%= p.getId() %></td>
       <td><%= p.getTitle() %></td>
       <td><%= p.getAuthor() %></td>
       <td><%= p.getCreatedAt() %></td>
     </tr>
  <%
       }
     }
  %>
  </tbody>
</table>

<div class="actions">
  <a href="<%=request.getContextPath()%>/board?action=write">새 글 쓰기</a>
</div>
</body>
</html>
