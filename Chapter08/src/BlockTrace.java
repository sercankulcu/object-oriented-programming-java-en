import java.io.*;

// Block copy trace: a 39-byte file is copied in 16-byte chunks as 16 + 16 + 7.
public class BlockTrace {
	public static void main(String[] args) throws IOException {
		// Setup: a 39-byte source file
		try (FileWriter w = new FileWriter("file.txt")) {
			w.write("Copy a file block by block in Java: 39!");
		}

		byte[] buf = new byte[16];
		try (InputStream in = new FileInputStream("file.txt");
			OutputStream out = new FileOutputStream("file2.txt")) {
			int size;
			while ((size = in.read(buf)) > -1) {
				out.write(buf, 0, size);
				System.out.println("size = " + size);
			}
		}
		long n = new File("file2.txt").length();
		System.out.println("Done: " + n + " bytes");
		// size = 16
		// size = 16
		// size = 7
		// Done: 39 bytes

		new File("file.txt").delete();
		new File("file2.txt").delete();
	}
}

/* Expected output:
size = 16
size = 16
size = 7
Done: 39 bytes
*/
