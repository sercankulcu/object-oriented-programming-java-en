import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

// Connecting to SQLite: the URL jdbc:sqlite:sample.db; if the file does not exist it is created empty.
// Compile and run (the driver jar must be on the classpath):
//     javac Connect.java
//     java -cp ".;sqlite-jdbc-3.40.0.0.jar" Connect
public class Connect {

	static void run() {
		// Path of the database file (the connection URL)
		String url = "jdbc:sqlite:sample.db";
		try (Connection conn = DriverManager.getConnection(url)) {
			// If the connection succeeds, a message is printed.
			if (conn != null) {
				System.out.println("Connected!");
			}
		} catch (SQLException e) {
			// On a connection error the error message is printed.
			System.out.println(e.getMessage());
		}
	}

	// Added: deletes the sample.db file that the examples create
	static void deleteFile() {
		try {
			Files.deleteIfExists(Path.of("sample.db"));
		} catch (IOException e) {
			System.out.println(e.getMessage());
		}
	}

	public static void main(String[] args) {
		run();           // Connected!
		deleteFile();
	}
}

/* Expected output:
Connected!
*/
