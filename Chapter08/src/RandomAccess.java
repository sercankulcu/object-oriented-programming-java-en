import java.io.*;

// Sequential access (FileInputStream) reads from the start; random access (RandomAccessFile)
// jumps to the wanted position with seek.
public class RandomAccess {
	public static void main(String[] args) throws IOException {
		// Setup: a 104-byte file whose first byte is 1 and whose int at position 100 is 256
		try (FileOutputStream w = new FileOutputStream("data")) {
			byte[] b = new byte[104];
			b[0] = 1;
			b[102] = 1;   // 00 00 01 00 -> 256
			w.write(b);
		}

		// Sequential access
		FileInputStream seq = new FileInputStream("data");
		int first = seq.read();
		seq.close();
		System.out.println("First byte: " + first);              // First byte: 1
		// Random access
		RandomAccessFile raf = new RandomAccessFile("data", "rw");
		// Go to 100 bytes from the start of the file
		raf.seek(100);
		// Read a 4-byte int from position 100
		int value = raf.readInt();
		System.out.println("int at 100: " + value);    // int at 100: 256
		raf.close();

		new File("data").delete();
	}
}

/* Expected output:
First byte: 1
int at 100: 256
*/
