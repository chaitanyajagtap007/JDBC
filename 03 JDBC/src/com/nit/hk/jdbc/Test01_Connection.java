package com.nit.hk.jdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Test01_Connection {
	public static void main(String[] args) throws ClassNotFoundException, SQLException {
	
/**
 * 
 * 			
		//1 Oracle DB Driver information
			final String DB_DRIVER 	= "oracle.jdbc.driver.OracleDriver";
			final String DB_URL 	= "jdbc:oracle:thin:@localhost:1521:ORCL";
			final String DB_USN		= "system";
			final String DB_PWD		= "Crj007";
			
		//2 Loading Driver into JVM
			Class.forName(DB_DRIVER);
			
		//3 Establishing  Connection to DB
			Connection con = DriverManager.getConnection(DB_URL, DB_USN, DB_PWD);
			
		//4 Printing Connection object Class name
			System.out.println(con);
			
		//5 Closing Connection 
			con.close();		

*
*/
		// 1. Loading Driver into JVM
		Class.forName("oracle.jdbc.driver.OracleDriver");
		System.out.println("driver is loaded");
		
		// 2. Creating Connection to DB
		Connection con = DriverManager.getConnection("jdbc:oracle:thin:@localhost:1521:ORCL", "system", "Crj007");
		System.out.println("connecion is created");
		
		// 3. Printing connection object class name
		System.out.println(con);
	
		// 4. Closing Connection
		con.close();
		
	}
}

