package org.jsp.postApp;
import java.io.*;
import java.sql.*;
import javax.servlet.ServletException;
import javax.servlet.http.*;
public class FirstServlet extends HttpServlet
{
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) 
			throws ServletException, IOException 
	{
		// To fetch the data Ui/form 
		String sid=req.getParameter("i");
		int id=Integer.parseInt(sid);
		String sname=req.getParameter("nm");
		String sdept=req.getParameter("dp");
		String sperc=req.getParameter("pr");
		double perc=Double.parseDouble(sperc);
		
		//presentation logic
		PrintWriter out=resp.getWriter();
		out.println("<html><body bgcolor='orange'>"
				+ "<h1>Student name is "+sname+" from "+sdept+"</h1>"
						+ "</body></html>");
		out.close();
		
		// persistance logic / save the data into database
		
		Connection con=null;
		PreparedStatement pstmt=null;
		String qry="insert into btm.student1 values(?,?,?,?)";
		
		try {
			Class.forName("com.mysql.jdbc.Driver");
			con=DriverManager.getConnection("jdbc:mysql://localhost:3306?user=root&password=admin");
			pstmt=con.prepareStatement(qry);
			// to set the data for place holder
			pstmt.setInt(1, id);
			pstmt.setString(2, sname);
			pstmt.setString(3, sdept);
			pstmt.setDouble(4, perc);
			pstmt.executeUpdate();
			System.out.println("save the records succesfully!!!!");
			
			
		}
		catch (ClassNotFoundException | SQLException e) 
		{
			e.printStackTrace();
		}
		finally {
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
