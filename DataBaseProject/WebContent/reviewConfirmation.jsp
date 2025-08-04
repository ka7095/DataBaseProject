<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>

<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>

<html>

<head>

<meta charset="ISO-8859-1">

<title>Review Submitted Successfully</title>

</head>

<body>

	<h4 align="center">You have submitted the review successfully.</h4>

	</br>

		<form action="homePage">

           <input type="hidden" name="postuser"
						value="<c:out value= "${postuser}" />" />
						
			<input type="submit" value="Go back to the Home Page"></input>
			
		</form>


	
		</br>

		<form action="searchPage">

           <input type="hidden" name="postuser"
						value="<c:out value= "${postuser}" />" />
						
			<input type="submit" value="Go back to the Search Page"></input>
			
		</form>

	</br>


	<form action="index.jsp">
		<input type="submit" value="Log out"></input>
	</form>



</body>

</html>