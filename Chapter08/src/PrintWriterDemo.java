import java.io.*;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Locale;

// Writing a text file with PrintWriter using println and printf; the file is then printed to the screen.
public class PrintWriterDemo {
	public static void main(String[] args) throws IOException {
		PrintWriter writer = null;
		try {
			writer = new PrintWriter("newFile.txt");
			writer.println("Hello, world!");
			writer.println("This is a sample file.");
			writer.printf(Locale.ROOT, "Pi is about %.2f%n", Math.PI);
			writer.println(42);
		} catch (IOException e) {
			System.err.println("File error: " + e.getMessage());
			e.printStackTrace();
		} finally {
			if (writer != null)
				writer.close();
		}

		// The contents of the file
		for (String line : Files.readAllLines(Path.of("newFile.txt")))
			System.out.println(line);
		// Hello, world!
		// This is a sample file.
		// Pi is about 3.14
		// 42
		Files.delete(Path.of("newFile.txt"));
	}
}

/* Expected output:
Hello, world!
This is a sample file.
Pi is about 3.14
42
*/
