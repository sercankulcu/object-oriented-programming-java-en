import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Statement;

// Batch processing: addBatch collects 1000 INSERTs, executeBatch sends them at once
// and a single commit makes them permanent.
public class BatchInsert {
	public static void main(String[] args) throws SQLException {
		try (Connection conn = DriverManager.getConnection("jdbc:sqlite::memory:")) {
			try (Statement st = conn.createStatement()) {
				st.execute("CREATE TABLE readings (id INTEGER PRIMARY KEY, value INTEGER)");
			}

			conn.setAutoCommit(false);
			try (PreparedStatement ps = conn.prepareStatement(
					"INSERT INTO readings(value) VALUES(?)")) {
				for (int i = 1; i <= 1000; i++) {
					ps.setInt(1, i);
					ps.addBatch();
				}
				int[] result = ps.executeBatch();
				conn.commit();
				System.out.println(result.length + " statements, "
						+ "the first affected " + result[0] + " row");   // 1000 statements, the first affected 1 row
			} catch (SQLException e) {
				conn.rollback();
				throw e;
			} finally {
				conn.setAutoCommit(true);
			}
		}
	}
}

/* Expected output:
1000 statements, the first affected 1 row
*/
