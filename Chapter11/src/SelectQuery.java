import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

// SELECT query: WHERE filters, ORDER BY sorts, LIMIT takes the first rows.
// scores table: ada 72, can 95, ece 58, efe 95, naz 81.
public class SelectQuery {
	public static void main(String[] args) throws SQLException {
		try (Connection conn = DriverManager.getConnection("jdbc:sqlite::memory:")) {
			try (Statement st = conn.createStatement()) {
				st.execute("CREATE TABLE scores (player TEXT, score INTEGER)");
				st.executeUpdate("INSERT INTO scores VALUES ('ada', 72), ('can', 95), "
						+ "('ece', 58), ('efe', 95), ('naz', 81)");
			}

			String sql = "SELECT player, score FROM scores "
					+ "WHERE score > 70 "
					+ "ORDER BY player DESC LIMIT 2";
			try (Statement st = conn.createStatement();
					ResultSet rs = st.executeQuery(sql)) {
				while (rs.next()) {
					System.out.println(rs.getString("player") + " "
							+ rs.getInt("score"));
				}
			}
			// naz 81
			// efe 95

			// The other queries in the slide table
			show(conn, "SELECT player, score FROM scores WHERE score < 90 ORDER BY score DESC");
			// naz 81, ada 72, ece 58
			show(conn, "SELECT player, score FROM scores ORDER BY score DESC, player LIMIT 3");
			// can 95, efe 95, naz 81
			show(conn, "SELECT player, score FROM scores WHERE player LIKE 'e%'");
			// ece 58, efe 95
			show(conn, "SELECT COUNT(*), AVG(score), MAX(score) FROM scores WHERE score >= 60");
			// 4, 85.75, 95
		}
	}

	// Added: prints all rows of a query on one line in the form "a b, c d"
	static void show(Connection conn, String sql) throws SQLException {
		try (Statement st = conn.createStatement();
				ResultSet rs = st.executeQuery(sql)) {
			int n = rs.getMetaData().getColumnCount();
			StringBuilder sb = new StringBuilder();
			while (rs.next()) {
				if (sb.length() > 0) sb.append(", ");
				for (int i = 1; i <= n; i++)
					sb.append(i > 1 ? (n > 2 ? ", " : " ") : "").append(rs.getString(i));
			}
			System.out.println(sb);
		}
	}
}

/* Expected output:
naz 81
efe 95
naz 81, ada 72, ece 58
can 95, efe 95, naz 81
ece 58, efe 95
4, 85.75, 95
*/
