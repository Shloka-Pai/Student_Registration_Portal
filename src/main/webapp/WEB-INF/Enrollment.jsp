<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
<form action="EnrollmentServlet" method="post">

    Student ID:
    <input type="number" name="studentId"><br><br>

    Course ID:
    <input type="number" name="courseId"><br><br>

    <input type="submit" value="Enroll Student">

</form>

</body>
</html>