package Crudpackage;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBUtil {

	private static final String URL  = "jdbc:mysql://localhost:3306/crud_app";
	private static final String USER = "root";
	private static final String PASSWORD = "Skhairnar923@";


	public static Connection getConnection() throws SQLException{
		
		return DriverManager.getConnection(URL, USER, PASSWORD);
	}

}
