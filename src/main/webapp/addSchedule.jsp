<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Add Schedule</title>
</head>
<body>

	<form action="MainServlet" method="post">

		Source : <input type="text" name="Source"> <br>
		Destination : <input type="text" name="Destination"> <br>

		StartTime : <input type="text" name="StartTime"><br>
		ArrivalTime : <input type="text" name="ArrivalTime"> <br>

		<input type="hidden" name="operation" value="newSchedule">

		<button type="submit">Create Schedule</button>

	</form>

</body>

</html>