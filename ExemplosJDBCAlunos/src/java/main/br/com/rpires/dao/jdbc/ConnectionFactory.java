
package br.com.rpires.dao.jdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;


public class ConnectionFactory {

	private static final String URL = "jdbc:h2:mem:modulo29;DB_CLOSE_DELAY=-1;MODE=PostGRESQL";
	private static final String USER = "sa";
	private static final String PASS = "";

	public static Connection getConnection() throws SQLException {
		return DriverManager.getConnection(URL, USER, PASS);
	}

	public static Connection initConnection() throws SQLException {
		return getConnection();
	}
}
