<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<!DOCTYPE html>
<html>
<head>
  <meta charset="UTF-8">
  <link rel="stylesheet" href="css/style.css">
  <title>学生一覧</title>
</head>
<body>
  <div class="container">

    <header class="header">
      <h1>学生一覧</h1>
      <a class="btn-secondary" href="menu">メニューへ</a>
    </header>

    <div class="table-wrap">
      <table>
        <thead>
          <tr>
            <th>ID</th>
            <th>名前</th>
            <th>コース名</th>
          </tr>
        </thead>
        <tbody>
          <c:forEach var="s" items="${students}">
            <tr>
              <td>${s.id}</td>
              <td>${s.name}</td>
              <td>${s.courseName}</td>
            </tr>
          </c:forEach>
        </tbody>
      </table>
    </div>

    <br>
    <a class="btn" href="add">＋ 追加</a>

  </div>
</body>
</html>