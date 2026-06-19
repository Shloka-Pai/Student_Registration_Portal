<%@ page import="java.util.List" %>
<%@ page import="com.model.Student" %>
<%@ page import="com.util.DBConnection" %>

<%
String idStr = request.getParameter("id");
if(idStr != null){

    int id = Integer.parseInt(idStr);
    String name = request.getParameter("name");
    double price = Double.parseDouble(request.getParameter("price"));

    Student p = new Student(id, name, price);

    DBConnection.addProduct(p);
}
%>

<html>
<head>
<title>All Products</title>
</head>
<body>

<h2>Product List</h2>

<table border="1">

<tr>
    <th>Id</th>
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

<br>
<a href="addProduct.jsp">Add Another Product</a>

</body>
</html>