package org.jsp.serveletproj;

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

public class ExampleServlet extends HttpServlet
{
	
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) 
		throws ServletException, IOException 
	{
	// to fetch data from the form html page
			String eid=req.getParameter("i");
			int id=Integer.parseInt(eid);
			String name=req.getParameter("nm");
			String dept=req.getParameter("dp");
			String location=req.getParameter("loc");
			
         // presentation logic
			PrintWriter out=resp.getWriter();
			out.println("<html><body bgcolor='yellow'>"
					+ "<h1>Student Name is  "+name+ " from " +location+"</h1>"
					+"</body></html>");
			out.close();
			
			// persistence logic
			
			Connection con=null;
			PreparedStatement prep=null;
			String qry="insert into btm.employee values(?,?,?,?)";
			
			try {
				Class.forName("com.mysql.jdbc.Driver");
				con=DriverManager.getConnection("jdbc:mysql://localhost:3306?user=root&password=admin");
				prep=con.prepareStatement(qry);
				prep.setInt(1,id);
				prep.setString(2,name);
				prep.setString(3,dept);
				prep.setString(4,location);
				prep.executeUpdate();
				System.out.println("records saved succuess fully");
				
				
			} 
			catch (ClassNotFoundException | SQLException e) {
				e.printStackTrace();
			}
			finally {
				if(prep!=null)
				{
					try {
						prep.close();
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
