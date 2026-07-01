<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
	<form action="MainServlet" method="post">
		<h2>Enter Schedule Details</h2>
		<p>Source : <input type = "text" name = "source"></p>
		<p>Destination : <input type = "text" name = "destination"></p>
		<p>Start Time : <input type = "text" name = "startTime"></p>
		<p>Arrival : <input type = "text" name = "arrivalTime"></p>
		<button type = "submit" >Create Schedule</button>
		<input type="hidden" name="operation" value="newSchedule">
	</form>
</body>
</html>