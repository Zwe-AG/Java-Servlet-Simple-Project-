<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<!DOCTYPE html>
<html>
<head>
  <meta charset="UTF-8">
  <link rel="stylesheet" href="css/style.css">
  <title>学生追加</title>
</head>
<body>
  <div class="container">

    <header class="header">
      <h1>学生追加</h1>
      <a class="btn-secondary" href="menu">メニューへ</a>
    </header>

    <form class="form" action="add" method="post">

      <label>ID</label>
      <input type="number" name="id" required>

      <label>名前</label>
      <input type="text" name="name" required>

      <label>コース</label>
      <select name="course">
        <c:forEach var="c" items="${courses}">
          <option value="${c.id}">${c.name}</option>
        </c:forEach>
      </select>

      <br><br>
      <button class="btn" type="submit">登録</button>
    </form>

  </div>
</body>
</html>