<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<html>

<head>

<meta charset="ISO-8859-1">

<title>Home</title>

</head>

<body>

	<center>

		<h5>You are signed in as ${postuser}</h5>
		<form action="searchPage">
		   <input type="hidden" name="postuser"
						value="<c:out value= "${postuser}" />" />
			<input type="submit" value="Search a video"></input>
		</form>
	</center>
	
	</br> 
		<center>

		<form action="uploadVideo">

           <input type="hidden" name="postuser"
						value="<c:out value= "${postuser}" />" />
						
			<input type="submit" value="Upload a video"></input>
			
		</form>
	</center>
	</br> 
	
			<center>

		<form action="listFavorite">

           <input type="hidden" name="postuser"
						value="<c:out value= "${postuser}" />" />
						
			<input type="submit" value="List of favorite comedians"></input>
			
		</form>
	</center>
	</br>
	
	<center>

		<form action="index.jsp">
			<input type="submit" value="Log out"></input>
		</form>
	</center>

</body>

</html>