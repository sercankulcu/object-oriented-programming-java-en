import java.io.*;

// Byte-by-byte copying: with buffered streams, one byte is read and written at a time.
public class ByteCopy {
	public static void main(String[] args) throws IOException {
		// Setup: a 4-byte source file
		try (FileWriter w = new FileWriter("file.txt")) {
			w.write("Java");
		}

		File src = new File("file.txt");
		File dst = new File("file2.txt");
		FileInputStream fis = new FileInputStream(src);
		FileOutputStream fos = new FileOutputStream(dst);
		BufferedInputStream bis = new BufferedInputStream(fis);
		BufferedOutputStream bos = new BufferedOutputStream(fos);
		int b;
		// Read a byte; -1 is returned at the end of the file.
		while ((b = bis.read()) != -1)
			bos.write(b);    // write the byte that was read
		bos.close();
		bis.close();
		System.out.println(dst.length() + " bytes copied");   // 4 bytes copied

		src.delete();
		dst.delete();
	}
}

/* Expected output:
4 bytes copied
*/
