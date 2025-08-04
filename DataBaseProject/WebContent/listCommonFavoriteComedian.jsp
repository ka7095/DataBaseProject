<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@ page import="java.sql.*"%>
<html>

<head>

<title>Common favorite comedian </title>

</head>
<body>



	<center>
		<h4>The list of Common favorite comedian </h4>
	</center>




		<c:forEach var="cool" items="${listCommonFavorite}">

		</br>




	<form action="searchComedian">
	<input type="hidden" name="IsFavorite" value="<c:out value= "${cool.comedian}" />" />
		<input type="submit" value= ${cool.comedian}></input>
	</form>

	</c:forEach>



	</br>
	</br>



	

	<form action="root.jsp">
	<input type="hidden" name="postuser"
						value="<c:out value= "${postuser}" />" />
		<input type="submit" value="Go back to the root page"></input>
	</form>

</body>
</html>