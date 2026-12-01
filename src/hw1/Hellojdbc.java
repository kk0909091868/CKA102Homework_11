package hw1;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Scanner;

public class Hellojdbc {

	public static final String DRIVER = "com.mysql.cj.jdbc.Driver";

	public static final String URL = "jdbc:mysql://localhost:3306/jdbcsample?serverTimezon=Asia/Taipei";
	public static final String USER = "root";

	public static final String PASSWORD = "123456";

	public static void main(String[] args) {
		Connection con = null;
		Statement stmt = null;
		ResultSet rs = null;
		PreparedStatement pstmt =null;
		
		Scanner sc = new Scanner(System.in);
		System.out.println("請輸入要新增的部門編號");
		int no = sc.nextInt();
		System.out.println("請輸入要新增的部門名稱");
		String name = sc.next();
		System.out.println("請輸入該部門的地點");
		String location = sc.next();
		
		sc.close();
		
		try {
			Class.forName(DRIVER);

			con = DriverManager.getConnection(URL, USER, PASSWORD);
			pstmt = con.prepareStatement("insert into department values (?,?,?)");
			
			pstmt.setInt(1,no);
			pstmt.setString(2, name);
			pstmt.setString(3, location);
			
			
			pstmt.executeUpdate();
			
			
//			stmt = con.createStatement();
//			rs = stmt.executeQuery("select *from department order by deptno desc");
//			while (rs.next()) {
//				int no = rs.getInt("deptno");
//				String name = rs.getString("dname");
//				String location = rs.getString("loc");
				
//				System.out.println("DEPTNO = "+ no);
				
//			}
			
			
//			int count = stmt.executeUpdate("insert into department values (50,'資訊部','中壢')");

			System.out.println("載入成功");
			System.out.println("Hello World");

		} catch (ClassNotFoundException e) {
			e.printStackTrace();
		} catch (SQLException e) {
			e.printStackTrace();
		} finally {

			
			
			if (stmt != null) {
				try {
					stmt.close();

				} catch (SQLException e) {
					e.printStackTrace();
				}
			}

			
			
			
			if (stmt != null) {
				try {
					stmt.close();

				} catch (SQLException e) {
					e.printStackTrace();
				}
			}

			if (con != null) {
				
				try {
					con.close();

				} catch (SQLException e) {
					e.printStackTrace();
				}

			}

		}
	}
}
