<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>

<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>

<html>

<head>

<meta charset="ISO-8859-1">

<title>Playing video</title>

</head>

<body>

	<h4 align="center">You are watching ${title} by ${comedian}</h4>
	
		</br>

		<form action="insertFavorite">

			<input type="hidden"
				name="comedian" value="<c:out value= "${comedian}" />" /> 
				
           <input type="hidden" name="postuser"
						value="<c:out value= "${postuser}" />" />
						
			<input type="submit" value="Add ${comedian} as favorite"></input>
			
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