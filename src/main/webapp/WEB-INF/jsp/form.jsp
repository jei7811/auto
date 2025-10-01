<%@ page contentType="text/html; charset=UTF-8" %>
<!DOCTYPE html>
<html lang="ko">
<head>
  <meta charset="UTF-8">
  <title>글쓰기 - kedu 게시판</title>
  <style>
    body { font-family: system-ui, sans-serif; margin: 2rem; }
    form { max-width: 680px; }
    label { display:block; margin: 0.7rem 0 0.2rem; }
    input[type=text], textarea { width:100%; padding:0.6rem; }
    .error { color: #c00; }
  </style>
</head>
<body>
<h1>글쓰기</h1>
<% String error = (String) request.getAttribute("error"); if (error != null) { %>
  <p class="error"><%= error %></p>
<% } %>
<form method="post" action="<%=request.getContextPath()%>/board">
  <label>제목</label>
  <input type="text" name="title" required />
  <label>내용</label>
  <textarea name="content" rows="8" required></textarea>
  <label>작성자 (이메일)</label>
  <input type="text" name="author" placeholder="admin@www.kedu.com" />
  <div style="margin-top:1rem;">
    <button type="submit">등록</button>
    <a href="<%=request.getContextPath()%>/board">취소</a>
  </div>
</form>
</body>
</html>
