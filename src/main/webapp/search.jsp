<%@ page contentType="text/html; charset=UTF-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<!DOCTYPE html>
<html>
<head>
  <meta charset="UTF-8">
  <link rel="stylesheet" href="css/style.css">
  <title>学生検索</title>
</head>
<body>
  <div class="container">

    <header class="header">
      <h1>学生検索</h1>
      <a class="btn-secondary" href="menu">メニューへ</a>
    </header>

    <form class="form" action="search" method="post">
      <label>お名前</label>
      <div class="row">
        <input type="text" name="keyword" value="${keyword}" required>
        <button class="btn" type="submit">検索</button>
      </div>
    </form>

    <c:if test="${not empty students}">
      <h2 class="section-title">検索結果</h2>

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
    </c:if>

  </div>
</body>
</html>