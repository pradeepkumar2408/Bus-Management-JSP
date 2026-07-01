<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
	<form action ="MainServlet" method="post">
		<p>Enter Source : <input type = "text" name = "source"></p>
		<p>Enter Destination : <input type = "text" name ="destination"></p>
		<button type = "submit">Search Schedule</button>
		<input type="hidden" name="operation" value="viewSchedule">
	</form>
</body>
</html>