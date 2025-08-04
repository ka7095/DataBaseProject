<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@ page import="java.sql.*"%>
<html>

<head>

<title>Search Result</title>

</head>
<body>



	<center>
		<h4>Twin Users</h4>
	</center>




	<c:forEach var="user" items="${listTwinUsers}">




		<form action="rootListFavorite">
			<input type="hidden" name="user"
				value="<c:out value= "${user}" />" /> 
				
		    <input type="hidden" name="user" value="<c:out value= "${user}" />" />
			<input type="submit" value="${user}"></input>
		</form>


		</br>




	</c:forEach>



	</br>
	</br>

	
	

	<form action="rootHomePage">
	<input type="hidden" name="postuser"
						value="<c:out value= "${postuser}" />" />
		<input type="submit" value="Go back to the Home page"></input>
	</form>

</body>
</html>