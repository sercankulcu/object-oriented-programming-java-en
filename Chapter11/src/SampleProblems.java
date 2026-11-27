import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

// Sample problems: (1) the new id INTEGER PRIMARY KEY gives after a deleted id;
// (2) a login check built with concatenated SQL is bypassed by injection.
public class SampleProblems {
	public static void main(String[] args) throws SQLException {
		try (Connection conn = DriverManager.getConnection("jdbc:sqlite::memory:");
				Statement stmt = conn.createStatement()) {
			// Sample Problems 1
			stmt.execute("CREATE TABLE users (id INTEGER PRIMARY KEY, name TEXT)");
			stmt.executeUpdate("INSERT INTO users(name) VALUES ('Ali')");
			stmt.executeUpdate("INSERT INTO users(name) VALUES ('Can')");
			stmt.executeUpdate("DELETE FROM users WHERE id = 2");
			stmt.executeUpdate("INSERT INTO users(name) VALUES ('Ece')");
			stmt.executeUpdate("UPDATE users SET name = 'Efe' WHERE id = 1");
			try (ResultSet rs = stmt.executeQuery("SELECT * FROM users")) {
				while (rs.next())
					System.out.println(rs.getInt("id") + " " + rs.getString("name"));
			}
			// 1 Efe
			// 2 Ece   (largest id + 1; it would be 3 with AUTOINCREMENT)

			// Sample Problems 2
			stmt.execute("CREATE TABLE people (name TEXT, password TEXT)");
			stmt.executeUpdate("INSERT INTO people VALUES ('Ali', 'secret123')");
			String name = "x";
			String password = "x' OR '1'='1";   // the password the attacker typed
			String sql = "SELECT * FROM people WHERE name = '" + name
					+ "' AND password = '" + password + "'";
			ResultSet rs = stmt.executeQuery(sql);
			boolean loggedIn = rs.next();
			rs.close();
			System.out.println(loggedIn);   // true  (AND binds before OR: the condition is always true)
		}
	}
}

/* Expected output:
1 Efe
2 Ece
true
*/
