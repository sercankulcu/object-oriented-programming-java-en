import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Statement;

// executeUpdate return values: each INSERT returns 1, UPDATE the number of matching rows,
// a DELETE that matches no row returns 0.
public class ExecuteUpdateResult {
	public static void main(String[] args) throws SQLException {
		try (Connection conn = DriverManager.getConnection("jdbc:sqlite::memory:");
				Statement stmt = conn.createStatement()) {
			stmt.execute("CREATE TABLE supplies (id INTEGER PRIMARY KEY, name TEXT, stock INTEGER)");

			String[] names = {"stapler", "scissors", "tape"};
			int[] stock = {40, 0, 15};
			PreparedStatement ins = conn.prepareStatement(
					"INSERT INTO supplies(name, stock) VALUES(?, ?)");
			for (int i = 0; i < names.length; i++) {
				ins.setString(1, names[i]);
				ins.setInt(2, stock[i]);
				ins.executeUpdate();
			}
			ins.close();
			int updated = stmt.executeUpdate(
					"UPDATE supplies SET stock = stock + 10 WHERE stock < 20");
			int deleted = stmt.executeUpdate("DELETE FROM supplies WHERE stock > 100");
			System.out.println(updated + " updated, " + deleted + " deleted");   // 2 updated, 0 deleted
		}
	}
}

/* Expected output:
2 updated, 0 deleted
*/
