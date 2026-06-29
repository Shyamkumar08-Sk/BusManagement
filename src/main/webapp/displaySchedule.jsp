<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>

<%@ page import="java.util.ArrayList,com.wipro.bus.bean.ScheduleBean"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Display Schedule</title>
</head>
<body>


	<%
	ArrayList<ScheduleBean> list = (ArrayList<ScheduleBean>) request.getAttribute("scheduleList");

	if (list != null && !list.isEmpty()) {
	%>

	<table border="1">
		<tr colspan="5">
			<th>Schedule ID</th>
			<th>Source</th>
			<th>Destination</th>
			<th>Start Time</th>
			<th>Arrival Time</th>
		</tr>

		<%
		for (ScheduleBean sb : list) {
		%>
		<tr>
			<td><%=sb.getScheduleId()%></td>
			<td><%=sb.getSource()%></td>
			<td><%=sb.getDestination()%></td>
			<td><%=sb.getStartTime()%></td>
			<td><%=sb.getArrivalTime()%></td>
		</tr>

		<%
		}
		%>
	</table>
	<%
	} else {
	%>

	<h1>No matching schedules exists! Please try again!</h1>

	<%
	}
	%>



</body>
</html>