import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

// Money transfer example (transaction): the deposit and the withdrawal either both become permanent (commit)
// or both are undone (rollback). CHECK (balance >= 0) prevents a negative balance.
public class Transfer {
	static final String DEPOSIT =
			"UPDATE accounts SET balance = balance + ? WHERE id = ?";
	static final String WITHDRAW =
			"UPDATE accounts SET balance = balance - ? WHERE id = ?";

	static void transfer(Connection conn, int from, int to,
			int amount) throws SQLException {
		conn.setAutoCommit(false);         // transaction starts
		try (PreparedStatement p1 = conn.prepareStatement(DEPOSIT);
				PreparedStatement p2 = conn.prepareStatement(WITHDRAW)) {
			p1.setInt(1, amount);  p1.setInt(2, to);
			p1.executeUpdate();              // deposit to the receiver
			p2.setInt(1, amount);  p2.setInt(2, from);
			p2.executeUpdate();              // withdraw from the sender
			conn.commit();                   // make it permanent
			System.out.println(amount + " TL transferred.");
		} catch (SQLException e) {
			conn.rollback();                 // undo
			System.out.println("Rolled back: " + amount + " TL");
		} finally {
			conn.setAutoCommit(true);
		}
	}

	// Added: prints the accounts
	static void printAll(Connection conn) throws SQLException {
		try (Statement st = conn.createStatement();
				ResultSet rs = st.executeQuery("SELECT owner, balance FROM accounts ORDER BY id")) {
			while (rs.next())
				System.out.println(rs.getString("owner") + ": " + rs.getInt("balance"));
		}
	}

	public static void main(String[] args) throws SQLException {
		String url = "jdbc:sqlite::memory:";  // in memory, temporary
		try (Connection conn = DriverManager.getConnection(url);
				Statement st = conn.createStatement()) {
			st.execute("CREATE TABLE accounts (id INTEGER PRIMARY KEY, "
					+ "owner TEXT, balance INTEGER CHECK (balance >= 0))");
			st.execute("INSERT INTO accounts(owner, balance) "
					+ "VALUES ('Ali', 1000), ('Ece', 500)");
			transfer(conn, 1, 2, 300);    // Ali -> Ece 300 TL
			transfer(conn, 1, 2, 5000);   // Ali can't afford it
			printAll(conn);
		}
		// 300 TL transferred.
		// Rolled back: 5000 TL
		// Ali: 700
		// Ece: 800
	}
}

/* Expected output:
300 TL transferred.
Rolled back: 5000 TL
Ali: 700
Ece: 800
*/
