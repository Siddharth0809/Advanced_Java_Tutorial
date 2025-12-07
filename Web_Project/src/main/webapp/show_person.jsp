<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
	<body>
		<%--Obtaining a bean of type : example.bean.Person with ID : currentPerson from
		SESSION scope --%>
		<jsp:useBean id="currentPerson" 
		class = "example.bean.Person" 
		scope = "session"/>
		
		<%--Retrieving values of the properties of the bean and displaying them using h2 heading --%>
		
		<h2>Name : <jsp:getProperty property="name" name="currentPerson"/></h2>
		<h2>Age : <jsp:getProperty property="age" name="currentPerson"/></h2>
		<h2>Weight : <jsp:getProperty property="weight" name="currentPerson"/></h2>
		
	</body>
</html>