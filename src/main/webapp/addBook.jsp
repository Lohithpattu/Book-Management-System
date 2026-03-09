<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Add Book Page</title>
</head>
<body>
<div align="center">

<h2><%="Welcome to Add Book Page" %></h2>

<h3><%="Insert the Details" %></h3>
<form action="savebook">

<input type="text" placeholder="Enter Book's Title" name="title"><br>
<input type="text" placeholder="Enter Author's name" name="author"><br>
<input type="number" placeholder="Enter Book Price" name="price"><br><br>

<button>Save</button>

</form>
</div>


</body>
</html>