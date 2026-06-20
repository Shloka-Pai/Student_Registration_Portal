<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
<form action="StudentServlet" method="post">

    Student ID:
    <input type="number" name="studentId"><br><br>

    Student Name:
    <input type="text" name="studentName"><br><br>

    Email:
    <input type="email" name="email"><br><br>

    Phone:
    <input type="text" name="phone"><br><br>

    Department:
    <input type="text" name="department"><br><br>

    <input type="submit" value="Register Student">

</form>

</body>
</html>