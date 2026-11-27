import java.io.*;

// Reading line by line with BufferedReader and wrapper (decorator) streams:
// the BufferedReader(FileReader) reading chain, the PrintWriter(BufferedWriter(FileWriter)) writing chain.
public class ReadLines {

	// Wrapper streams slide: two chains are built, the lines are written from one file to the other
	static void wrappers() throws IOException {
		BufferedReader reader = new BufferedReader(new FileReader("sample.txt"));
		PrintWriter writer = new PrintWriter(new BufferedWriter(new FileWriter("file2.txt")));
		String s;
		while ((s = reader.readLine()) != null) {
			writer.println(s);
		}
		reader.close();
		writer.close();
		System.out.println("file2.txt: " + new File("file2.txt").length() + " bytes");   // file2.txt: 26 bytes (29 with CRLF on Windows)
	}

	public static void main(String[] args) throws IOException {
		// Setup: create the file to be read
		try (FileWriter w = new FileWriter("sample.txt")) {
			w.write("Java\nInput Output\nStreams\n");
		}

		File file = new File("sample.txt");
		try (BufferedReader reader =
				new BufferedReader(new FileReader(file))) {
			String line;
			while ((line = reader.readLine()) != null) {
				System.out.println(line);   // Java / Input Output / Streams
			}
		} catch (IOException e) {
			System.err.println("Read error: " + e.getMessage());
			e.printStackTrace();
		}

		wrappers();

		file.delete();
		new File("file2.txt").delete();
	}
}

/* Note: the file size depends on the operating system: println writes the line end as 2 bytes (\r\n) on Windows,
   1 byte (\n) on Linux and macOS; the output below was taken on Windows (26 bytes on Linux). */
/* Expected output:
Java
Input Output
Streams
file2.txt: 29 bytes
*/
