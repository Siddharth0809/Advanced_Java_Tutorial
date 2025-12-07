<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8" import = "java.time.LocalDate , java.time.LocalTime"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
	<body>
		<h2>Welcome to the demo of jsp tags</h2>
		<%--Including the Resource : background.html --%>
		<%@ include file = "background.html"%>
		
		<%-- Declaring Some Variable and Defining Some Method --%>
		<%! int num = 15;
			public String sayWelcome(String name){
				return "Welocme " + name;
			}
		%>
		<%-- Accessing the variable and Method --%>
		<h2>Square of <%=num %> is <%=(num * num) %> </h2>
		<h2>Replay from method is<%=sayWelcome("Siddharth") %></h2>
		
		<%-- Displayinh Hello Message 5 times with h2 Style--%>
		
		<% for (int a = 1; a<=5 ; a++ ) {
			
		
		%>
		<h2>Hello</h2>
		<% } %>
		
		<%-- Displaying System Date and time --%>
		<%
			LocalDate today = LocalDate.now();
			LocalTime now = LocalTime.now();
		%>
		
		<h2>Today`s date is : <%=today %></h2>
		<h2>Today`s time is : <%=now %></h2>
	</body>
</html>