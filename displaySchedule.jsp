<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
   <%@ page import = "java.util.ArrayList" 
   			import = "com.wipro.bus.bean.ScheduleBean"
   %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
	<% ArrayList <ScheduleBean> arr = (ArrayList<ScheduleBean>)request.getAttribute("List");
		if(arr == null){
			String msg = (String)request.getAttribute("message");
			%>
			<%=msg %>
			<%
		}else{
			%>
			<table border = '1'>
				<tr>
					<th>Schedule ID</th>
					<th>Source</th>
					<th>Destination</th>
					<th>Start Time</th>
					<th>Arrival Time</th>				
				</tr>
				<%for(ScheduleBean i : arr){
					%>
					<tr>
						<td><%=i.getScheduleId() %></td>
						<td><%=i.getSource() %></td>
						<td><%=i.getDestination() %></td>
						<td><%=i.getStartTime() %></td>
						<td><%=i.getArrivalTime() %></td>
					</tr>
					<%
					}
				%>
			</table>
			<%
		}
	%>
</body>
</html>