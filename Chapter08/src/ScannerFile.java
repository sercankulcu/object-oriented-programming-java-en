import java.io.*;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Scanner;

// Reading a file line by line with Scanner; FileNotFoundException is caught if the file is missing.
public class ScannerFile {
	public static void main(String[] args) throws IOException {
		// Setup: create the file to be read
		Files.writeString(Path.of("sample.txt"), "Java\nInput Output\nStreams\n");

		Scanner scanner = null;
		try {
			scanner = new Scanner(new File("sample.txt"));
			// Read the file and print it
			while (scanner.hasNextLine()) {
				String line = scanner.nextLine();
				System.out.println(line);   // Java / Input Output / Streams
			}
		} catch (FileNotFoundException e) {
			System.err.println("File not found: " + e.getMessage());
		} finally {
			if (scanner != null)
				scanner.close();
		}

		Files.delete(Path.of("sample.txt"));
	}
}

/* Expected output:
Java
Input Output
Streams
*/
