import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

// GROUP BY and HAVING: orders are grouped by customer, COUNT and SUM are computed;
// HAVING filters the groups.
public class GroupByQuery {
	public static void main(String[] args) throws SQLException {
		try (Connection conn = DriverManager.getConnection("jdbc:sqlite::memory:");
				Statement stmt = conn.createStatement()) {
			stmt.execute("CREATE TABLE orders (id INTEGER PRIMARY KEY, customer TEXT, amount INTEGER)");
			stmt.executeUpdate("INSERT INTO orders(customer, amount) VALUES "
					+ "('Ali', 120), ('Ece', 80), ('Ali', 50), ('Can', 200), ('Ali', 30), ('Ece', 40)");

			String sql = "SELECT customer, COUNT(*) AS num, "
					+ "SUM(amount) AS total FROM orders "
					+ "GROUP BY customer HAVING SUM(amount) >= 150 "
					+ "ORDER BY total DESC, customer";
			try (ResultSet rs = stmt.executeQuery(sql)) {
				while (rs.next()) {
					System.out.println(rs.getString("customer") + ": "
							+ rs.getInt("num") + " orders, "
							+ rs.getInt("total") + " TL");
				}
			}
			// Ali: 3 orders, 200 TL
			// Can: 1 orders, 200 TL
		}
	}
}

/* Expected output:
Ali: 3 orders, 200 TL
Can: 1 orders, 200 TL
*/
