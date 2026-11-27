import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

// Index: EXPLAIN QUERY PLAN shows whether a query scans the table from start to end (SCAN)
// or searches it with an index (SEARCH).
public class IndexPlan {

	static void plan(Statement st, String sql) throws SQLException {
		try (ResultSet rs = st.executeQuery("EXPLAIN QUERY PLAN " + sql)) {
			while (rs.next())
				System.out.println(rs.getString("detail"));
		}
	}

	public static void main(String[] args) throws SQLException {
		try (Connection conn = DriverManager.getConnection("jdbc:sqlite::memory:");
				Statement st = conn.createStatement()) {
			SchoolDatabase.create(conn);
			plan(st, "SELECT * FROM students WHERE name = 'Cem'");   // SCAN students
			st.execute("CREATE INDEX idx_stu_name ON students(name)");
			plan(st, "SELECT * FROM students WHERE name = 'Cem'");   // SEARCH students USING INDEX idx_stu_name (name=?)
			plan(st, "SELECT * FROM students WHERE id = 3");         // SEARCH students USING INTEGER PRIMARY KEY (rowid=?)
			plan(st, "SELECT * FROM students WHERE name LIKE '%em'"); // SCAN students
		}
	}
}

/* Expected output:
SCAN students
SEARCH students USING INDEX idx_stu_name (name=?)
SEARCH students USING INTEGER PRIMARY KEY (rowid=?)
SCAN students
*/
