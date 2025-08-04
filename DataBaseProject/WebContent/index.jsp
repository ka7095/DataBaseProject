<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<html>

<head>

    <title>Sign in</title>

</head>

<body>

<h3 align="center">Welcome to the Login Page</h3>

<form name="form" action="login" method="post">

     <th>Username (email)</th>
     <td>
         <input type="text" name="username" size="45"
                 value="<c:out value='${user.username}' />"
             />
     </td>
     
     <br><br>
<div>
    <th> Password </th>
    <td>
        <input type="password" name ="password" size="45"
                value="<c:out value='${user.password}' />"
        />
    </td>
  </div> 
       <br>
    <input type="submit" value="Sign in" />
             
</form>


<form name="form" action="register" method="post">
<input type="submit" value="Register" />
</form>

</body>

</html>