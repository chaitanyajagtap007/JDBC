/*
 * ========================================================================================
 * 									PreparedStatement
 * ========================================================================================
 * 1. The PreparedStatement is a Statement object.
 *    It means it is a sub interface of Statement interface 
 * 
 * 2. The PreparedStatement is used for executing a pre-compiled dynamic SQL statement 
 *    repeatedly with or without dynamic values
 *    
 * 3. The pre-compiled SQL statement means the given query's SQLPlan is generated only once
 *    at the time of PreparedStatemetn object is created, stored in PStmt object and 
 *    reused the same SQLPlan repeatedly for the new set of values. 
 *    The SQL-Plan is destroyed when this PreparedStatement object is closed.
 * 
 * 4. Unlike Statement object, the PreparedStatement object takes the SQL query 
 *    at the time of its object creation, sends to DB Server, prepares SQL-Plan 
 *    for this query and holds this SQL-Plan in its object. Later when we run
 *    execute() or executeUpdate() or executeQuery() methods, the pre-compiled 
 *    SQL query available in this PreparedStatement object in DB Server is executed.
 *    After query execution, the passed values are removed form the SQLPlan.
 *    
 * 5. In PreparedStatement interface have overloaded 
 *    	execute(), executeUpdate() and executeQuery() methods without parameters.
 *    Because the query is already passed as argument at the time of PStmt object creation,
 *    we need the 3 execute() methods only for running the pre-compiled SQL query
 *    available in PStmt object, hence these 3 execute() methods are no-param methods.
 *    
 * 6. The PStmt object is meant for just running the pre-compiled dynamic SQL statement
 * 	  Hence the PStmt interface must support 2 things
 * 		1. accepting SQL query with place holders (?s)
 * 		2. setter methods for setting values to the place holders 	        
 * 
 * 				SELECT * FROM student WHERE course_id=?
 * 												index:1
 * 				pstmt1.setInt(1, 1);
 * 				pstmt1.executeQuery();
 * 			==================================
 * 				INSERT INTO student(sid, sname, course_id, fee)
 * 				VALUES(?, ?, ?, ?)
				index: 1  2  3  4
				
 *  			pstm2.setInt(1, 101);
 *  			pstm2.setString(2, "HK");
 *  			pstm2.setInt(3, 1);
 *  			pstm2.setDouble(4, 3500);
 *  			pstm2.executeUpdate();
 * 			===================================
 * 
 * 7. The PreparedStatement interface methods
 * 		1. public boolean 	execute()
 * 		2. public int		executeUpdate()
 * 		3. public ResultSet	executeQuery()
 * 
 * 		4. public void setXxx(int index, xxx value)
 * 						//xxx is PDT, String, other DB matching DT
 * 			For example
 * 				public void setInt(int index, int value)
 * 				public void setLong(int index, long value)
 * 				public void setDouble(int index, double value)
 * 				public void setChar(int index, char value)
 * 				public void setBoolean(int index, boolean value)
 * 				public void setString(int index, String value)
 *               etc...
 *               
 * 8. The factory for obtaining PStmt object is prepareStatement(query)
 *    is available Connection interface
 *    
 *         public PreparedStatement prepareStatement(String query)  
 *         
 * 9. Redevelop the previous program by using PreparedStatement 
 *                
 */
//Test15_Pstmt_Insert.java

package com.nit.hk.jdbc;

import java.io.FileReader;
import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Properties;
import java.util.Scanner;

public class Test15_Pstmt_Insert {
	
	public static void main(String[] args) {
		
		
		Connection con = null;
		PreparedStatement selectPstmt = null;
		PreparedStatement insertPstmt = null;
		ResultSet rs = null;
		
		try {
			
			//Loading driver properties from properties file
			Properties props = new Properties();
			props.load(new FileReader("driverinfo.properties"));
			System.out.println("properties loaded ");
			
			//reading driver properties from properties
			final String DRIVER = props.getProperty("DRIVER");
			final String DB_URL = props.getProperty("DB_URL");
			final String DB_USN = props.getProperty("DB_USN");
			final String DB_PWD = props.getProperty("DB_PWD");

			
			//1. Loading JDBC Driver into JVM 
			Class.forName(DRIVER);
			System.out.println("Driver is loaded");
			
			//2. Establishing Connection
			con = DriverManager.getConnection(DB_URL,DB_USN,DB_PWD);
			System.out.println("Connection is created");
			
			con.setAutoCommit(false);
			
			//3. Creating statement object 
			selectPstmt = con.prepareStatement(
					"""
					SELECT course_id FROM course WHERE course_name = ?
					""");
			
			insertPstmt = con.prepareStatement(
					"""
					INSERT INTO student (sno,sname,course_id,course_fee)
					VALUES(student_seq.nextval, ? , ? ,? )
					""");

			System.out.println("Prepared Statements are created");
			
			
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

			
				//5. Execute Insert query
				int rows = insertPstmt.executeUpdate();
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
		
	}//main close 
}//class close 