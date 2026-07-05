package util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
/*
 * Utility class for establishing
 * database connection.
 */
public class DBConnection {

	 private static final String URL = "jdbc:mysql://localhost:3306/Student_ManagementSystem";
	    private static final String USERNAME = "root";
	    private static final String PASSWORD = "1234"; 
	    
	    
	public static Connection getConnection() {
		 try {
			 Connection con = DriverManager.getConnection(URL, USERNAME, PASSWORD);
			 return con;

		    } catch (SQLException e) {

		        e.printStackTrace();
		    }

		    return null;
	}
	

}
