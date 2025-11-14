package org.jsp.revisionApp;

import java.sql.*;

public class RevisionDemo11
{
	public static void main(String[] args) 
		{
		Connection con=null;
		PreparedStatement pstmt=null;
		ResultSet rs=null;
		String qry="insert into jsp.student values (?,?,?)";
		try {
			Class.forName("com.mysql.jdbc.Driver");
			con=DriverManager.getConnection("jdbc:mysql://localhost:3306?user=root&password=admin");
			pstmt=con.prepareStatement(qry);
			pstmt.setInt(1, 103);
			pstmt.setString(2, "ganesh");
			pstmt.setDouble(3, 60.00);
			pstmt.executeUpdate();
			pstmt.setInt(1, 104);
			pstmt.setString(2, "sharath");
			pstmt.setDouble(3, 80.00);
			pstmt.executeUpdate();
			pstmt.setInt(1, 105);
			pstmt.setString(2, "phani");
			pstmt.setDouble(3, 90.00);
			pstmt.executeUpdate();
		}
		catch (ClassNotFoundException | SQLException e) {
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
