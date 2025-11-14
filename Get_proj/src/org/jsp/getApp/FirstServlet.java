package org.jsp.getApp;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.*;
import javax.servlet.ServletException;
import javax.servlet.http.*;

public class FirstServlet extends HttpServlet
{
	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) 
			throws ServletException, IOException 
	{
		String sid=req.getParameter("i");//"1"
		int id=Integer.parseInt(sid);
		//to retrive the data 

		Connection con=null;
		PreparedStatement pstmt=null;
		ResultSet rs=null;
		String qry="select * from btm.student1 where id=?";
		try {
			Class.forName("com.mysql.jdbc.Driver");
			con=DriverManager.getConnection("jdbc:mysql://localhost:3306?user=root&password=admin");
			pstmt=con.prepareStatement(qry);
			pstmt.setInt(1, id);
			rs=pstmt.executeQuery();
			//presentation logic
			PrintWriter out=resp.getWriter();
			if(rs.next())
			{
				String sname=rs.getString("name");
				String dept=rs.getString("dept");
				out.println("<html><body bgcolor='orange'>"
						+ "<h1> Student name is "+sname+" from "+dept+"</h1>"
						+ "</body></html>");
				out.close();

			}
			else
			{
				out.println("<html><body bgcolor='yellow'>"
						+ "<h1> No Data Found</h1>"
						+ "</body></html>");
				out.close();
			}


		} 
		catch (ClassNotFoundException | SQLException e) 
		{
			e.printStackTrace();
		}
		finally {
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
