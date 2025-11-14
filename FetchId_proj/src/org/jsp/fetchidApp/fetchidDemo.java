package org.jsp.fetchidApp;

import java.sql.*;
import java.util.Scanner;

public class fetchidDemo 
{

	public static void main(String[] args) 
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("enter sname ???");
		String sname=sc.next();
		Connection con=null;
		PreparedStatement pstmt=null;
		ResultSet rs=null;
		
		try {
			Class.forName("com.mysql.jdbc.Driver");
			con=DriverManager.getConnection("jdbc:mysql://localhost:3306?user=root&password=admin");
			pstmt=con.prepareStatement("select * from btm.student where name=?");
			// set the data for place holder
				pstmt.setString(1, sname);
				rs=pstmt.executeQuery();
				if(rs.next())
				{
					int sid=rs.getInt(1);
					double sperc=rs.getDouble(3);
					System.out.println("Student id is :"+sid);
					System.out.println("student percentage is :"+sperc);
				}
				
				else
				{
					System.err.println("invalid name :"+sname);
				}
			
		} 
		catch (ClassNotFoundException | SQLException e) {
			e.printStackTrace();
		}
		finally
		{
			if(rs!=null)
			{
				try {
					rs.close();
				} catch (SQLException e) {
					e.printStackTrace();
				}
			}
			
			if(pstmt!=null)
			{
				try {
					pstmt.close();
				} catch (SQLException e) {
					e.printStackTrace();
				}
			}
			
			if(con!=null)
			{
				try {
					con.close();
				} catch (SQLException e) {
					e.printStackTrace();
				}
			}
		}

	}

}
