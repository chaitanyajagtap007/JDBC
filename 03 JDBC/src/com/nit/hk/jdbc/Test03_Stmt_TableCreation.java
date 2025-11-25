package com.nit.hk.jdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

/***
 *
 * Develop a program to create tables course and student in oracle DB.
 * course table with the columns { course_id ,course_name,course_fee } and 
 * student table with the columns { sno(pk) ,sname , course_id(fk) ,fee }
 * you must create student table as child table of course. 
 * 
 * 
 * 
 *     -------------------  Table Creation  ------------------------------ 
 * 		course table :
 * 				CREATE TABLE course(
 * 						course_id NUMBER(4) PRIMARY KEY,
 * 						course_name VARCHAR2(50) UNIQUE NOT NULL,
 * 						course_fee NUMBER(7,2)
 * 				);
 * 
 * 		student table : 
 * 				CREATE TABLE student(
 * 						sno NUMBER(4) PRIMARY KEY,
 * 						sname VARCHAR2(50) NOT NULL,
 * 						course_id NUMBER(4),
 * 						course_fee NUMBER(7,2)
 * 				);
 * 						
 * 
 * */
 

public class Test03_Stmt_TableCreation {
	public static void main(String[] args) throws ClassNotFoundException, SQLException {
		
		// 1. Loading driver into JVM.
		Class.forName("oracle.jdbc.driver.OracleDriver");
		System.out.println("driver is loaded into JVM");
		// 2. Establishing Connection 
		Connection con = DriverManager.getConnection("jdbc:oracle:thin:@localhost:1521:ORCL","hknit4pm2","hari");
		System.out.println("Connection is Created.");
		// 3. Creating Statement
		Statement stmt = con.createStatement();
		System.out.println("statement is created.");
		// 4. Executing table creation queries
		String courseTableQuery =
				"""
				CREATE TABLE course(
  						course_id NUMBER(4) PRIMARY KEY,
  						course_name VARCHAR2(50) UNIQUE NOT NULL,
  						course_fee NUMBER(7,2)
  				)
				""";
		
		String studentTableQuery = 
				"""
				CREATE TABLE student(
						sno NUMBER(4) PRIMARY KEY,
						sname VARCHAR2(50) NOT NULL,
						course_id NUMBER(4),
						course_fee NUMBER(7,2)
				)
				""";
		
		stmt.execute(courseTableQuery);
		System.out.println("course table is created.");
		
		stmt.execute(studentTableQuery);
		System.out.println("student table is created.");
		
		
	}
}
