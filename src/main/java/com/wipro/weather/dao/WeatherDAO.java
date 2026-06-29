package com.wipro.weather.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;

import com.wipro.weather.bean.WeatherBean;
import com.wipro.weather.util.DBUtil;

public class WeatherDAO {
	private Connection con;
	private PreparedStatement ps;
	private ResultSet rs;
	public String createForecast(WeatherBean weatherBean) {
		try {
			con = DBUtil.getDBConnection();
			String sql = "INSERT INTO WEATHER_TB VALUES (?,?,?,?,?,?,?)";
			ps = con.prepareStatement(sql);
			ps.setString(1,weatherBean.getReportId());
			ps.setString(2, weatherBean.getLocation());
			ps.setDate(3, new java.sql.Date( weatherBean.getDate().getTime()));
			ps.setDouble(4, weatherBean.getTemperature());
			ps.setDouble(5 , weatherBean.getHumidity());
			ps.setString(6, weatherBean.getWind());
			ps.setString(7, weatherBean.getForecast());
			if(ps.executeUpdate()>0)
				return weatherBean.getReportId();
		}catch(ClassNotFoundException | SQLException e) {
			System.out.println(e);
		}
		return "FAIL";
	}
	public WeatherBean fetchForecast(String location, Date date) {
	    WeatherBean weatherBean = null;

	    try {
	        con = DBUtil.getDBConnection();

	        String sql =
	            "SELECT * FROM WEATHER_TB WHERE LOCATION=? AND R_DATE=?";

	        ps = con.prepareStatement(sql);

	        ps.setString(1, location);
	        ps.setDate(2, new java.sql.Date(date.getTime()));

	        rs = ps.executeQuery();

	        if(rs.next()) {

	            weatherBean = new WeatherBean();

	            weatherBean.setReportId(rs.getString("REPORTID"));
	            weatherBean.setLocation(rs.getString("LOCATION"));
	            weatherBean.setDate(rs.getDate("R_DATE"));
	            weatherBean.setHumidity(rs.getDouble("HUMIDITY"));
	            weatherBean.setTemperature(rs.getDouble("TEMPERATURE"));
	            weatherBean.setWind(rs.getString("WIND"));
	            weatherBean.setForecast(rs.getString("FORECAST"));
	        }

	    } catch(Exception e) {
	        System.out.println(e);
	    }

	    return weatherBean;
	}
	public String generateReportID(String location,Date date) {
		String reportId = "";
		DateFormat format=new SimpleDateFormat("yyyyMMdd");
		String temp=format.format(date);
		String loca = location.substring(0,2);
		int seq =0;
		try{
			con  = DBUtil.getDBConnection();
		
		Statement st = con.createStatement();
		ResultSet rs = st.executeQuery("SELECT WEATHER_SEQ.NEXTVAL FROM DUAL");
		if(rs.next()) {
			 seq = rs.getInt(1);
		}
		reportId = temp+loca+String.format("%02d", seq);;
		}catch(ClassNotFoundException | SQLException e) {
			System.out.println(e);
		}
		return reportId;
	}
	public boolean reportExists(String location,Date date) {
		WeatherBean weatherBean = this.fetchForecast(location, date);
		if(weatherBean != null)
			 return true;
		return false;
		
	}


}
