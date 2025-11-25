package com.nit.hk.jdbc;

/**
 * 
 * Develop a program to create new schema(user) in Oracle DB
 * 
 */

import java.sql.Statement;
import java.sql.Connection;
import java.sql.DriverManager;

public class Test02_Stmt_SchemaCreation{

	public static void main(String[] args) throws Exception {
		
		// 1. Loading Driver into the JVM
		Class.forName("oracle.jdbc.driver.OracleDriver");
		System.out.println("Driver loaded");
		
		
		// 2. Establishing conection
			// Connection con = DriverManager.getConnection("jdbc:oracle:thin:@localhost:1521:XE","system","Crj007");
			//																				 ----
		Connection con = DriverManager.getConnection(
				"jdbc:oracle:thin:@localhost:1521:ORCL",
				"system",
				"Crj007"
				);
		System.out.println("Connection created");
		
		// 3. Creating Statement
		Statement stmt = con.createStatement();
		System.out.println("Statement created");
		
		// 4. Executing queries
		
		stmt.execute("CREATE USER hknit4pm2 IDENTIFIED BY hari");
		stmt.execute("GRANT connect,resource,unlimited tablespace to hknit4pm2");
		
		System.out.println("user is created and DBA permission are granted ");
		
		// 5. Closing Connection
		stmt.close();
		con.close();
		
	}
	
}
