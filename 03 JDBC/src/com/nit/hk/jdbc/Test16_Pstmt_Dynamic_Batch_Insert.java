package com.nit.hk.jdbc;


import java.io.IOException;
import java.io.FileReader;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Properties;
import java.util.Scanner;

public class Test16_Pstmt_Dynamic_Batch_Insert {
	public static void main(String[] args) {
		
		Connection con = null;
		PreparedStatement selectPstmt = null;
		PreparedStatement insertPstmt  = null;
		ResultSet rs = null;
		
		try{
			
			// loading properties from properties file
			Properties props = new Properties();
			props.load(new FileReader("driverinfo.properties"));
			
			
			// Reading driver properties from the properties object
			final String  DRIVER= props.getProperty("DRIVER");
			final String  DB_URL= props.getProperty("DB_URL");
			final String  DB_USN= props.getProperty("DB_USN");
			final String  DB_PWD= props.getProperty("DB_PWD");
			
			
			//1. loading driver into JVM
			Class.forName(DRIVER);
			
			//2. Establishing connection
			con = DriverManager.getConnection(DB_URL, DB_USN, DB_PWD);
			System.out.println("Connection creted");
				
			//3. Creating Prepared Statement object
			
			selectPstmt = con.prepareStatement(
					"""
					SELECT course_id FROM course WHERE course_name = ?
					""");
			insertPstmt = con.prepareStatement(
					"""
					INSERT INTO student(sno,sname,course_id,course_fee)
					VALUES(student_seq.nextval,?, ?, ?)
					""");
			System.out.println("prepared Statement are created");
			
			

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

					//setting course_id to PStmt object
					selectPstmt.setString(1, course);
					System.out.println("   Course is set to selectPStmt");
					
					//executing select for retrieving course_id for the given course 	
					rs = selectPstmt.executeQuery();
					System.out.println("   Select Query is executed from seletPStmt");

					if(rs.next()) {
						course_id = rs.getInt(1);
//						System.out.println(course_id);
						break;
					}else {
						System.out.println("Error : The course "+course+" is not available\n"+course_id);
					}
					
				}//while end
				
				System.out.print(" Fee\t\t:"); 
				double fee =scn.nextDouble();scn.nextLine();
				
				//4. setting values to insertPStmt
				insertPstmt.setString(1, sname);
				insertPstmt.setInt(2, course_id);
				insertPstmt.setDouble(3, fee);
				System.out.println("values are set to insertPstmt");

			
				//5. Adding INSERT query with values to batch 
				insertPstmt.addBatch();

				
				while(true) {
					System.out.print("\nDo you want continue(Y/N)?: "); 
					option = scn.next();scn.nextLine();
					if((option.equalsIgnoreCase("Y") || option.equalsIgnoreCase("N"))) {
						break;
					}
					System.out.println("\nError : Invalid option");
				}
			
			}while(option.equalsIgnoreCase("Y"));

			//6. executing batch of insert queries
			int[] rows = insertPstmt.executeBatch();
			
			int totalRows =0;
			for(int row : rows) {
				totalRows +=row;
			}
			
			System.out.println("\n"+totalRows + " row inserted, student details are stored");
			con.commit();
			System.out.println("\n******* Thank You, Visit Again ********");

		}catch (ClassNotFoundException e) {
			System.out.println("Driver is not loaded into JVM ");
		}catch (IOException | SQLException e) {
			e.printStackTrace();
		}
		
	}
}
