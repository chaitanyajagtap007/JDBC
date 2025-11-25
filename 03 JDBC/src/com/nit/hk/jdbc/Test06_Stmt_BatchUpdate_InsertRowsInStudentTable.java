package com.nit.hk.jdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Arrays;

/**
 * Program #6: Develop a program to run insert queries as batch
	//Test06_Stmt_BatchUpdate_InsertRowsInStudentTable.java
 * 
 */

public class Test06_Stmt_BatchUpdate_InsertRowsInStudentTable {
	public static void main(String[] args) throws ClassNotFoundException, SQLException {

		// 1. Loading driver
		Class.forName("oracle.jdbc.driver.OracleDriver");
		System.out.println("Driver loaded");
		
		//2. Establishing connection
		Connection con = DriverManager.getConnection(
					"jdbc:oracle:thin:@localhost:1521:ORCL", 
					"hknit4pm2", "hari");
		con.setAutoCommit(false);
		System.out.println("Connection is created");

		//3. Creating Statement object
		Statement stmt = con.createStatement();
		System.out.println("Statement is created is created");
		
		//4. Execute queries
	//Step #1: adding queries to the batch	
		stmt.addBatch(
			"""
			INSERT INTO student(sno, sname, course_id, course_fee)
			VALUES(student_seq.nextval, 'S1', 1, 3500)
			""");

		stmt.addBatch(
			"""
			INSERT INTO student(sno, sname, course_id, course_fee)
			VALUES(student_seq.nextval, 'S2', 2, 3500)
			""");

		stmt.addBatch(
			"""
			INSERT INTO student(sno, sname, course_id, course_fee)
			VALUES(student_seq.nextval, 'S3', 1, 3500)
			""");

		System.out.println("Queries are added to the batch and executing them ...");
		
	//Step #2: executing batch (sending all queries to DB at a time and execute them one after one)
		int[] rowsCount = stmt.executeBatch();
		System.out.println(Arrays.toString(rowsCount));
		
		System.out.println(rowsCount[0] + rowsCount[1] + rowsCount[2] + " Students details are stored");
		con.commit();
		
		//5. closing connection
		stmt.close();
		con.close();

	}
}