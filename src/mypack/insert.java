package mypack;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.util.Scanner;


public class insert {
	private static Scanner input;

	public static void main(String[] args) {
		int rollno;
		String name,email,city;
		input = new Scanner(System.in);
		System.out.println("Enter rollno");
		rollno=input.nextInt();
		System.out.println("enter name");
		name=input.next();
		System.out.println("enter email");
		email=input.next();
		System.out.println("enter city");
		city=input.next();
	
		try
		{
			  Connection database=Conn.getCon();
			  String sql="insert into user(rollno,name,email,city)values(?,?,?,?)";
			  PreparedStatement ps=database.prepareStatement(sql);
			  ps.setInt(1, rollno);
			  ps.setString(2, name);
			  ps.setString(3, email);
			  ps.setString(4, city);
			  ps.executeUpdate();	  
			
		}
		catch(Exception e)
		{
			e.printStackTrace();
			System.out.println("data inserted");
		}
		
	}	

}
