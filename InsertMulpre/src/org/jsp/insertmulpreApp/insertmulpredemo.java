package org.jsp.insertmulpreApp;

import java.sql.*;

public class insertmulpredemo 
{
	public static void main(String[] args) {
		Connection con=null;
		PreparedStatement pstmt=null;
		String qry="insert into btm.student values(?,?,?)";
		
		try {
			Class.forName("com.mysql.jdbc.Driver");
			con=DriverManager.getConnection("jdbc:mysql://localhost:3306?user=root&password=admin");
			pstmt=con.prepareStatement(qry);
//			pstmt.setInt(1, 101);
//			pstmt.setString(2, "ganesh");
//			pstmt.setDouble(3, 99.99);
//			pstmt.executeUpdate();
//			
			pstmt.setInt(1, 102);
			pstmt.setString(2, "phani");
			pstmt.setDouble(3, 88.90);
			pstmt.executeUpdate();
			
			pstmt.setInt(1, 103);
			pstmt.setString(2, "vamsi");
			pstmt.setDouble(3, 80.10);
			pstmt.executeUpdate()
			;
			pstmt.setInt(1, 104);
			pstmt.setString(2, "azar");
			pstmt.setDouble(3, 90.10);
			pstmt.executeUpdate();
			
			System.out.println("query executed");
		} catch (ClassNotFoundException | SQLException e) {
			e.printStackTrace();
		}
		
		finally {
			if(pstmt!=null) {
				try {
					pstmt.close();
				} catch (SQLException e) {
					e.printStackTrace();
				}
			}
			if(con!=null) {
				try {
					con.close();
				} catch (SQLException e) {
					e.printStackTrace();
				}
			}
		}
	}
	}


