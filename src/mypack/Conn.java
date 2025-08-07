package mypack;

import java.sql.Connection;
import java.sql.DriverManager;

public class Conn {
	public static final String DRIVER="com.mysql.jdbc.Driver";
	public static Connection con;
	public static final String URL="jdbc:mysql://localhost:3306/";
	public static final String USERNAME="root";
	public static final String PASSWORD="root";
	public static final String DATABASE="ducat330";
	

	public static Connection getCon()
	{ 
		try 
		{
			Class.forName(DRIVER);
			System.out.println("Driver uploaded");
			Connection con=DriverManager.getConnection(URL+DATABASE,USERNAME,PASSWORD);
			System.out.println("Connection created");
			return con;
		}
		catch(Exception e)
		{
			e.printStackTrace(); 
			return null;
		}
		
		}
	}
	


	
		
