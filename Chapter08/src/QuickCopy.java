import java.io.*;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;

// Shortcuts: InputStream.transferTo (Java 9+) and Files.copy (Java 7+).
public class QuickCopy {
	public static void main(String[] args) throws IOException {
		// Setup: a 4-byte source file
		Files.writeString(Path.of("file.txt"), "Java");

		// Java 9+: transferTo
		try (InputStream in = new FileInputStream("file.txt");
			OutputStream out = new FileOutputStream("file2.txt")) {
			long n = in.transferTo(out);
			System.out.println(n + " bytes transferred");   // 4 bytes transferred
		}
		// Java 7+: Files.copy
		Files.copy(Path.of("file.txt"), Path.of("file3.txt"),
				 StandardCopyOption.REPLACE_EXISTING);
		System.out.println(Files.size(Path.of("file3.txt")) + " bytes copied");   // 4 bytes copied

		Files.delete(Path.of("file.txt"));
		Files.delete(Path.of("file2.txt"));
		Files.delete(Path.of("file3.txt"));
	}
}

/* Expected output:
4 bytes transferred
4 bytes copied
*/
