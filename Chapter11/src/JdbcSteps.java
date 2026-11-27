import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

// JDBC steps: connect, create a Statement, run the query, walk the result; try-with-resources
// closes the resources automatically in reverse order.
public class JdbcSteps {
	public static void main(String[] args) {
		String url = "jdbc:sqlite::memory:";
		String sql = "SELECT 6 * 7";
		try (Connection conn = DriverManager.getConnection(url); // 1
				Statement stmt = conn.createStatement();             // 2
				ResultSet rs = stmt.executeQuery(sql)) {             // 3
			while (rs.next()) {                                     // 4
				System.out.println(rs.getInt(1));                   // 42
			}
		} catch (SQLException e) { // 5: rs, stmt, conn are closed automatically in reverse order
			System.out.println(e.getMessage());
		}
	}
}

/* Expected output:
42
*/
