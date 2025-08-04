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
		<h4>Search Results for ${param.comedian}</h4>
	</center>




	<c:forEach var="video" items="${listVideo}">

		</br>

		<h3>
			<c:out value="${video.title}" />
		</h3>

		<p>
			Comedian:
			<c:out value="${video.comedian}" />
		</p>


		<p>
			Description:
			<c:out value="${video.description}" />
		</p>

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