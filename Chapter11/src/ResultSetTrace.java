import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

// ResultSet trace: the cursor starts before the first row; each next() moves one row ahead
// and returns false when no rows are left.
public class ResultSetTrace {
	public static void main(String[] args) throws SQLException, IOException {
		String url = "jdbc:sqlite:reading.db";

		// Added: prepare two users in reading.db
		try (Connection conn = DriverManager.getConnection(url);
				Statement st = conn.createStatement()) {
			st.execute("DROP TABLE IF EXISTS users");
			st.execute("CREATE TABLE users (id INTEGER PRIMARY KEY, name TEXT, email TEXT)");
			st.executeUpdate("INSERT INTO users(name, email) VALUES "
					+ "('Ahmet Yılmaz', 'ahmet@example.com'), ('Ayşe Demir', 'ayse@example.com')");
		}

		String sql = "SELECT * FROM users";
		try (Connection conn = DriverManager.getConnection(url);
				Statement stmt = conn.createStatement();
				ResultSet rs = stmt.executeQuery(sql)) {
			while (rs.next()) {
				int id = rs.getInt("id");
				String name = rs.getString("name");
				System.out.println(id + " - " + name);
			}
			System.out.println("Done reading.");
		} catch (SQLException e) {
			System.out.println(e.getMessage());
		}
		// 1 - Ahmet Yılmaz
		// 2 - Ayşe Demir
		// Done reading.

		Files.deleteIfExists(Path.of("reading.db"));
	}
}

/* Expected output:
1 - Ahmet Yılmaz
2 - Ayşe Demir
Done reading.
*/
