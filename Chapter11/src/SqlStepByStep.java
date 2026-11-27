import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

// SQL step by step: CREATE TABLE with data types/constraints, INSERT, UPDATE, DELETE, SELECT.
// Runs on a temporary in-memory database.
public class SqlStepByStep {
	public static void main(String[] args) throws SQLException {
		try (Connection conn = DriverManager.getConnection("jdbc:sqlite::memory:");
				Statement st = conn.createStatement()) {

			// CREATE TABLE and data types
			st.execute("CREATE TABLE IF NOT EXISTS members (\n"
					+ "  id    INTEGER PRIMARY KEY,   -- unique\n"
					+ "  name  TEXT NOT NULL,         -- required\n"
					+ "  email TEXT UNIQUE,           -- no repeats\n"
					+ "  age   INTEGER CHECK (age >= 0)\n"
					+ ")");
			st.executeUpdate("INSERT INTO members(name, email, age) VALUES ('Ali', 'ali@example.com', 20)");
			String[] faulty = {
				"INSERT INTO members(name, email, age) VALUES (NULL, 'x@example.com', 1)",
				"INSERT INTO members(name, email, age) VALUES ('Can', 'ali@example.com', 1)",
				"INSERT INTO members(name, email, age) VALUES ('Ece', 'ece@example.com', -3)"
			};
			for (String s : faulty) {
				try {
					st.executeUpdate(s);
				} catch (SQLException e) {
					System.out.println("constraint violation");   // constraint violation (three times: NOT NULL, UNIQUE, CHECK)
				}
			}

			// SQL step by step
			st.execute("CREATE TABLE users (id INTEGER PRIMARY KEY,\n"
					+ "                    name TEXT, email TEXT)");
			st.executeUpdate("INSERT INTO users(name, email)\n"
					+ "  VALUES('Ahmet Yılmaz', 'ahmet@example.com')");
			st.executeUpdate("INSERT INTO users(name, email)\n"
					+ "  VALUES('Ayşe Demir', 'ayse@example.com')");
			st.executeUpdate("UPDATE users SET name = 'Mehmet Akdeniz'\n"
					+ "  WHERE id = 1");
			st.executeUpdate("DELETE FROM users WHERE id = 1");
			try (ResultSet rs = st.executeQuery("SELECT * FROM users")) {
				while (rs.next())
					System.out.println(rs.getInt("id") + " " + rs.getString("name")
							+ " " + rs.getString("email"));   // 2 Ayşe Demir ayse@example.com
			}
		}
	}
}

/* Expected output:
constraint violation
constraint violation
constraint violation
2 Ayşe Demir ayse@example.com
*/
