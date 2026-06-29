package com.wipro.bus.util;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBUtil {

	private static Connection con;
	
	public static Connection getConnection(){
		if(con == null) {
			try {
				Class.forName("oracle.jdbc.driver.OracleDriver");
				String user ="shyama";
				String password ="shyama";
				String url = "jdbc:oracle:thin:@localhost:1521:XE";				
				con = DriverManager.getConnection(url,user,password);
				
				
			}
			catch(Exception e) {
				System.out.println(e);
			}
		}
		return con;

	}

}