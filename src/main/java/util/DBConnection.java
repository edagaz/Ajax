package util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {

	private static final String url="jdbc:mysql://localhost:3307/std";
	private static final String username="root";
	private static final String password="";
	public static Connection getConnection() throws SQLException
	{
		try
		{
			Class.forName("com.mysql.cj.jdbc.Driver");
			return DriverManager.getConnection(url,username,password);
		}
		catch(Exception e)
		{
			System.out.println(e);
			throw new SQLException("JDBC Driver not found.");
		}
	} 
	
	
}
