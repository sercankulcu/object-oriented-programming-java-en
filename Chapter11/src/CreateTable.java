import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

// Creating a table: CREATE TABLE IF NOT EXISTS with Statement.execute.
public class CreateTable {

	static void run() {
		String url = "jdbc:sqlite:sample.db";
		String sql = "CREATE TABLE IF NOT EXISTS users "
				+ "(id INTEGER PRIMARY KEY, name TEXT, email TEXT)";
		try (Connection conn = DriverManager.getConnection(url);
				Statement stmt = conn.createStatement()) {
			// The table is being created.
			stmt.execute(sql);
			System.out.println("Table created!");
		} catch (SQLException e) {
			System.out.println(e.getMessage());
		}
	}

	public static void main(String[] args) {
		run();                  // Table created!
		Connect.deleteFile();
	}
}

/* Expected output:
Table created!
*/
