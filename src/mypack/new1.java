package mypack;
import java.sql.*;
public class new1 {
public static void main(String[] args) {
	try {
		Class.forName("com.mysql.jdbc.Driver");
		
		Connection cn=DriverManager.getConnection("jdbc:mysql://localhost:3306/mayank1?createDatabaseIfNotExist=true","root","root");
           PreparedStatement ps=cn.prepareStatement("sql");
           
           ps.executeUpdate("insert into kumar values(1,'hcl',900)");
          
           System.out.println("database created");
	} catch (Exception e) {
		// TODO: handle exception
		e.printStackTrace();
	}
	
}
}
