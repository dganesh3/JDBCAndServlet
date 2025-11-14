package org.jsp.post1App;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class FirstServlet extends HttpServlet
{
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) 
			throws ServletException, IOException 
	{
		String sid=req.getParameter("i");
		int id=Integer.parseInt(sid);
		
		String sname=req.getParameter("nm");
		String dept=req.getParameter("dp");
		String perc=req.getParameter("pr");
		double sperc=Double.parseDouble(perc);
		PrintWriter out=resp.getWriter();
		out.println("<html><body bgcolor='yellow'>"
				+ "<h1>student name is "+sname+" dept "+dept+"</h1>"
						+ "</body></html>");
		out.close();
		
		Connection con=null;
		PreparedStatement pstmt=null;
		String qry="insert into btm.student1 values(?,?,?,?)";
		try {
			Class.forName("com.mysql.jdbc.Driver");
			con=DriverManager.getConnection("jdbc:mysql://localhost:3306?user=root&password=admin");
			pstmt=con.prepareStatement(qry);
			pstmt.setInt(1, id);
			pstmt.setString(2, sname);
			pstmt.setString(3, dept);
			pstmt.setDouble(4,sperc );
			pstmt.executeUpdate();
			System.out.println("updated");
		} catch (ClassNotFoundException | SQLException e) 
		{
			e.printStackTrace();
		}
		finally {
			if(pstmt!=null)
			{
				try {
					pstmt.close();
				} catch (SQLException e) 
				{
					e.printStackTrace();
				}
			}
			if(con!=null)
			{
				try {
					con.close();
				} catch (SQLException e) 
				{
					e.printStackTrace();
				}
			}
		}
	
		
		
	}
		
}
