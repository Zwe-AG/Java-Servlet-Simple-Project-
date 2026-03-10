<%@ page contentType="text/html; charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Edit Student</title>
<link rel="stylesheet" href="css/style.css">
</head>
<body>
<div class="container small">
    <h2>Edit Student</h2>

    <form action="update" method="post" class="form-card">
        <input type="hidden" name="id" value="${student.id}">

        <label>Name</label>
        <input type="text" name="name" value="${student.name}" required>

        <label>Email</label>
        <input type="email" name="email" value="${student.email}" required>

        <label>Course</label>
        <select name="course_id">
            <option value="1" <c:if test="${student.courseId == 1}">selected</c:if>>Java</option>
            <option value="2" <c:if test="${student.courseId == 2}">selected</c:if>>Python</option>
            <option value="3" <c:if test="${student.courseId == 3}">selected</c:if>>Database</option>
            <option value="4" <c:if test="${student.courseId == 4}">selected</c:if>>AWS</option>
        </select>

        <button type="submit">Update</button>
    </form>

    <p class="center-text"><a href="list">Back to List</a></p>
</div>
</body>
</html>