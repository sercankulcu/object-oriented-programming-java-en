import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

// Generated key: RETURN_GENERATED_KEYS reads the id the database gave to the inserted row.
public class GeneratedKey {
	public static void main(String[] args) throws SQLException {
		try (Connection conn = DriverManager.getConnection("jdbc:sqlite::memory:")) {
			SchoolDatabase.create(conn);   // there are 4 students

			String sql = "INSERT INTO students(name, dept_id) "
					+ "VALUES(?, ?)";
			try (PreparedStatement ps = conn.prepareStatement(sql,
					Statement.RETURN_GENERATED_KEYS)) {
				ps.setString(1, "Ece");
				ps.setInt(2, 3);
				ps.executeUpdate();
				try (ResultSet k = ps.getGeneratedKeys()) {
					if (k.next()) {
						System.out.println("New id: " + k.getInt(1));   // New id: 5
					}
				}
			}
		}
	}
}

/* Expected output:
New id: 5
*/
