package org.jsp.BasicApp;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class BasicDemo
{
public static void main(String[] args) 
{
	Connection con=null;
	Statement stmt=null;
	String qry="insert into btm.student values(02,'phani',79.90)";
	String qry1="delete from btm.student where id=1";
	try {
		Class.forName("com.mysql.jdbc.Driver");
		System.out.println("driver class is loaded and registerd!!!");
		con=DriverManager.getConnection("jdbc:mysql://localhost:3306?user=root&password=admin");
		System.out.println("connection established between java application and database server");
		stmt=con.createStatement();
		System.out.println("platform is created!!!!");
		stmt.executeUpdate(qry1);
		
	} 
	catch (ClassNotFoundException | SQLException e) 
	{
		e.printStackTrace();
	}
	finally {
		if(stmt!=null)
		{
			try {
				stmt.close();
			} 
			catch (SQLException e) 
			{
				e.printStackTrace();
			}
		}
		if(con!=null)
		{
			try {
				con.close();
			} 
			catch (SQLException e) 
			{
				e.printStackTrace();
			}
		}
		System.out.println("costly resources closed!!!");
	}
	
}	

}
