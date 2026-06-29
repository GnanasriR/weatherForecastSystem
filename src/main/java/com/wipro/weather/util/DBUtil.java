package com.wipro.weather.util;

import java.sql.*;

public class DBUtil {
	private static final String url = "jdbc:oracle:thin:@localhost:1521:xe";
	private static final String uname = "system";
	private static final String pass = "admin";
	 public static Connection getDBConnection() throws ClassNotFoundException {
		Connection con = null;
		try {
			Class.forName("oracle.jdbc.driver.OracleDriver");
			con = DriverManager.getConnection(url,uname,pass);
			
		}catch(SQLException e) {
			System.out.println(e);;
		}
		return con;
	  }
	
}

