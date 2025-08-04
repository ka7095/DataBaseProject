<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<html>

<head>

    <title>Review</title>

</head>


<body>
<h4>Review Page</h4>


<h5>Please select an option from the following dropdown menu ${postuser} and ${url}</h5>


<form action="insertReview">


<select name = "rating" value="<c:out value='${review.rating}' />">
<option>Poor</option>
<option>Fair</option>
<option>Good</option>
<option>Excellent</option>
</select>


<h5>Comment</h5>
<input type="text" name="remark" size="45"
						value="<c:out value='${review.remark}' />" />

</br>
</br>

<input type="hidden" name="url"
						value="<c:out value= "${url}" />" />
			
			
<input type="hidden" name="postuser"
						value="<c:out value= "${postuser}" />" />
			<input type="submit" value="Submit"></input>
</form>

<form action="searchPage">
<input type="hidden" name="postuser"
						value="<c:out value= "${postuser}" />" />
			<input type="submit" value="Go back to Search Page"></input>
		</form>

</body>

</html>