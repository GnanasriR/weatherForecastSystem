<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ page import="java.util.ArrayList" %>
<%@ page import="com.wipro.weather.bean.WeatherBean" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Display schedules</title>
</head>
<body>
<%@ page import="com.wipro.weather.bean.WeatherBean" %>

<%
	String message = (String)request.getAttribute("message");
	if(message != null){
%>
	<h3><%= message %></h3>
<%
}else{
	WeatherBean bean = (WeatherBean)request.getAttribute("weatherBean");
%>
	<table border="1">
	<tr>
	    <th>Report ID</th>
	    <th>Location</th>
	    <th>Date</th>
	    <th>Temperature</th>
	    <th>Humidity</th>
	    <th>Wind</th>
	    <th>Forecast</th>
	</tr>
	
	<tr>
	    <td><%= bean.getReportId() %></td>
	    <td><%= bean.getLocation() %></td>
	    <td><%= bean.getDate() %></td>
	    <td><%= bean.getTemperature() %></td>
	    <td><%= bean.getHumidity() %></td>
	    <td><%= bean.getWind() %></td>
	    <td><%= bean.getForecast() %></td>
	</tr>
	</table>

<%
}
%>
</body>
</html>