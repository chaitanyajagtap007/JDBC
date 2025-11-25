/*

 Develop a program to update Student table data based on the user choice
 Check whether you can update PK and FK columns values
 
  For executing update query we must use either  
  	1. Stmt.executeUpdate(updateQuery) or 
  	2. PStmt objects no param executeUpdate() method
  	
  	
 */	
package com.nit.hk.jdbc;

import java.io.FileReader;
import java.io.IOException;
import java.nio.channels.Pipe.SourceChannel;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Properties;

public class Test18_Pstmt_UpdateTableData {

	public static void main(String[] args) {
		Connection 			con 				= null;
		
		try {

			//loading properties 
			Properties props = new Properties();
			props.load(new FileReader("driverinfo.properties"));
			
			// Reading driver properties from the properties object
			final String  DRIVER= props.getProperty("DRIVER");
			final String  DB_URL= props.getProperty("DB_URL");
			final String  DB_USN= props.getProperty("DB_USN");
			final String  DB_PWD= props.getProperty("DB_PWD");
			
			//Loading driver
			Class.forName(DRIVER);
			System.out.println("driver is loaded");
			
			//2. Establishing connection
			con = DriverManager.getConnection(DB_URL, DB_USN, DB_PWD);
			System.out.println("connection is created");
			
			
		
		
		}catch (ClassNotFoundException e) {
			System.err.println("Error : Driver is not loaded into JVM ");
		}catch (IOException | SQLException e) {
			e.printStackTrace();
		}
	}
}
