import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

// Updating data: UPDATE ... WHERE with executeUpdate.
public class UpdateData {

	static void run() {
		String url = "jdbc:sqlite:sample.db";
		String sql = "UPDATE users SET name = 'Mehmet Akdeniz' WHERE id = 1";
		try (Connection conn = DriverManager.getConnection(url);
				Statement stmt = conn.createStatement()) {
			// The data in the database is being updated.
			int n = stmt.executeUpdate(sql);
			System.out.println("Data updated! (" + n + " row)");
		} catch (SQLException e) {
			System.out.println(e.getMessage());
		}
	}

	public static void main(String[] args) {
		CreateTable.run();   // Table created!
		InsertData.run();    // Data inserted! (1 row)
		run();               // Data updated! (1 row)
		ReadData.run();      // ID: 1, Name: Mehmet Akdeniz, Email: ahmet@example.com
		Connect.deleteFile();
	}
}

/* Expected output:
Table created!
Data inserted! (1 row)
Data updated! (1 row)
ID: 1, Name: Mehmet Akdeniz, Email: ahmet@example.com
*/
