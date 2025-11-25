package com.nit.hk.jdbc;

import java.io.FileReader;
import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Properties;

public class Test13_JDBC_DynamicCode_PropsFIle {
	public static void main(String[] args) {
		
		Connection con = null;
		Statement stmt = null;
		ResultSet rs = null;
		
		try {
			
				//Loading properties from properties file
				Properties props =new Properties();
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
				
				//3. Creating statement object
				
				stmt = con.createStatement();
				
				//4. Executed SELECT and obtain ResultSet and RSMD object
				rs = stmt.executeQuery("SELECT * FROM course ORDER BY course_id");
				ResultSetMetaData rsmd = rs.getMetaData();
				
				//5. Featching results from DB
				int count=0;
				if(rs.next()) {
					for(int i=1;i<=rsmd.getColumnCount();i++) {
						System.out.print(rsmd.getColumnName(i)+"\t");
					}
					System.out.println("\n---------------------------------------------");
					
					do {
						System.out.println(rs.getInt(1)+"\t"+rs.getString(2)+"\t"+rs.getDouble(3));
						count++;
					}while(rs.next());
				}
				System.out.println("\n"+ count + " rows selected");

				
			
		}catch (ClassNotFoundException e) {
			System.out.println("Error : Driver class is not found");
		}catch (IOException | SQLException e) {
			e.printStackTrace();
		}finally {
			
				try {
					if(rs != null)
					rs.close();
				} catch (SQLException e) { }
				
				try {
					if(stmt != null)
						stmt.close();
				} catch (SQLException e) { }
				
				try {
					if(con != null)
						con.close();
				} catch (SQLException e) { }
				
				
		}
		
		
	}
}
