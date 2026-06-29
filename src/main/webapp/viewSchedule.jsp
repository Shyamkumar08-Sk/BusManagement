<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>View Schedule</title>
</head>
<body>
	<form action="MainServlet" method="post">

		Enter Source : <input type="text" name="source"> <br>
		Enter Destination : <input type="text" name="destination"> <br>

		<input type="hidden" name="operation" value="viewSchedule">
		<button type="submit">Search Schedule</button>
	</form>
</body>
</html>