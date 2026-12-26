/**
 * 
 */
package br.com.rpires.dao.generic.jdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * @author rodrigo.pires
 *
 */
public class ConnectionFactory {
	
	private static Connection connection;
	
	private ConnectionFactory(Connection connection) {
		
	}
	
	public static Connection getConnection() throws SQLException {
		if (connection == null) {
			connection = initConnection();
			return connection;
		} else if (connection.isClosed()) {
			connection = initConnection();
			return connection;
		} else {
			return connection;
		}
	}
	
	private static Connection initConnection() {
        try {
            return DriverManager.getConnection(
            		System.getenv().getOrDefault("JDBC_URL", "jdbc:postgresql://localhost:15432/vendas_online_2"),
                    System.getenv().getOrDefault("JDBC_USER", "postgres"),
                    System.getenv().getOrDefault("JDBC_PASSWORD", ""));
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
	
}
