<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Edit Page</title>
</head>
<body>
<div align="center">

<h2><%="Welcome to Edit Page" %></h2>

<form action="editbook">
<input type="number" name="id" hidden="" value="<%=request.getParameter("id") %>"><br>

<h3><%="Check and Edit the Details" %></h3>

<input type="text" name="title" value="<%=request.getParameter("title") %>"><br>
<input type="text" name="author" value="<%=request.getParameter("author") %>"><br>
<input type="password" name="price" value="<%=request.getParameter("price") %>"><br><br>

<button>Update</button>
</form>

</div>
</body>
</html>