import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

// Checked exceptions: FileNotFoundException, IOException, SQLException,
// ParseException, ClassNotFoundException. The file to read is created in the
// temp folder and deleted at the end; there is no MySQL server, the connection error is caught.
public class FileExceptions {

	// FileNotFoundException
	static void fileNotFound() {
		try {
			FileReader fileReader = new FileReader("file.txt");
		} catch (FileNotFoundException e) {
			// Handle the missing file
			System.out.println(e);   // java.io.FileNotFoundException: file.txt (The system cannot find the file specified)
		}
	}

	// IOException
	static void readFile(String path) {
		try {
			BufferedReader reader =
				new BufferedReader(new FileReader(path));
			String line;
			while ((line = reader.readLine()) != null) {
				System.out.println(line);   // first line  second line
			}
			reader.close();
		} catch (IOException e) {
			// Handle the I/O error
			e.printStackTrace();
		}

		// the same job with try-with-resources
		try (BufferedReader reader =
				new BufferedReader(new FileReader(path))) {
			String line;
			while ((line = reader.readLine()) != null) {
				System.out.println(line);  // first line  second line
			}
		} catch (IOException e) {
			System.out.println(e.getMessage());
		}
	}

	// SQLException (no MySQL driver/server: the connection cannot be made)
	static void sqlExample() {
		try {
			Connection connection =
				DriverManager.getConnection("jdbc:mysql://localhost/school");
			PreparedStatement preparedStatement =
				connection.prepareStatement("SELECT user_id FROM users");
			// Run the query and process the results
			ResultSet resultSet = preparedStatement.executeQuery();
			while (resultSet.next()) {
				// Process the results
				System.out.println("User ID: " + resultSet.getInt("user_id"));
			}
			// Close the connection
			connection.close();
		} catch (SQLException e) {
			// Handle the SQLException
			System.out.println(e);   // java.sql.SQLException: No suitable driver found for jdbc:mysql://localhost/school
			System.out.println("(no MySQL server: the connection could not be made)");
		}
	}

	// ParseException and ClassNotFoundException
	static void parseAndClassNotFound() {
		try {
			SimpleDateFormat form =
				new SimpleDateFormat("dd/MM/yy");
			Date date = form.parse("01-01-2022");
		} catch (ParseException e) {
			// Handle the parse error
			System.out.println(e);   // java.text.ParseException: Unparseable date: "01-01-2022"
		}

		try {
			Class.forName("java.util.Scanner");
			System.out.println("Scanner loaded");   // Scanner loaded
			// Try to load a class that does not exist
			Class.forName("com.example.NonExistentClass");
		} catch (ClassNotFoundException e) {
			System.out.println(e);   // java.lang.ClassNotFoundException: com.example.NonExistentClass
		}
	}

	public static void main(String[] args) throws IOException {
		fileNotFound();

		Path temp = Files.createTempFile("chapter06_", ".txt");
		try {
			Files.write(temp, List.of("first line", "second line"));
			String path = temp.toString();
			readFile(path);
		} finally {
			Files.deleteIfExists(temp);
		}

		sqlExample();
		parseAndClassNotFound();
	}
}

/* Expected output:
java.io.FileNotFoundException: file.txt (The system cannot find the file specified)
first line
second line
first line
second line
java.sql.SQLException: No suitable driver found for jdbc:mysql://localhost/school
(no MySQL server: the connection could not be made)
java.text.ParseException: Unparseable date: "01-01-2022"
Scanner loaded
java.lang.ClassNotFoundException: com.example.NonExistentClass
*/
