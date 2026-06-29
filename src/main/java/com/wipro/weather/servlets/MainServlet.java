package com.wipro.weather.servlets;

import java.io.IOException;

import com.wipro.weather.bean.WeatherBean;
import com.wipro.weather.service.Administrator;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;


@WebServlet("/MainServlet")
public class MainServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
	Administrator admin;
	String result = "";
	public String addForecast(HttpServletRequest request) {
		admin = new Administrator();
		WeatherBean weatherBean = new WeatherBean();
		weatherBean.setLocation(request.getParameter("location"));
		String dateStr = request.getParameter("date");
		java.sql.Date date = java.sql.Date.valueOf(dateStr);
		weatherBean.setDate(date);
		weatherBean.setHumidity(Double.parseDouble(request.getParameter("humidity")));
		weatherBean.setTemperature(Double.parseDouble(request.getParameter("temperature")));
		weatherBean.setWind(request.getParameter("wind"));
		weatherBean.setForecast(request.getParameter("forecast"));
		result = admin.addForecast(weatherBean);
		return result;
	}
	public WeatherBean viewForecast(HttpServletRequest request) {
		admin = new Administrator();
		String location = request.getParameter("location");
		String dateStr = request.getParameter("date");
		java.sql.Date date =java.sql.Date.valueOf(dateStr);
		try {
			return admin.viewForecast(location, date);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return null;
	}
	protected void doPost(HttpServletRequest request, HttpServletResponse response)
	        throws ServletException, IOException{
	    String operation = request.getParameter("operation");
	    if(operation.equals("newForecast")){
	        String result =addForecast(request);
	        if(result.equals("INVALID INPUT")
	                || result.equals("INVALID DATE")
	                || result.equals("INVALID LOCATION")
	                || result.equals("FAILURE")) {
	            response.sendRedirect("error.html");
	         response.sendRedirect("error.html");
	        }
	        else if(result.equals("ALREADY EXISTS"))
	            response.sendRedirect("error.html");
	        else
	            response.sendRedirect("s.html");
	    }
	    else if(operation.equals("viewForecast"))
	    {
	        WeatherBean bean =  viewForecast(request);
	        if(bean == null){
	        	  request.setAttribute( "message",  "No matching records exists! please try again later!");
		            RequestDispatcher rd = request.getRequestDispatcher( "displayForecast.jsp");
		            rd.forward(request, response);	        }
	        else {
	            request.setAttribute( "weatherBean",  bean);
	            RequestDispatcher rd = request.getRequestDispatcher( "displayForecast.jsp");
	            rd.forward(request, response);
	        }
	    }
	}

}
