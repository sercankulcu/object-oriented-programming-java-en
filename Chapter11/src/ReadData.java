import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

// Reading data: SELECT with executeQuery; the ResultSet is walked row by row with next().
public class ReadData {

	static void run() {
		String url = "jdbc:sqlite:sample.db";
		String sql = "SELECT * FROM users";
		try (Connection conn = DriverManager.getConnection(url);
				Statement stmt = conn.createStatement();
				ResultSet rs = stmt.executeQuery(sql)) {
			// The rows are read and printed one by one.
			while (rs.next()) {
				System.out.println("ID: " + rs.getInt("id")
						+ ", Name: " + rs.getString("name")
						+ ", Email: " + rs.getString("email"));
			}
		} catch (SQLException e) {
			System.out.println(e.getMessage());
		}
	}

	public static void main(String[] args) {
		CreateTable.run();   // Table created!
		InsertData.run();    // Data inserted! (1 row)
		run();               // ID: 1, Name: Ahmet Yılmaz, Email: ahmet@example.com
		Connect.deleteFile();
	}
}

/* Expected output:
Table created!
Data inserted! (1 row)
ID: 1, Name: Ahmet Yılmaz, Email: ahmet@example.com
*/
