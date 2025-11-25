package com.nit.hk.jdbc;


import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;






/**
 * 
 * Develop a program to create sequences for course and student table in Oracle database (DB) 
 * 
 * 
 * 	------------------------- 1. Sequence creation Queries ------------------------
 * 	For course :
 * 		CREATE SEQUENCE course_seq
 * 		START WITH 1
 * 		INCREMENT BY 1;
 * 
 * 	For student :
 * 		CREATE SEQUENCE student_seq
 * 		START WHIT 101
 * 		INCREMENT BY 1;		
 * 
 * 	------------- 2. Queries for retrieving all sequences created in the DB ----------------- 
 *     >
 * 		SELEECT * FROM USER_SEQUENCES;
 * 
 * 
 * 	--------- 3. Queries for retrieving current value and next value from sequence -------------
 *		 
 * 	For next value :
 * 			SELECT course_seq.nextval FROM DUAL;	
 * 
 * 	For current value :
 * 			SELECT course_seq.currval FROM DUAL;			
 *  
 * 
 * 
 */



public class Test04_Stmt_SequenceCreation {

	public static void main(String[] args) throws ClassNotFoundException, SQLException   {
		
		// 1. Loading Driver into JVM.
		Class.forName("oracle.jdbc.driver.OracleDriver");
		
		// 2. Establishing connection
		
		Connection con = DriverManager.getConnection(
											"jdbc:oracle:thin:@localhost:1521:ORCL",
											"hknit4pm2","hari"
											);
		// 3. Statement Creation
		Statement stmt = con.createStatement();
		
		// 4. Executing Sequence Queries
		stmt.execute(
				"""
				CREATE SEQUENCE course_seq
				START WITH 1
				INCREMENT BY 1
				"""
				);
		stmt.execute(
				"""
				CREATE SEQUENCE student_seq
				START WITH 101
				INCREMENT BY 1
				"""
				);
		
		System.out.println("sequence is created.");
		
		// 5. Closing connection
		stmt.close();
		con.close();
		
	}

}




