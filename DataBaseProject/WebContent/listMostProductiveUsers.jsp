<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@ page import="java.sql.*"%>
<html>

<head>

<title>MostProductiveUsers</title>

</head>
<body>



	<center>
		<h4>Most Productive User</h4>
	</center>




	<c:forEach var="productive" items="${listMostProductiveUsers}">

		</br>




	<form action="searchVideoProductive">
	<input type="hidden" name="email" value="<c:out value= "${productive.email}" />" />
		<input type="submit" value= ${productive.email}></input>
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