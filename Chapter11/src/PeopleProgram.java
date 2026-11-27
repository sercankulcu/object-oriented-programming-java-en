import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

// People program: add, update, delete with PreparedStatement; list with Statement.
// Uses the people.db file and deletes it at the end.
public class PeopleProgram {

	static void add(Connection conn, String name, String surname,
			int age) throws SQLException {
		String sql = "INSERT INTO people(name, surname, age) "
				+ "VALUES(?, ?, ?)";
		try (PreparedStatement ps = conn.prepareStatement(sql)) {
			ps.setString(1, name);      // 1st question mark
			ps.setString(2, surname);   // 2nd question mark
			ps.setInt(3, age);          // 3rd question mark
			ps.executeUpdate();
		}
	}

	static void update(Connection conn, String name, String surname,
			int age) throws SQLException {
		String sql = "UPDATE people SET surname = ?, age = ? "
				+ "WHERE name = ?";
		try (PreparedStatement ps = conn.prepareStatement(sql)) {
			ps.setString(1, surname);
			ps.setInt(2, age);
			ps.setString(3, name);
			ps.executeUpdate();
		}
	}

	static void delete(Connection conn, String name) throws SQLException {
		String sql = "DELETE FROM people WHERE name = ?";
		try (PreparedStatement ps = conn.prepareStatement(sql)) {
			ps.setString(1, name);
			ps.executeUpdate();
		}
	}

	static void list(Connection conn) throws SQLException {
		String sql = "SELECT id, name, surname, age FROM people";
		try (Statement st = conn.createStatement();
				ResultSet rs = st.executeQuery(sql)) {
			while (rs.next()) {
				System.out.println(rs.getInt("id") + " " + rs.getString("name")
						+ " " + rs.getString("surname") + " " + rs.getInt("age"));
			}
			System.out.println("---");
		}
	}

	public static void main(String[] args) throws SQLException, IOException {
		Files.deleteIfExists(Path.of("people.db"));   // added: a clean start
		String url = "jdbc:sqlite:people.db";
		try (Connection conn = DriverManager.getConnection(url);
				Statement stmt = conn.createStatement()) {
			stmt.execute("CREATE TABLE IF NOT EXISTS people ("
					+ "id INTEGER PRIMARY KEY, name TEXT NOT NULL, "
					+ "surname TEXT NOT NULL, age INTEGER NOT NULL)");
			add(conn, "Ahmet", "Yılmaz", 30);
			add(conn, "Ayşe", "Demir", 40);
			update(conn, "Ahmet", "Akdeniz", 35);
			list(conn);
			delete(conn, "Ahmet");
			list(conn);
		}
		// 1 Ahmet Akdeniz 35
		// 2 Ayşe Demir 40
		// ---
		// 2 Ayşe Demir 40
		// ---
		Files.deleteIfExists(Path.of("people.db"));   // added: delete the file
	}
}

/* Expected output:
1 Ahmet Akdeniz 35
2 Ayşe Demir 40
---
2 Ayşe Demir 40
---
*/
