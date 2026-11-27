import java.io.*;

// BufferedInputStream reads byte by byte, BufferedReader line by line, both buffered.
// Closing the outer stream also closes the inner one.
public class BufferedRead {
	public static void main(String[] args) throws IOException {
		// Setup: create the file to be read
		try (FileWriter w = new FileWriter("file.txt")) {
			w.write("Java I/O\nBuffer\n");
		}

		try {
			FileInputStream fis = new FileInputStream("file.txt");
			BufferedInputStream bis = new BufferedInputStream(fis);
			int b;
			while ((b = bis.read()) != -1) {
				System.out.print((char) b);   // Java I/O / Buffer
			}
			bis.close();     // also closes the inner fis
		} catch (IOException e) {
			System.err.println("File error: " + e.getMessage());
		}

		try {
			FileReader fr = new FileReader("file.txt");
			BufferedReader br = new BufferedReader(fr);
			String line;
			while ((line = br.readLine()) != null) {
				System.out.println(line);       // Java I/O / Buffer
			}
			br.close();     // also closes the inner fr
		} catch (IOException e) {
			System.err.println("File error: " + e.getMessage());
		}

		new File("file.txt").delete();
	}
}

/* Expected output:
Java I/O
Buffer
Java I/O
Buffer
*/
