<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@ page import="java.sql.*"%>
<html>

<head>

<title>favorite comedians</title>

</head>
<body>



	<center>
		<h4>Your list of favorite comedians</h4>
	</center>




	<c:forEach var="favorite" items="${listFavorite}">

		</br>


		<p>
			<c:out value="${favorite.comedian}" />
		</p>
		
				<form action="deleteFavorite">
		
				
			<input type="hidden" name="comedian" value="<c:out value= "${favorite.comedian}" />" /> 
				
		    <input type="hidden" name="postuser" value="<c:out value= "${postuser}" />" />
			<input type="submit" value="Delete"></input>
		</form>


	</c:forEach>



	</br>
	</br>



	

	<form action="homePage">
	<input type="hidden" name="postuser"
						value="<c:out value= "${postuser}" />" />
		<input type="submit" value="Go back to the Home page"></input>
	</form>

</body>
</html>