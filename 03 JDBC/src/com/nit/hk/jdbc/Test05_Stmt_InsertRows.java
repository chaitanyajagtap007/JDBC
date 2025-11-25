package com.nit.hk.jdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

/**
 * 
 * Developer a program to insert rows in course table to store courses.
 * 
 *------------------------- 1. Insetr Queries ------------------------
 *	>
 *		INSERT INTO course(course_id,course_name,course_fee) VALUSE (course.seq.nextval,'Core Java',3500);	 	
 * 	
 * 
 * 
 */

public class Test05_Stmt_InsertRows {

	public static void main(String[] args) throws ClassNotFoundException, SQLException {
		
		//1. Driver loading
		Class.forName("oracle.jdbc.driver.OracleDriver");
		
		//2. Establishing connection
		Connection con = DriverManager.getConnection(
									"jdbc:oracle:thin:@localhost:1521:ORCL",
									"hknit4pm2","hari"
									);
		
		//3. Statement Creation
		Statement stmt = con.createStatement();
		System.out.println("Statement created");
		//4. Executing Insert commend
		
		String row1 =
				"""
				INSERT INTO course(course_id , course_name, course_fee) VALUES (course_seq.nextval,'Core Java',3500)
				""";
		String row2 =
				"""
				INSERT INTO course(course_id , course_name, course_fee) VALUES (course_seq.nextval,'Adv Java',4000)
				""";
		String row3 =
				"""
				INSERT INTO course(course_id , course_name, course_fee) VALUES (course_seq.nextval,'Oracle',3000)
				""";
		String row4 =
				"""
				INSERT INTO course(course_id , course_name, course_fee) VALUES (course_seq.nextval,'HTML,CSS,Java Script ',2500)
				""";
		
		stmt.executeUpdate(row1);
		stmt.executeUpdate(row2);
		stmt.executeUpdate(row3);
		stmt.executeUpdate(row4);
		
		System.out.println("row inserted");
		
		//5. Closing Connection
		stmt.close();
		con.close();
		
		
		
	}
}
