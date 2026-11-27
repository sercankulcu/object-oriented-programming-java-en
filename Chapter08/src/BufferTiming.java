import java.io.*;

// How much does buffering speed things up? A 2 MB file is read byte by byte, unbuffered and buffered.
// The times depend on the machine.
public class BufferTiming {
	static long time(InputStream in) throws IOException {
		long start = System.nanoTime();
		while (in.read() != -1) { }          // 1 byte at a time
		in.close();
		return (System.nanoTime() - start) / 1_000_000;
	}
	public static void main(String[] args) throws IOException {
		File f = new File("big.dat");
		try (FileOutputStream fos = new FileOutputStream(f)) {
			fos.write(new byte[2 * 1024 * 1024]);   // 2 MB
		}
		long t1 = time(new FileInputStream(f));
		long t2 = time(new BufferedInputStream(new FileInputStream(f)));
		System.out.println("Unbuffered: " + t1 + " ms");   // example: Unbuffered: 3151 ms
		System.out.println("Buffered  : " + t2 + " ms");   // example: Buffered  : 94 ms
		f.delete();
	}
}

/* Note: the output of this program varies on every run (time measurement, random numbers or
   thread order); the block below is one sample run. */
/* Expected output:
Unbuffered: 2405 ms
Buffered  : 53 ms
*/
