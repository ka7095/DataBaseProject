<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@ page import="java.sql.*"%>
<html>

<head>

<title>Popular Tags</title>

</head>
<body>



	<center>
		<h4>The list of Popular Tags</h4>
	</center>




	<c:forEach var="tags" items="${listPopularTags}" varStatus="myItemStat">

		</br>

     <h4>${tags}</h4>
     

	</c:forEach>



	</br>
	</br>



	

	<form action="root.jsp">
	<input type="hidden" name="postuser"
						value="<c:out value= "${postuser}" />" />
		<input type="submit" value="Go back to the Home page"></input>
	</form>

</body>
</html>