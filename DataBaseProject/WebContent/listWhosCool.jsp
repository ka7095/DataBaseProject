<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@ page import="java.sql.*"%>
<html>

<head>

<title>Cool comedians</title>

</head>
<body>



	<center>
		<h4>The list of cool comedians</h4>
	</center>




	<c:forEach var="cool" items="${listWhosCool}">

		</br>




	<form action="rootComediansSearchResult">
	<input type="hidden" name="comedian" value="<c:out value= "${cool.name}" />" />
		<input type="submit" value= ${cool.name}></input>
	</form>

	</c:forEach>



	</br>
	</br>



	

	<form action="root.jsp">
	<input type="hidden" name="postuser"
						value="<c:out value= "${postuser}" />" />
		<input type="submit" value="Go back to the Home page"></input>
	</form>

</body>
</html>