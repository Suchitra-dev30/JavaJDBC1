package com.static_con;
import java.sql.Connection;
import java.sql.DriverManager;

public class StaticConnectionTest {

	public static void main(String[] args) {
		//For static connection 3 steps

		try {
		//1:create object for Driver class
		com.mysql.cj.jdbc.Driver d=new com.mysql.cj.jdbc.Driver();
		
		//2.register with drivermanager
		DriverManager.registerDriver(d);
		
		//3.drivermanager will return connection
	    //parameters:url,username,password
		String url="jdbc:mysql://localhost:3306/nnrg";
		String user="root";
		String password="root";
		
		Connection con =DriverManager.getConnection(url, user, password);
		System.out.println(con);
		}catch(Exception e) {
			e.printStackTrace();
		}
	}
}
