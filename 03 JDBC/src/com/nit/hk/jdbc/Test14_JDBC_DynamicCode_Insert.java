package com.nit.hk.jdbc;

import java.io.FileReader;
import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Properties;
import java.util.Scanner;

/**
 * Develop a program to insert records into Student table
 * by reading student details from the keyboard from the end-user
 * as many student details as end-user enter 
 * 
 * Approach #1: Sending each student insert query to the data base individually
 * 
 */


public class Test14_JDBC_DynamicCode_Insert {
	public static void main(String[] args) {
		
		Connection con = null;
		Statement stmt = null;
		ResultSet rs = null;
		
		try {
			
			//Loading properties from properties file
			Properties props = new Properties();
			props.load(new FileReader("driverinfo.properties"));
			
			//Reading driver properties from the Properties object
			final String DRIVER = props.getProperty("DRIVER");
			final String DB_URL = props.getProperty("DB_URL");
			final String DB_USN = props.getProperty("DB_USN");
			final String DB_PWD = props.getProperty("DB_PWD");
			
			//1. Loading JDBC driver
			Class.forName(DRIVER);
			
			//2. Establishing connection
			con = DriverManager.getConnection(DB_URL,DB_USN,DB_PWD);
			con.setAutoCommit(false);
			
			//3. Creating statement object 
			stmt = con.createStatement();
			
			
			Scanner scn = new Scanner(System.in);
			
			String option ="N";
			int count=0;
			do {
				System.out.println("\nEnter student "+ ++count+" details");
				System.out.print(" sname\t\t:");
				String sname = scn.nextLine();
	
				int course_id=0;
				while(true) {
					System.out.print(" course\t\t:");
					String course = scn.nextLine();
					rs = stmt.executeQuery(
												"select course_id from course\n"+
												"WHERE course_name = '"+course+"'");
					if(rs.next()) {
						course_id = rs.getInt(1);
	//					System.out.println(course_id);
						break;
					}else {
						System.out.println("Error : The course "+course+" is not available\n");
					}
					
				}//while end
				System.out.print(" Fee\t\t:"); 
				double fee =scn.nextDouble();scn.nextLine();
			
				//4. Execute Insert query
				int rows = stmt.executeUpdate(
						"INSERT INTO student(sno,sname,course_id,course_fee)\n"+
						"VALUES (student_seq.nextval,'"+sname+"',"+course_id+","+fee+")");
				con.commit();
				System.out.println("\n"+rows + " row inserted, student details are stored");

				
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
			System.out.println("Error : Driver is not Loaded");
		}catch (IOException | SQLException e) {
			e.printStackTrace();
		}
		
	}
}
