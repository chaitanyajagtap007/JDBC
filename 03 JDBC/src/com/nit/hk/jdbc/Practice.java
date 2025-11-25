package com.nit.hk.jdbc;


import java.sql.DriverManager;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class Practice {
	public static void main(String[] args) {
		
		Connection con=null;
		PreparedStatement pstmt=null;
		
		String DRIVER = "oracle.jdbc.driver.OracleDriver";
		
		try {
			
		Class.forName(DRIVER);
		
		con = DriverManager.getConnection("jdbc:oracle:thin:@localhost:1521:Orcl","hknit4pm2","hari");

		System.out.println("connection is ready");
		
		}catch(ClassNotFoundException e) {
			e.printStackTrace();
		}catch(SQLException e) {
			e.printStackTrace();
		}		
	}

}
