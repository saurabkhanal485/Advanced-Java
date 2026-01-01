<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Insert title here</title>
</head>
<body>
<h1>${message}</h1>
<table border='2'>
<tr>
	<th>Student id</th>
	<th>Student Name</th>
	<th>Rank</th>
	<th>Price</th>
	<th>email</th>
	
</tr>
<c:forEach var="stud" items="${plist}">
<tr>
	<td>${stud.id}</td>
	<td>${stud.name}</td>
	<td>${stud.rank}</td>
	<td>${stud.email}</td>
	<
	<td><a href="deleteStudent/${stud.id}">delete</a>/<a href="editStudent/${stud.id}">edit</a></td>
</tr>
</c:forEach>
</table>
<a href="addStudent">Add new Student</a>
</body>
</html>