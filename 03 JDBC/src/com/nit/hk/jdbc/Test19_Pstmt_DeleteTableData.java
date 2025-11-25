package com.nit.hk.jdbc;

import java.io.FileReader;
import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Properties;
import java.util.Scanner;

import javax.security.auth.login.CredentialException;

/*
Develop a program to delete rows from Student table based on the user choice
of table columns

 For executing delete query we must use either  
 	1. Stmt.executeUpdate(deleteQuery) or 
 	2. PStmt objects no param executeUpdate() method

 	
*/

public class Test19_Pstmt_DeleteTableData {
	public static void main(String[] args) {
		
		Connection 			con 				= null;
		Statement stmt = null;
		PreparedStatement pstmt = null;
		PreparedStatement selectpstmt = null;
		ResultSet rs = null;
		
		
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
			
			pstmt = con.prepareStatement("DELETE student WHERE sno = ? ");
			selectpstmt = con.prepareStatement("select * from student WHERE sno = ? ");
			
			Scanner scn = new Scanner(System.in);
			
			String option = "N";
			do {
				System.out.println("\nEnter student details for Deleting ");
				System.out.print(" sno\t\t:");
				int sno = scn.nextInt(); scn.nextLine();
				
				selectpstmt.setInt(1, sno);
				displyRows(selectpstmt);
				pstmt.setInt(1, sno);
				//4. Execute Insert query
				
				int rows = pstmt.executeUpdate();
				
//				con.commit();
				System.out.println("\n"+rows + " row deleted");

				
				while(true) {
					System.out.print("\nDo you want continue(Y/N)?: "); 
					option = scn.next();scn.nextLine();
					if((option.equalsIgnoreCase("Y") || option.equalsIgnoreCase("N"))) {
						break;
					}
					System.out.println("\nError : Invalid option");
				}
			
			}while(option.equalsIgnoreCase("Y"));
			
			System.out.println("\n******* Thank You, Visit Again ********");

		
		
		}catch (ClassNotFoundException e) {
			System.err.println("Error : Driver is not loaded into JVM ");
		}catch (IOException | SQLException e) {
			e.printStackTrace();
		}
	}
private static void displyRows(PreparedStatement pstmt) {
		
		try(ResultSet rs = pstmt.executeQuery()){
			ResultSetMetaData rsmd = rs.getMetaData();
			
			//featching result from DB
			if(rs.next()) {
				for(int i=1;i<=rsmd.getColumnCount();i++) {
					System.out.print(rsmd.getColumnName(i)+"\t");
				}
				System.out.println("\n---------------------------------------------");
				
				do {
					for(int i=1;i<=rsmd.getColumnCount();i++) {
						System.out.print(rs.getString(i)+"\t");
					}
				}while(rs.next());
			}
			
		}catch (SQLException e) {
			e.printStackTrace();
		}
	}
}
