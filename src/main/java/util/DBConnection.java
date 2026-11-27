package util;
import java.sql.*;

public class DBConnection {
	public static Connection connection = null;
	
	public static Connection openConnection() throws SQLException, ClassNotFoundException {
		Class.forName("com.mysql.cj.jdbc.Driver");
		String url = System.getenv("FDH_DB_URL");
		String user = System.getenv("FDH_DB_USER");
		String password = System.getenv("FDH_DB_PASSWORD");

		if (url == null || url.isBlank() || user == null || user.isBlank()
				|| password == null || password.isBlank()) {
			throw new SQLException("Set FDH_DB_URL, FDH_DB_USER, and FDH_DB_PASSWORD before connecting.");
		}

		connection = DriverManager.getConnection(url, user, password);
		return connection;
	}
}
