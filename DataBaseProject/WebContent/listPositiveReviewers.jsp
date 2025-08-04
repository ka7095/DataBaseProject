<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@ page import="java.sql.*"%>
<html>

<head>

<title>PositiveReviewers</title>

</head>
<body>


	<center>
		<h4>The list of positive Reviewers</h4>
	</center>




	<c:forEach var="positive" items="${listPositiveReviewers}">

		</br>


	<form action="searchVideo">
	<input type="hidden" name="Review"
			value="<c:out value= "${positive.email}" />" />
		<input type="submit" value= ${positive.email}></input>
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