<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ page import="java.sql.*"%>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=ISO-8859-1">


<title>Upload</title>

<script>
	function validate() {
		var mailformat = /^\w+([\.-]?\w+)*@\w+([\.-]?\w+)*(\.\w{2,3})+$/;
		var url = document.form.url.value;
		var title = document.form.title.value;
		var description = document.form.age.value;
		var tags = document.form.tags.value;
		if (url == null || url == "" || url != mailformat) {
			alert("URL can't be blank");
			return false;
		} else if (title == null || title == "") {
			alert("Title can't be blank");
			return false;
		}
	}
</script>
</head>



<body>



	<center>
		<h3>Welcome to the Upload Page </h3>
	</center>
	<div align="center">
		<form name="form" action="insertVideo" method="post"
			onsubmit="return validate()">
			<table>
				<caption>
					<h4>Please add video information</h4>
				</caption>
				<c:if test="${url != null}">
					<input type="hidden" name="url"
						value="<c:out value='${video.url}' />" />
				</c:if>
				<tr>

					<th>URL</th>
					<td><input type="text" name="url" size="45"
						value="<c:out value='${video.url}' />" /></td>
				</tr>



				<tr>
					<th>Title</th>
					<td><input type="text" name="title" size="45"
						value="<c:out value='${video.title}' />" /></td>
				</tr>


				<tr>
					<th>Description</th>
					<td><input type="text" name="description" size="45"
						value="<c:out value='${video.description}' />" /></td>
				</tr>

				<tr>
					<th>Tags</th>
					<td><input type="text" name="tags" size="45"
						value="<c:out value='${video.tags}' />" /></td>
				</tr>



				<tr>
					<th>Comedian</th>

					<%-- <input type="text" name="comedian" size="45"
						value="<c:out value='${video.comedian}' />" /> --%>

					<td>
					<select type="text" name="comedian" />">
						
					<c:forEach var="comedian" items="${listComedian}">
					<option>
					
					
					<c:out value="${comedian.name}" />
					
					
					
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
						value="Upload" /></td>
				</tr>
				
				
			</table>
		</form>
		
			

	</div>



<form action="addComedian">

           <input type="hidden" name="postuser"
						value="<c:out value= "${postuser}" />" />
						
			<input type="submit" value="Add a new Comedian"></input>
			
		</form>
		

		<form action="homePage">

           <input type="hidden" name="postuser"
						value="<c:out value= "${postuser}" />" />
						
			<input type="submit" value="Go back to Home Page"></input>
			
		</form>

</body>
</html>