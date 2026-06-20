<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
<form action="CourseServlet" method="post">

    Course ID:
    <input type="number" name="courseId"><br><br>

    Course Name:
    <input type="text" name="courseName"><br><br>

    Credits:
    <input type="number" name="credits"><br><br>

    <input type="submit" value="Add Course">

</form>

</body>
</html>