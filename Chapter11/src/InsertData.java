import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

// Inserting data: INSERT with executeUpdate; the return value is the number of rows affected.
public class InsertData {

	static void run() {
		String url = "jdbc:sqlite:sample.db";
		String sql = "INSERT INTO users(name, email) "
				+ "VALUES('Ahmet Yılmaz', 'ahmet@example.com')";
		try (Connection conn = DriverManager.getConnection(url);
				Statement stmt = conn.createStatement()) {
			// Data is being inserted into the database.
			int n = stmt.executeUpdate(sql);
			System.out.println("Data inserted! (" + n + " row)");
		} catch (SQLException e) {
			System.out.println(e.getMessage());
		}
	}

	public static void main(String[] args) {
		CreateTable.run();   // Table created!
		run();               // Data inserted! (1 row)
		Connect.deleteFile();
	}
}

/* Expected output:
Table created!
Data inserted! (1 row)
*/
