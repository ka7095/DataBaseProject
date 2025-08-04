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


		<form action="playVideo">
			<input type="hidden" name="title"
				value="<c:out value= "${video.title}" />" /> 
				
			<input type="hidden"
				name="comedian" value="<c:out value= "${video.comedian}" />" /> 
				
		    <input type="hidden" name="postuser" value="<c:out value= "${postuser}" />" />
			<input type="submit" value="Play"></input>
		</form>


		<form action="reviewPage">
		<input type="hidden" name="url"
						value="<c:out value= "${video.url}" />" />
		<input type="hidden" name="postuser"
						value="<c:out value= "${postuser}" />" />
			<input type="submit" value="Add a Review"></input>
		</form>

		</br>




	</c:forEach>



	</br>
	</br>



	<form action="searchPage">
	<input type="hidden" name="postuser"
						value="<c:out value= "${postuser}" />" />
		<input type="submit" value="Go back to the Search page"></input>
	</form>
	
	

	<form action="homePage">
	<input type="hidden" name="postuser"
						value="<c:out value= "${postuser}" />" />
		<input type="submit" value="Go back to the Home page"></input>
	</form>

</body>
</html>