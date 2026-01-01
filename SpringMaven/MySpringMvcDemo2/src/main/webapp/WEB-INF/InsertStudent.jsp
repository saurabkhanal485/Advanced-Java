<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Insert title here</title>
</head>
<body>
<form action="/MySpringMVCDemo2/Student/InsertStudent" method="post">
Student Id : <input type="text" name="id" id="id" value=${stud.id} readonly><br>
Student Name : <input type="text" name="name" id="name" value=${stud.name}><br>
Student rank : <input type="text" name="rank" id="rank" value=${stud.rank}><br>
Student email : <input type="text" name="email" id="email" value=${stud.email}><br>

<button type="submit" name="btn" id="update" value="update">Update Student</button>

</form>
</body>
</html>