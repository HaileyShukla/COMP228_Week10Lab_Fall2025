/*
 * Database connection
 * author: HaileyShukla
 * Lab10 
 */
package application;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Database {
    // TODO: setting my credentials and establishing a connection
	private static final String DB_DRIVER = "com.mysql.cj.jdbc.Driver";
    private static final String url  = "jdbc:mysql://localhost:3306/wk10_lab_haileyshukla";
    private static final String user = "root";
    private static final String pass = "sqlcen";

    public static Connection getDBConnection() {
		Connection connection = null;

		try {
			Class.forName(DB_DRIVER);
		} catch (ClassNotFoundException ex) {
			System.out.println(ex.getStackTrace());
			System.out.println(ex.getMessage());
		}

		try {
			connection = DriverManager.getConnection(url,user,pass);
			return connection;
		} catch (SQLException ex) {
			System.out.println(ex.getSQLState());
			System.out.println(ex.getMessage());
		}

		return connection;
	}
}