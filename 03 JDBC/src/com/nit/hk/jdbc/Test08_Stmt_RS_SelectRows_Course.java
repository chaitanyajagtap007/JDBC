package com.nit.hk.jdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import java.sql.SQLException;
import java.sql.Statement;

public class Test08_Stmt_RS_SelectRows_Course {

	public static void main(String[] args) throws ClassNotFoundException, SQLException {
		
		
		// 1. Loading Driver
		Class.forName("oracle.jdbc.driver.OracleDriver");

		// 2. Establishing Connection
		Connection con = DriverManager.getConnection("jdbc:oracle:thin:@localhost:1521:ORCL","hknit4pm2","hari");

		// 3. Creating Statementt
		Statement stmt = con.createStatement();
		
		// 4. Execution select queries and obtains ResultSet & RSMD objects.
		
		ResultSet rs = stmt.executeQuery("SELECT * FROM course");
		ResultSetMetaData rsmd = rs.getMetaData();

		// 5. Fetching column & rows RSMD & RS
		
		int count =0;
		if (rs.next()) {
			for(int i=1;i<=rsmd.getColumnCount();i++) {
				System.out.print(rsmd.getColumnName(i)+"\t");
			}
			System.out.println("\n--------------------------------------------");
			
			do {
				System.out.println(rs.getInt(1)+"\t"+rs.getString(2)+"\t"+rs.getDouble(3));
				count++;
			}while(rs.next());
			
			System.out.println("\n"+count+" rows is selected");
		}else {
			System.out.println("no rows selected");
		}
		
		
		// 6. Closing Connection
		stmt.close();
		con.close();
		
	}
}
