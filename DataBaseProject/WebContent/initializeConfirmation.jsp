<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>

<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>

<html>

<head>

<meta charset="ISO-8859-1">

<title>home</title>

</head>

<body>

	<h4 align="center">You successfully logged in as root.</h4>

	</br>

	<h5>Initialization done successfully!</h5>

	<form name="form" action="initialize" method="post">
		<input type="submit" value="Initialize Database" />
	</form>

	<form action="index.jsp">
		<input type="submit" value="Log out"></input>
	</form>



</body>

</html>