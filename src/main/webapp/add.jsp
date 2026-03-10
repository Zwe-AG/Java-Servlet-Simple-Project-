<%@ page contentType="text/html; charset=UTF-8" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Create Student</title>
<link rel="stylesheet" href="css/style.css">
</head>
<body>
<div class="container small">
    <h2>Create Student</h2>

    <form action="create" method="post" class="form-card">
        <label>Name</label>
        <input type="text" name="name" required>

        <label>Email</label>
        <input type="email" name="email" required>

        <label>Course</label>
        <select name="course_id">
            <option value="1">Java</option>
            <option value="2">Python</option>
            <option value="3">Database</option>
            <option value="4">AWS</option>
        </select>

        <button type="submit">Create</button>
    </form>

    <p class="center-text"><a href="menu">Back to Menu</a></p>
</div>
</body>
</html>