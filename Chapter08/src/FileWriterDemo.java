import java.io.*;
import java.nio.file.Files;
import java.nio.file.Path;

// Writing with FileWriter; passing true as the second parameter appends to the end of the file.
public class FileWriterDemo {
	public static void main(String[] args) throws IOException {
		try (FileWriter writer = new FileWriter("newFile.txt")) {
			writer.write("Hello, world!\n");
			writer.write("This is a FileWriter example.\n");
			System.out.println("File created and data written.");   // File created and data written.
		} catch (IOException e) {
			System.err.println("File error: " + e.getMessage());
			e.printStackTrace();
		}
		// true: append to the end of the file
		try (FileWriter app = new FileWriter("newFile.txt", true)) {
			app.write("Appended line.\n");
		} catch (IOException e) {
			System.err.println("File error: " + e.getMessage());
		}

		// The contents of the file
		for (String line : Files.readAllLines(Path.of("newFile.txt")))
			System.out.println(line);
		// Hello, world!
		// This is a FileWriter example.
		// Appended line.
		Files.delete(Path.of("newFile.txt"));
	}
}

/* Expected output:
File created and data written.
Hello, world!
This is a FileWriter example.
Appended line.
*/
