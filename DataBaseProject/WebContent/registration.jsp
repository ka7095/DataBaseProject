<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<html>
<head>
<title>Registration</title>

<script> 
function validate()
{ 
var mailformat = /^\w+([\.-]?\w+)*@\w+([\.-]?\w+)*(\.\w{2,3})+$/;
var firstName = document.form.firstName.value;
var lastName = document.form.lastName.value;
var age = document.form.age.value;
var username = document.form.username.value; 
var password = document.form.password.value;
var conpassword= document.form.conpassword.value;
if (firstName==null || firstName=="")
{ 
alert("First Name can't be blank"); 
return false; 
}
else if (lastName==null || lastName=="")
{ 
alert("Last Name can't be blank"); 
return false; 
}
else if (username==null || username=="")
{ 
alert("Username can't be blank"); 
return false; 
}
else if(!(username.match(mailformat)))
{
	alert("Username must be an email");
return false;
}
else if(password.length<3)
{ 
alert("Password must be at least 3 characters long."); 
return false; 
} 
else if (password!=conpassword)
{ 
alert("Confirm Password should match with the Password"); 
return false; 
} 
else if (age==null || age=="")
{ 
alert("age can't be blank"); 
return false; 
}
} 
</script>
</head>



<body>
	<center>
		<h3>Welcome to the Registration Page</h3>
	</center>
	<div align="center">
		<form name="form" action="insert" method="post"
			onsubmit="return validate()">
			<table border="1" cellpadding="5">
				<caption>
					<h4>Please add your information</h4>
				</caption>
				<c:if test="${user != null}">
					<input type="hidden" name="username"
						value="<c:out value='${user.username}' />" />
				</c:if>
				<tr>
					<th>first Name</th>
					<td><input type="text" name="firstName" size="45"
						value="<c:out value='${user.firstName}' />" />
					</td>
				</tr>



				<tr>
					<th>Last Name</th>
					<td><input type="text" name="lastName" size="45"
						value="<c:out value='${user.lastName}' />" />
					</td>
				</tr>


				<tr>
					<th>username</th>
					<td><input type="text" name="username" size="45"
						value="<c:out value='${user.username}' />" />
					</td>
				</tr>

				<tr>
					<th>Password</th>
					<td><input type="password" name="password" size="45"
						value="<c:out value='${usSer.password}' />" />
					</td>

				</tr>

				<tr>
					<th>Confirm Password</th>
					<td><input type="password" name="conpassword" size="45" /></td>
				</tr>

				<tr>
					<th>Age</th>
					<td><input type="text" pattern="\d*" name="age" step="1"
						size="10" value="<c:out value='${user.age}' />" />
					</td>
				</tr>
				<tr>
					<td colspan="2" align="center"><input type="submit"
						value="Sign up" /></td>
				</tr>
			</table>
		</form>
	</div>
</body>
</html>