<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@ page import="java.sql.*"%>
<html>

<head>

<title>Cool comedians</title>

</head>
<body>



	<center>
		<h4>The list of New comedians</h4>
	</center>




	<c:forEach var="NEW" items="${listWhosNew}">

		</br>




	<form action="rootComediansSearchResult">
	<input type="hidden" name="comedian"
						value="<c:out value= "${NEW.name}" />" />
		<input type="submit" value= ${NEW.name}></input>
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