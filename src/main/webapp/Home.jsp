<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
<%
  String myname=(String) session.getAttribute("name_key");
%>
<h3> Welcome : <%= myname %></h3>

<a href="about_us.jsp"> about_us</a>
<a href= "HttpProfile.jsp"> Profile </a>
</body>
</html>