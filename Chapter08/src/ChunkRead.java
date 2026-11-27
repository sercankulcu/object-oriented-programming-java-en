import java.io.*;

// FileInputStream.read(array): reads at most array.length bytes into the array and returns the number read.
public class ChunkRead {
	public static void main(String[] args) throws IOException {
		// Setup: a 12-byte file
		try (FileWriter w = new FileWriter("file.txt")) {
			w.write("Hello, Java!");
		}

		try (FileInputStream fis = new FileInputStream("file.txt")) {
			byte[] buf = new byte[4];
			int n;
			while ((n = fis.read(buf)) != -1) {
				System.out.println(n + ": " + new String(buf, 0, n));
			}
		}
		// 4: Hell
		// 4: o, J
		// 4: ava!
		new File("file.txt").delete();
	}
}

/* Expected output:
4: Hell
4: o, J
4: ava!
*/
