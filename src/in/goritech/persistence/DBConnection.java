package in.goritech.persistence;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {
	private static final String DBURL="jdbc:mysql://localhost:3306/JDBCJAVAA3";
	private static final String DBUSERNAME = "root";
	private static final String DBPASSWORD = "Ramjan123";
	
	public static Connection getConnection() throws SQLException {
		 return DriverManager.getConnection(DBURL,DBUSERNAME,DBPASSWORD);
	}

}
