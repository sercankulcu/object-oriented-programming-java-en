import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

// SQL injection: if user input is pasted into the SQL text the condition changes and all rows
// come back; PreparedStatement sends the input only as a value.
public class SqlInjection {

	static int count(ResultSet rs) throws SQLException {
		int n = 0;
		while (rs.next()) n++;
		rs.close();
		return n;
	}

	// SQL Injection
	static void injection(Connection conn, Statement stmt) throws SQLException {
		String input = "x' OR '1'='1";   // the "name" the user typed

		// DANGEROUS: the input is pasted into the SQL text
		String sql = "SELECT name FROM people WHERE name = '"
				+ input + "'";
		System.out.println(sql);
		ResultSet rs1 = stmt.executeQuery(sql);
		System.out.println("Concatenation: " + count(rs1) + " rows");

		// SAFE: the input is sent only as a value
		PreparedStatement ps = conn.prepareStatement(
				"SELECT name FROM people WHERE name = ?");
		ps.setString(1, input);
		ResultSet rs2 = ps.executeQuery();
		System.out.println("PreparedStatement: " + count(rs2) + " rows");
		ps.close();
		// SELECT name FROM people WHERE name = 'x' OR '1'='1'
		// Concatenation: 3 rows
		// PreparedStatement: 0 rows
	}

	// SQL Injection: Code Trace
	static void trace(Connection conn, Statement stmt) throws SQLException {
		String input = "x' OR '1'='1";
		String sql = "SELECT name FROM people WHERE name = '"
				+ input + "'";
		int n = 0;
		try (ResultSet rs = stmt.executeQuery(sql)) {
			while (rs.next()) n++;
		}
		System.out.println("Concatenation: " + n + " rows");
		PreparedStatement ps = conn.prepareStatement(
				"SELECT name FROM people WHERE name = ?");
		ps.setString(1, input);
		n = 0;
		try (ResultSet rs = ps.executeQuery()) { while (rs.next()) n++; }
		System.out.println("PreparedStatement: " + n + " rows");
		ps.close();
		// Concatenation: 3 rows
		// PreparedStatement: 0 rows
	}

	public static void main(String[] args) throws SQLException {
		try (Connection conn = DriverManager.getConnection("jdbc:sqlite::memory:");
				Statement stmt = conn.createStatement()) {
			stmt.execute("CREATE TABLE people (id INTEGER PRIMARY KEY, name TEXT)");
			stmt.executeUpdate("INSERT INTO people(name) VALUES ('Ali'), ('Ayse'), ('Can')");
			injection(conn, stmt);
			trace(conn, stmt);
		}
	}
}

/* Expected output:
SELECT name FROM people WHERE name = 'x' OR '1'='1'
Concatenation: 3 rows
PreparedStatement: 0 rows
Concatenation: 3 rows
PreparedStatement: 0 rows
*/
