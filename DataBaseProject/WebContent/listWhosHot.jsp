<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@ page import="java.sql.*"%>
<html>

<head>

<title>Hot comedians</title>

</head>
<body>



	<center>
		<h4>The list of hot comedians</h4>
	</center>




	<c:forEach var="hot" items="${listWhosHot}">

		</br>




		<form action="rootComediansSearchResult">
			<input type="hidden" name="comedian"
				value="<c:out value= "${hot.name}" />" /> <input type="submit"
				value=${hot.name}></input>
		</form>

	</c:forEach>



	</br>
	</br>





	<form action="root.jsp">
		<input type="hidden" name="postuser"
			value="<c:out value= "${postuser}" />" /> <input type="submit"
			value="Go back to the root page"></input>
	</form>

</body>
</html>