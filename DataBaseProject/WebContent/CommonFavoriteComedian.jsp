<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ page import="java.sql.*"%>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=ISO-8859-1">


<title>Common favorite comedian</title>

<script>
function validate() {
	return true;
}
</script>
</head>



<body>



	<center>
		<h3>Welcome to the Common favorite comedian Page </h3>
	</center>
	<div align="center">
		<form name="form" action="commonFavoriteComedian" method="post"
			onsubmit="return validate()">
			<table>
				<caption>
					<h4>Please choose two Users</h4>
				</caption>
				
				<c:if test="${url != null}">
					<input type="hidden" name="url"
						value="<c:out value='${video.url}' />" />
				</c:if>
				<tr>

					

				<tr>
					<th>User 1</th>

					

					<td>
					<select type="text" name="user1" />">
						
					<c:forEach var="user" items="${listUser}">
					<option>
					
					
					<c:out value="${user.email}" />
					
					
					
					</option>
					</c:forEach>
					
					</select></td>
				</tr>
				
				<tr>
					<th>User 2</th>

			

					<td>
					<select type="text" name="user2" />">
						
					<c:forEach var="user" items="${listUser}">
					<option>
					
					
					<c:out value="${user.email}" />
					
					
					
					</option>
					</c:forEach>
					
					</select></td>
				</tr>





				<tr>
					<td></br></td>
				</tr>
				
				
				    <input type="hidden" name="postuser"
						value="<c:out value= "${postuser}" />" />

				<tr>
					<td colspan="2" align="center"><input type="submit"
						value="Submit" /></td>
				</tr>
				
				
			</table>
		</form>
		
			

	</div>




		
		
<form action="root.jsp">
<input type="hidden" name="postuser"
					value="<c:out value= "${postuser}" />" />
	<input type="submit" value="Go back to the root page"></input>
</form>

</body>
</html>