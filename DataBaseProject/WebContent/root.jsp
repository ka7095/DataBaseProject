<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>

<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>

<html>

<head>

<meta charset="ISO-8859-1">

<title>home</title>

</head>

<body>

	<h4 align="center">You successfully logged in as root.</h4>

	</br>

	<form name="form" action="initialize"  method="post">
		<input type="submit" value="Initialize Database" />
	</form>
	
	<form name="form" action="cool"  method="post">
		<input type="submit" value="Who’s Cool" />
	</form>
	
	<form name="form" action="new"  method="post">
		<input type="submit" value="Who’s New" />
	</form>
	
	<form name="form" action="hot"  method="post">
		<input type="submit" value="Who’s Hot" />
	</form>

	<form name="form" action="top"  method="post">
		<input type="submit" value="Who’s Top" />
	</form>
	<form name="form" action="popularTags"  method="post">
		<input type="submit" value="Popular Tags" />
	</form>
	
	<form name="form" action="listAllUser"  method="post">
		<input type="submit" value="Common Favorite Comedian" />
	</form>
	<form name="form" action="mostProductiveUsers"  method="post">
		<input type="submit" value="Most Productive User" />
	</form>

	<form name="form" action="positiveReviewers"  method="post">
		<input type="submit" value="Positive Reviewers" />
	</form>

	<form name="form" action="poorYoutubes"  method="post">
		<input type="submit" value="Poor Youtube" /> 
	</form>
	
	<form name="form" action="twinUsers"  method="post">
		<input type="submit" value="Twin Users" />
	</form>

		
	<form action="index.jsp">
		<input type="submit" value="Log out"></input>
	</form>



</body>

</html>