package com.nit.hk.jdbc;

import java.sql.*;

public class Test23_Check_Table_IS_Exist {

    public static void main(String[] args) {

        Connection con = null;
        PreparedStatement pstmt = null;
        Statement stmt = null;
        ResultSet rs = null;
        final String admin_Table = "admin";

        try {
            // Load Oracle JDBC Driver
            Class.forName("oracle.jdbc.driver.OracleDriver");

            // Connect to the database
            con = DriverManager.getConnection(
                "jdbc:oracle:thin:@localhost:1521:ORCL",
                "hknit4pm2",
                "hari"
            );

            // Check if table exists
            String checkQuery = "SELECT table_name FROM user_tables WHERE table_name = ?";
            pstmt = con.prepareStatement(checkQuery);
            pstmt.setString(1, admin_Table.toUpperCase());
            rs = pstmt.executeQuery();

            if (rs.next()) {
                System.out.println("Table '" + admin_Table + "' already exists.");
            } else {
                System.out.println("Table '" + admin_Table + "' does not exist. Creating it now...");

                // Create the table
                String createAdminTableQuery = """
                    CREATE TABLE admin (
                        aId INT PRIMARY KEY,
                        aName VARCHAR2(100) NOT NULL,
                        aEmail VARCHAR2(100) UNIQUE NOT NULL,
                        aPassword VARCHAR2(255) NOT NULL,
                        aIMG VARCHAR2(255)	
                    )
                """;

                stmt = con.createStatement();
                stmt.executeUpdate(createAdminTableQuery);

                System.out.println("Table '" + admin_Table + "' created successfully.");
            }

        } catch (ClassNotFoundException e) {
            System.out.println("Oracle JDBC Driver not found.");
            e.printStackTrace();
        } catch (SQLException e) {
            System.out.println("Database error:");
            e.printStackTrace();
        } finally {
            // Close resources
            try { if (rs != null) rs.close(); } catch (Exception e) {}
            try { if (pstmt != null) pstmt.close(); } catch (Exception e) {}
            try { if (stmt != null) stmt.close(); } catch (Exception e) {}
            try { if (con != null) con.close(); } catch (Exception e) {}
        }
    }
}
