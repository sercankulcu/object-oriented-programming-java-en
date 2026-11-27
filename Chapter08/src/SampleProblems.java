import java.io.*;
import java.nio.ByteBuffer;

// Sample problems 1-4: text and binary size, overwriting and appending,
// ByteBuffer positions, seek with RandomAccessFile.
public class SampleProblems {

	// (1) "12 345" as text is 6 bytes, two ints are 8 bytes
	static void problem1() throws IOException {
		try (PrintWriter pw = new PrintWriter("s.txt")) {
			pw.print(12);
			pw.print(' ');
			pw.print(345);
		}
		System.out.println(new File("s.txt").length());   // 6
		try (DataOutputStream d = new DataOutputStream(new FileOutputStream("s.dat"))) {
			d.writeInt(12);
			d.writeInt(345);
		}
		System.out.println(new File("s.dat").length());   // 8
		new File("s.txt").delete();
		new File("s.dat").delete();
	}

	// (2) a second FileWriter overwrites the file, one opened with true appends
	static void problem2() throws IOException {
		try (FileWriter w = new FileWriter("a.txt")) {
			w.write("ab");
		}
		try (FileWriter w = new FileWriter("a.txt")) {
			w.write("cd");
		}
		try (FileWriter w = new FileWriter("a.txt", true)) {
			w.write("ef");
		}
		try (BufferedReader r = new BufferedReader(new FileReader("a.txt"))) {
			System.out.println(r.readLine());   // cdef
		}
		new File("a.txt").delete();
	}

	// (3) position/limit after flip, get, compact and clear
	static void problem3() {
		ByteBuffer b = ByteBuffer.allocate(10);
		b.put((byte) 1).put((byte) 2).put((byte) 3);
		b.flip();
		b.get();
		System.out.println(b.position() + " " + b.limit() + " " + b.remaining());   // 1 3 2
		b.compact();
		System.out.println(b.position() + " " + b.limit());                         // 2 10
		b.clear();
		System.out.println(b.position() + " " + b.limit() + " " + b.get(0));        // 0 10 2
	}

	// (4) write 4 ints (10, 20, 30, 40), read from byte 4 and from 4 bytes before the end
	static void problem4() throws IOException {
		try (RandomAccessFile f = new RandomAccessFile("r.dat", "rw")) {
			for (int i = 1; i <= 4; i++) f.writeInt(i * 10);
			f.seek(4);
			int a = f.readInt();
			f.seek(f.length() - 4);
			int b = f.readInt();
			System.out.println(a + " " + b + " " + f.getFilePointer());   // 20 40 16
		}
		new File("r.dat").delete();
	}

	public static void main(String[] args) throws IOException {
		problem1();
		problem2();
		problem3();
		problem4();
	}
}

/* Expected output:
6
8
cdef
1 3 2
2 10
0 10 2
20 40 16
*/
