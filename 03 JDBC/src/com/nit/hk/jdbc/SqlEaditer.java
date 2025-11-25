package com.nit.hk.jdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Arrays;
import java.util.Iterator;

public class SqlEaditer {
	
	public static void main(String[] args) {
		
		System.out.println();
		
		Connection con = null;
		Statement stmt = null;
		
		
		try {
			
			// Loading driver 
			Class.forName("oracle.jdbc.driver.OracleDriver");
//			System.out.println("driver is loaded");
			
			//Establishing connection
			con = DriverManager.getConnection("jdbc:oracle:thin:@localhost:1521:ORCL","hknit4pm2","hari");
//			System.out.println("Connection is created");
			
			//Creating Prepaired statement object
			stmt = con.createStatement();
			ResultSet rs = stmt.executeQuery("SELECT * FROM course ORDER BY course_id");
//			System.out.println("query is executed");
			
			displayRows(rs);
			
		}catch (ClassNotFoundException  e) {
			System.out.println("Error : Driver is not loaded into JVM");
		}catch (SQLException e) {
			e.printStackTrace();
		}

	
		

	}
	
	
	private static void displayRows(ResultSet rs) {
//		System.out.println("in display rows");
		try {
			
			ResultSetMetaData rsmd = rs.getMetaData();
			
			 int columnCount = rsmd.getColumnCount();
//			 System.out.println(columnCount);
			 int[] columnWidths = new int[columnCount];
//			 System.out.println(Arrays.toString(columnWidths));
           
			 // Determine the appropriate width for each column
            for (int i = 1; i <= columnCount; i++) {
//            	System.out.println(rsmd.getColumnDisplaySize(i) +"\t\t"+ rsmd.getColumnName(i).length());
            	if(rsmd.getColumnDisplaySize(i) > rsmd.getColumnName(i).length()) {
            		columnWidths[i - 1] = rsmd.getColumnDisplaySize(i); // Start with the data type length
//	            	System.out.println(Arrays.toString(columnWidths));
            	}else {
            		columnWidths[i - 1] = rsmd.getColumnName(i).length(); // Start with the data type length
//            		System.out.println(Arrays.toString(columnWidths));            		
            	}
            
            
            }
//            System.out.println(Arrays.toString(columnWidths));
        
            
            
            if(rs.next()) {
            	
            	 for (int i = 1; i <= columnCount; i++) {
                     System.out.print(formatOutput(rsmd.getColumnName(i), columnWidths[i - 1]) + " ");
                 }
            	 System.out.println();

            	 // Print separator 
                 for (int width : columnWidths) {
                     System.out.print("-".repeat(width) + " ");
                 }
                 System.out.println();
                 do {
                     for (int i = 1; i <= columnCount; i++) {
                         String data = rs.getString(i) == null ? "NULL" : rs.getString(i);
                         System.out.print(formatOutput(data, columnWidths[i - 1]) + " ");
                     }
                     System.out.println();
                 }while (rs.next());
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
	
    // Helper method to format output based on column width
    private static String formatOutput(String value, int width) {
        return String.format("%-" + width + "s", value); // Left-align with padding
    }
	
}
