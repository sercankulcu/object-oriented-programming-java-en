import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

// Combining tables with JOIN, and NULL values: INNER JOIN returns only the rows that have a match,
// LEFT JOIN returns all rows on the left; getInt returns 0 for NULL, wasNull() tells them apart.
public class JoinQuery {
	public static void main(String[] args) throws SQLException {
		try (Connection conn = DriverManager.getConnection("jdbc:sqlite::memory:");
				Statement stmt = conn.createStatement()) {
			SchoolDatabase.create(conn);

			String sql = "SELECT s.name AS student, d.name AS dept "
					+ "FROM students s JOIN depts d "
					+ "ON s.dept_id = d.id ORDER BY s.id";
			try (ResultSet rs = stmt.executeQuery(sql)) {
				while (rs.next()) {
					System.out.println(rs.getString("student") + " - "
							+ rs.getString("dept"));
				}
			}
			// Ada - CS
			// Bora - EE
			// Cem - CS

			// LEFT JOIN: Deniz comes too, with a null department
			try (ResultSet rs = stmt.executeQuery("SELECT s.name AS student, d.name AS dept "
					+ "FROM students s LEFT JOIN depts d ON s.dept_id = d.id ORDER BY s.id")) {
				while (rs.next())
					System.out.println(rs.getString("student") + " - " + rs.getString("dept"));
			}
			// Ada - CS
			// Bora - EE
			// Cem - CS
			// Deniz - null

			// NULL values
			sql = "SELECT name, dept_id FROM students "
					+ "WHERE id >= 3";
			try (ResultSet rs = stmt.executeQuery(sql)) {
				while (rs.next()) {
					int d = rs.getInt("dept_id");
					boolean none = rs.wasNull();
					System.out.println(rs.getString("name") + " " + d
							+ (none ? " (NULL)" : ""));
				}
			}
			// Cem 1
			// Deniz 0 (NULL)
		}
	}
}

/* Expected output:
Ada - CS
Bora - EE
Cem - CS
Ada - CS
Bora - EE
Cem - CS
Deniz - null
Cem 1
Deniz 0 (NULL)
*/
