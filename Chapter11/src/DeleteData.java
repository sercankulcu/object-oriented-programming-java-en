import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

// Deleting data: DELETE with executeUpdate; it returns 0 if there is no row to delete.
public class DeleteData {

	static void run() {
		String url = "jdbc:sqlite:sample.db";
		String sql = "DELETE FROM users WHERE id = 1";
		try (Connection conn = DriverManager.getConnection(url);
				Statement stmt = conn.createStatement()) {
			// The data in the database is being deleted.
			int n = stmt.executeUpdate(sql);
			System.out.println("Data deleted! (" + n + " row)");
		} catch (SQLException e) {
			System.out.println(e.getMessage());
		}
	}

	public static void main(String[] args) {
		CreateTable.run();   // Table created!
		InsertData.run();    // Data inserted! (1 row)
		run();               // Data deleted! (1 row)
		run();               // Data deleted! (0 row)
		Connect.deleteFile();
	}
}

/* Expected output:
Table created!
Data inserted! (1 row)
Data deleted! (1 row)
Data deleted! (0 row)
*/
