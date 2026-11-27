import java.io.*;

// SequenceInputStream reads two streams one after the other as a single stream: when the first ends it moves on to the second.
public class SequenceDemo {
	public static void main(String[] args) throws IOException {
		// Setup: two small files
		try (FileWriter w = new FileWriter("file1.txt")) {
			w.write("First file.\n");
		}
		try (FileWriter w = new FileWriter("file2.txt")) {
			w.write("Second file.\n");
		}

		try {
			FileInputStream is1 = new FileInputStream("file1.txt");
			FileInputStream is2 = new FileInputStream("file2.txt");
			SequenceInputStream sis = new SequenceInputStream(is1, is2);
			int b;
			while ((b = sis.read()) != -1)
				System.out.print((char) b);
			sis.close();     // also closes is1 and is2
		} catch (IOException e) {
			System.err.println("Read error: " + e.getMessage());
		}
		// First file.
		// Second file.

		new File("file1.txt").delete();
		new File("file2.txt").delete();
	}
}

/* Expected output:
First file.
Second file.
*/
