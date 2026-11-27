import java.io.*;

// Buffered writing: data does not reach the disk until flush or close is called.
// "Record 1" is plain ASCII, so after the flush the size is 8 bytes.
public class FlushDemo {

	// Buffer and flush: the code-trace slide
	static void codeTrace() throws IOException {
		File f = new File("log.txt");
		PrintWriter pw = new PrintWriter(new FileWriter(f));
		System.out.println("0: " + f.length());   // 0: 0
		pw.print("entry1;");
		System.out.println("1: " + f.length());   // 1: 0
		pw.print("entry2;");
		System.out.println("2: " + f.length());   // 2: 0
		pw.flush();
		System.out.println("3: " + f.length());   // 3: 14
		pw.print("entry3;");
		pw.close();
		System.out.println("4: " + f.length());   // 4: 21
		pw.print("entry4;");   // closed: silently ignored
		System.out.println("error? " + pw.checkError());   // error? true
		f.delete();
	}

	public static void main(String[] args) throws IOException {
		File log = new File("log.txt");
		BufferedWriter bw = new BufferedWriter(new FileWriter(log));
		bw.write("Record 1");
		System.out.println("before: " + log.length());    // before: 0
		bw.flush();
		System.out.println("after: " + log.length());     // after: 8
		bw.close();
		log.delete();

		codeTrace();
	}
}

/* Expected output:
before: 0
after: 8
0: 0
1: 0
2: 0
3: 14
4: 21
error? true
*/
