package com.nit.hk.jdbc;

import java.sql.*;
import java.util.*;

public class Test24_Check_Multiple_Tables_IS_Exist {

    public static void main(String[] args) {

        Connection con = null;
        PreparedStatement pstmt = null;
        Statement stmt = null;
        ResultSet rs = null;

        // Table definitions: table name -> create table SQL
        Map<String, String> tableMap = new LinkedHashMap<>();

        tableMap.put("ADMIN", """
            CREATE TABLE admin (
                aId INT PRIMARY KEY,
                aName VARCHAR2(100) NOT NULL,
                aEmail VARCHAR2(100) UNIQUE NOT NULL,
                aPassword VARCHAR2(255) NOT NULL,
                aIMG VARCHAR2(255)
            )
        """);

        tableMap.put("USERS", """            
        	CREATE TABLE user ('
        		uId INT PRIMARY KEY,
        		uName VARCHAR2(100) NOT NULL,
        		uEmail VARCHAR2(100) UNIQUE NOT NULL,
        		uPassword VARCHAR2(255) NOT NULL,
        		uIMG VARCHAR2(255)
            )
        """);

        

        try {
            // Load Oracle JDBC Driver
            Class.forName("oracle.jdbc.driver.OracleDriver");

            // Connect to the database
            con = DriverManager.getConnection(
                "jdbc:oracle:thin:@localhost:1521:ORCL",
                "hknit4pm2",
                "hari"
            );

            stmt = con.createStatement();

            for (Map.Entry<String, String> entry : tableMap.entrySet()) {
                String tableName = entry.getKey();
                String createQuery = entry.getValue();

                // Check if table exists
                String checkQuery = "SELECT table_name FROM user_tables WHERE table_name = ?";
                pstmt = con.prepareStatement(checkQuery);
                pstmt.setString(1, tableName);
                rs = pstmt.executeQuery();

                if (rs.next()) {
                    System.out.println("Table '" + tableName + "' already exists.");
                } else {
                    System.out.println("Table '" + tableName + "' does not exist. Creating it now...");
                    stmt.executeUpdate(createQuery);
                    System.out.println("Table '" + tableName + "' created successfully.");
                }

                // Close ResultSet for this iteration
                try { if (rs != null) rs.close(); } catch (Exception e) {}
            }

        } catch (ClassNotFoundException e) {
            System.out.println("Oracle JDBC Driver not found.");
            e.printStackTrace();
        } catch (SQLException e) {
            System.out.println("Database error:");
            e.printStackTrace();
        } finally {
            try { if (rs != null) rs.close(); } catch (Exception e) {}
            try { if (pstmt != null) pstmt.close(); } catch (Exception e) {}
            try { if (stmt != null) stmt.close(); } catch (Exception e) {}
            try { if (con != null) con.close(); } catch (Exception e) {}
        }
    }
}
