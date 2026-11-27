import java.io.*;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.util.List;
import java.util.Locale;

// NIO.2 Path and Files: creating a folder, writing/reading in one line, appending.
// The s-cedilla in "Ayse" takes 2 bytes in UTF-8: the file is 23 bytes.
public class FilesNio {
	public static void main(String[] args) throws IOException {
		Path path = Path.of("data", "grades.txt");      // Java 11+
		Files.createDirectories(path.getParent());
		Files.writeString(path, "Ali 70\nAyşe 85\nCan 90\n");
		System.out.println(path.getFileName() + ": " + Files.exists(path));   // grades.txt: true
		System.out.println("Size: " + Files.size(path) + " bytes");          // Size: 23 bytes
		List<String> lines = Files.readAllLines(path);
		for (String line : lines) {
			System.out.println(line.toUpperCase(Locale.ROOT));   // ALI 70 / AYSE 85 (with s-cedilla) / CAN 90
		}
		Files.write(path, List.of("Deniz 60"), StandardOpenOption.APPEND);
		System.out.println(Files.readAllLines(path).size() + " lines");      // 4 lines

		Files.delete(path);
		Files.delete(path.getParent());
	}
}

/* Expected output:
grades.txt: true
Size: 23 bytes
ALI 70
AYŞE 85
CAN 90
4 lines
*/
