package pwsessons;
import java.sql.SQLException;

import com.microsoft.playwright.impl.Connection;

public class Dbmgr {

	private static Connection conn = null; // mysql
	 
	// mysql
	public static void setMysqlDbConnection() throws SQLException, ClassNotFoundException {
		try {
 
			Class.forName(TestConfig.mysqldriver);
			conn = DriverManager.getConnection(TestConfig.mysqlurl, TestConfig.mysqluserName, TestConfig.mysqlpassword);
			if (!conn.isClosed())
				System.out.println("Successfully connected to MySQL server");
 
		} catch (Exception e) {
			System.err.println("Cannot connect to database server");
		}
	}
}

 
		
		
 
	