package mypack;
import java.sql.*;

public class kumar {
	public static void main(String[] args) {
		try {
			Class.forName("com.mysql.jdbc.Driver");
			System.out.println("Driver is uploaded");
			Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/jdbc10?IfDatabaseNotExist=true","root","root");
			Statement st=con.createStatement();
			System.out.println("database is connected in mysql");
			
		
		} catch (Exception e) {
			e.printStackTrace();
			
			// TODO: handle exception
		}
		
	}

}
