<%@ page contentType="text/html; charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Search Student</title>
<link rel="stylesheet" href="css/style.css">
</head>
<body>
<div class="container">
    <h2>Search Student</h2>

    <div class="top-actions">
        <a class="btn-link" href="menu">Menu</a>
    </div>

    <form action="search" method="get" class="search-form">
        <input type="text" name="keyword" placeholder="Search by name" value="${keyword}">
        <button type="submit">Search</button>
    </form>

    <table>
        <tr>
            <th>ID</th>
            <th>Name</th>
            <th>Email</th>
            <th>Course</th>
            <th>Action</th>
        </tr>

        <c:forEach var="s" items="${list}">
            <tr>
                <td>${s.id}</td>
                <td>${s.name}</td>
                <td>${s.email}</td>
                <td>${s.courseName}</td>
                <td>
                    <a class="action-link edit" href="edit?id=${s.id}">Edit</a>
                    <a class="action-link delete" href="delete?id=${s.id}" onclick="return confirm('Delete this student?');">Delete</a>
                </td>
            </tr>
        </c:forEach>

        <c:if test="${empty list}">
            <tr>
                <td colspan="5" class="no-data">No data found.</td>
            </tr>
        </c:if>
    </table>
</div>
</body>
</html>