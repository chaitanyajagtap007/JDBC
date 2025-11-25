package com.nit.hk.jdbc;

/*
Develop a program to run a cursor from Java application
	for reading all employees details from a given dept.

Step #1:  Login to hknit4pm2 schema

Step #2: Create employee table

	CREATE TABLE employee( 
		eno		NUMBER(5) PRIMARY KEY, 
		ename	VARCHAR2(20),
		dept		VARCHAR2(10),
		exp		NUMBER(2)
	);

Step #4: Insert some sample records
	
	INSERT INTO employee VALUES(1, 'Hari', 'JAVA', 9);
	INSERT INTO employee VALUES(2, 'Balayya', 'JAVA', 5);
	INSERT INTO employee VALUES(3, 'Mahesh', 'DOTNET', 3);
	commit;

Step #5:	Compile below procedure with cursor 
				for retrieving all employees records from DB
				from the given dept.

	CREATE or REPLACE PROCEDURE 
		getAllEmpDetailsFromDept(
			empdept				IN		VARCHAR,
			dept_emp_cur	OUT	SYS_REFCURSOR
		 )
	IS 
	BEGIN
		OPEN dept_emp_cur FOR 

			SELECT *
			FROM	employee
			WHERE	dept LIKE empdept;

	END;
	/

Step #6: Run below application to execute above procedure
*/
//Test22_Cstmt_RunCursor.java

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.CallableStatement;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import oracle.jdbc.OracleTypes;

import java.util.Scanner;

public class Test22_Cstmt_RunCursor {

	public static void main(String[] args) 
										throws Exception{
		
		//loading driver & creating connection
		Class.forName("oracle.jdbc.driver.OracleDriver");
		Connection con = 
				DriverManager.getConnection(
						"jdbc:oracle:thin:@localhost:1521:ORCL",
						"hknit4pm2", "hari");
	
		//Creating CallableStatement
		CallableStatement cstmt = 
			con.prepareCall( 
				"{ call getAllEmpDetailsFromDept(?, ?) }") ;

		//registering out parameters
		cstmt.registerOutParameter(2, OracleTypes.CURSOR);
		
		//reading dept  
		Scanner scn = new Scanner(System.in);
		
		System.out.print("Enter dept: ");
		String dept = scn.nextLine();
		
		//setting eno to cstmt object IN parameter
		cstmt.setString(1, dept);
		
		//executing cursor
		cstmt.execute();
		
		//reading results from OUT parameter cursor
		Object 		obj	=  cstmt.getObject(2);
		ResultSet 	rs  = (ResultSet)obj;

		//printing result
		if( rs.next() ){
			
			//rows available, obtaining RSMD object
			ResultSetMetaData rsmd = rs.getMetaData();
			
			//retrieving number of columns
			int noOfColumns = rsmd.getColumnCount();

			//iterating over columns & printing column name
			for (int i = 1; i <= noOfColumns ; i ++){
				System.out.print("\t"+rsmd.getColumnName(i) );
			}
			
			System.out.println("\n-----------------------------------\n");
			
			//for counting number of rows	
			int count = 0;	

			//iterating over rows 
			//to read & print each column value from every row
			do{

				//reading data from all columns of current row	
				for (int i = 1; i <= noOfColumns ; i ++){
					System.out.print("\t");
					String value = rs.getString(i);
					if(value != null){
						System.out.print(value);
					}
				}

				//placing cursor in next line
				System.out.println();

				//incrementing row count
				count++; 

				//checking next row available or not
			}while(rs.next());

			//printing number of rows selected
			System.out.println("\n"+ count + " rows selected.");
		}else{
			System.out.println("\nno rows selected.");
		}

		//closing cstmt & con objects
		cstmt.close();
		con.close();
	}
}