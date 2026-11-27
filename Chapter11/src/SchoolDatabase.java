import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

// Foreign key and relationships: the depts and students tables; students.dept_id
// points to depts.id. The other examples set up these tables with create().
public class SchoolDatabase {

	static void create(Connection conn) throws SQLException {
		try (Statement st = conn.createStatement()) {
			st.execute("CREATE TABLE depts (\n"
					+ "  id INTEGER PRIMARY KEY,\n"
					+ "  name TEXT NOT NULL)");
			st.execute("CREATE TABLE students (\n"
					+ "  id INTEGER PRIMARY KEY,\n"
					+ "  name TEXT NOT NULL,\n"
					+ "  dept_id INTEGER REFERENCES depts(id))");
			st.executeUpdate("INSERT INTO depts(name) VALUES ('CS'), ('EE'), ('ME')");
			st.executeUpdate("INSERT INTO students(name, dept_id) VALUES "
					+ "('Ada', 1), ('Bora', 2), ('Cem', 1), ('Deniz', NULL)");
		}
	}

	public static void main(String[] args) throws SQLException {
		try (Connection conn = DriverManager.getConnection("jdbc:sqlite::memory:");
				Statement st = conn.createStatement()) {
			create(conn);
			try (ResultSet rs = st.executeQuery("SELECT id, name, dept_id FROM students")) {
				while (rs.next())
					System.out.println(rs.getInt(1) + " " + rs.getString(2) + " " + rs.getString(3));
			}
			// 1 Ada 1
			// 2 Bora 2
			// 3 Cem 1
			// 4 Deniz null
		}
	}
}

/* Expected output:
1 Ada 1
2 Bora 2
3 Cem 1
4 Deniz null
*/
