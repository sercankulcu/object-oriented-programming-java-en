import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

// Connecting to MySQL: getConnection with the server address, user name and password.
// This environment has no MySQL server or driver: the connection error is caught and printed.
public class MySqlConnection {
	public static void main(String[] args) {
		String url = "jdbc:mysql://localhost:3306/testdb";
		String user = "root";
		String password = "secret";
		String sql = "SELECT id, name, email FROM users";
		try (Connection conn =
				DriverManager.getConnection(url, user, password);
				Statement stmt = conn.createStatement();
				ResultSet rs = stmt.executeQuery(sql)) {
			while (rs.next()) {
				System.out.println(rs.getInt("id") + " "
						+ rs.getString("name"));
			}
		} catch (SQLException e) {
			System.out.println("no server");   // added
			System.out.println(e.getMessage());
		}
		// no server
		// No suitable driver found for jdbc:mysql://localhost:3306/testdb
	}
}

/* Expected output:
no server
No suitable driver found for jdbc:mysql://localhost:3306/testdb
*/
