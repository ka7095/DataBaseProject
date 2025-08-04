<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>

<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>

<html>

<head>

<meta charset="ISO-8859-1">

<title>Comedian Added Successfully</title>

</head>

<body>

	<h4 align="center">You have successfully added ${comedian} in your favorite list.</h4>

	</br>

		<form action="searchPage">

           <input type="hidden" name="postuser"
						value="<c:out value= "${postuser}" />" />
						
			<input type="submit" value="Go back to Search Page"></input>
			
		</form>

	</br>
	
	
		<form action="listFavorite">

           <input type="hidden" name="postuser"
						value="<c:out value= "${postuser}" />" />
						
			<input type="submit" value="List of favorite comedians"></input>
			
		</form>
		
		
		</br>




		<form action="homePage">

           <input type="hidden" name="postuser"
						value="<c:out value= "${postuser}" />" />
						
			<input type="submit" value="Go back to Home Page"></input>
			
		</form>





</body>

</html>