<%@page import="bookmanagementsystem.dto.Book"%>
<%@page import="java.util.List"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8" isELIgnored="false"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Book Details</title>
</head>
<body>
<div align="center">
<%-- --${Alldata}----%>

<h2><%="Book Details" %></h2>
<table border="">
<tr>
<th> Id</th> 
<th> Title</th> 
<th> Author</th> 
<th> Price</th> 
<th><%="Edit"%></th>
<th><%="Delete"%></th>
</tr>
<%List<Book> list=(List<Book>)request.getAttribute("Alldata");%>
<% if (list != null){ %>
<%for(Book book:list){ %>
<tr>
<td><%=book.getId() %></td>
<td><%=book.getTitle() %></td>
<td><%=book.getAuthor() %></td>
<td><%=book.getPrice() %></td>
<td><button><a href="editBook.jsp?id=<%=book.getId() %>&&title=<%=book.getTitle() %>&&author=<%=book.getAuthor() %>&&price=<%=book.getPrice() %>">edit</a></button></td>
<td><button><a href="deletebook?id=<%=book.getId() %>">delete</a></button></td>
</tr>


<%} %>
<%} %>
</table><br><br>
<div align="center">

<button><a href="addBook.jsp">Add New Book</a></button>

</div>
</div>
</body>
</html>