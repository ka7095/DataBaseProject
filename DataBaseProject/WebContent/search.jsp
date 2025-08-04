<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@ page import="java.sql.*"%>
<html>

<head>

<title>Search</title>

</head>
<body>



	<center>
		<h3>Search a video</h3>
	</center>


	</br>
	<form name="form" action="searchComedian" method="post">

		<th>Search using Comedian's name</th>
		 <input type="hidden" name="postuser"
						value="<c:out value= "${postuser}" />" />
		<td><input type="text" name="comedian" size="45"
			value="<c:out value='${Videos.comedian}' />" /></td> </br>
		</br> <input type="submit" value="submit" />
	</form>


	</br>
	<form name="form" action="searchTags" method="post">

		<th>Search using video tags</th>
		 <input type="hidden" name="postuser"
						value="<c:out value= "${postuser}" />" />
		<td><input type="text" name="tags" size="45"
			value="<c:out value='${Videos.tags}' />" /></td> </br>
		</br> <input type="submit" value="submit" />
	</form>

	</br>

	<form action="homePage">
	   <input type="hidden" name="postuser"
						value="<c:out value= "${postuser}" />" />
		<input type="submit" value="Go back to the Home page"></input>
	</form>
	</br>

	<form action="index.jsp">
		<input type="submit" value="Log out"></input>
	</form>

</body>
</html>