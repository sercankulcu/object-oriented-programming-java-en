import java.io.*;

// Block-by-block copying: reading and writing in 16 KB chunks is faster than copying byte by byte.
public class BlockCopy {
	public static void main(String[] args) throws IOException {
		// Setup: a 40000-byte source file
		try (FileOutputStream w = new FileOutputStream("file.txt")) {
			w.write(new byte[40000]);
		}

		// Data is read in 16K chunks
		byte[] buf = new byte[1024 * 16];
		File src = new File("file.txt");
		File dst = new File("file2.txt");
		FileInputStream fis = new FileInputStream(src);
		FileOutputStream fos = new FileOutputStream(dst);
		BufferedInputStream bis = new BufferedInputStream(fis);
		BufferedOutputStream bos = new BufferedOutputStream(fos);
		int size;
		// Read up to 16K; -1 is returned at the end of the file.
		while ((size = bis.read(buf)) > -1)
			bos.write(buf, 0, size);   // write the chunk that was read
		bos.close();
		bis.close();
		System.out.println(dst.length() + " bytes copied");   // 40000 bytes copied

		src.delete();
		dst.delete();
	}
}

/* Expected output:
40000 bytes copied
*/
