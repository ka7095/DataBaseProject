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
		var firstname = document.form.firstname.value;
		var lastname = document.form.lastname.value;
		var name = document.form.name.value;
		var birthplace = document.form.birthplace.value;
		if (name == null || name == "") {
			alert("Name can't be blank");
			return false;
		} else if (firstname == null || firstname == "") {
			alert("First name can't be blank");
			return false;
		}
	}
</script>
</head>



<body>



	<center>
		<h3>Add a new Comedian </h3>
	</center>
	<div align="center">
		<form name="form" action="insertComedian" method="post"
			onsubmit="return validate()">
			<table>
				<caption>
					<h4>Please add Comedian information </h4>
				</caption>
				<tr>

					<th>First name</th>
					<td><input type="text" name="firstname" size="45"
						value="<c:out value='${comedian.firstname}' />" /></td>
				</tr>



				<tr>
					<th>Last name</th>
					<td><input type="text" name="lastname" size="45"
						value="<c:out value='${comedian.lastname}' />" /></td>
				</tr>


				<tr>
					<th>Name</th>
					<td><input type="text" name="name" size="45"
						value="<c:out value='${comedian.name}' />" /></td>
				</tr>

				<tr>
					<th>Birthplace</th>
					<td><input type="text" name="birthplace" size="45"
						value="<c:out value='${comedian.birthplace}' />" /></td>
				</tr>


				<tr>
					<td></br></td>
				</tr>
				
				    <input type="hidden" name="postuser"
						value="<c:out value= "${postuser}" />" />

				<tr>
					<td colspan="2" align="center"><input type="submit"
						value="Add" /></td>
				</tr>
				
				
			</table>
		</form>
		
			

	</div>



				<form action="uploadVideo">

           <input type="hidden" name="postuser"
						value="<c:out value= "${postuser}" />" />
						
			<input type="submit" value="Go back to Upload Page"></input>
			
		</form>

		<form action="homePage">

           <input type="hidden" name="postuser"
						value="<c:out value= "${postuser}" />" />
						
			<input type="submit" value="Go back to Home Page"></input>
			
		</form>

</body>
</html>