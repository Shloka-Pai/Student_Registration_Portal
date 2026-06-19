<%@ page import="java.util.List" %>
<%@ page import="com.model.Student" %>
<%@ page import="com.util.DBConnection" %>

<html>
<head>
    <title>Products</title>
</head>
<body>

<h2>Product List</h2>

<table border="1">
    <tr>
        <th>ID</th>
        <th>Name</th>
        <th>Price</th>
    </tr>

<%
List<Student> products = DBConnection.getAllProducts();
    for(Student p : products){
%>
    <tr>
        <td><%= p.getId() %></td>
        <td><%= p.getName() %></td>
        <td><%= p.getPrice() %></td>
    </tr>
<%
    }
%>

</table>

</body>
</html>