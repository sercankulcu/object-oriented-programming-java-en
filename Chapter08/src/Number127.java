import java.io.*;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;

// File sizes when the number 127 is written as text (1 or 2 bytes per character)
// and as binary (1, 2, 4 bytes).
public class Number127 {
	static void writeText(String name, Charset cs) throws IOException {
		Writer w = new OutputStreamWriter(new FileOutputStream(name), cs);
		w.write(String.valueOf(127));            // "127": 3 chars
		w.close();
	}
	static void writeBinary(String name, int size) throws IOException {
		FileOutputStream fos = new FileOutputStream(name);
		DataOutputStream d = new DataOutputStream(fos);
		if (size == 1) d.writeByte(127);        // 01111111
		else if (size == 2) d.writeShort(127);  // 00000000 01111111
		else d.writeInt(127);                    // 4 bytes
		d.close();
	}
	public static void main(String[] args) throws IOException {
		writeText("text.txt", StandardCharsets.US_ASCII);
		writeText("text16.txt", StandardCharsets.UTF_16BE);
		writeBinary("b.dat", 1);  writeBinary("s.dat", 2);  writeBinary("i.dat", 4);
		String[] names = {"text.txt", "text16.txt",
						 "b.dat", "s.dat", "i.dat"};
		for (String name : names)
			System.out.println(name + ": " + new File(name).length());
		// text.txt: 3
		// text16.txt: 6
		// b.dat: 1
		// s.dat: 2
		// i.dat: 4

		// Delete the files that were created
		for (String name : names)
			new File(name).delete();
	}
}

/* Expected output:
text.txt: 3
text16.txt: 6
b.dat: 1
s.dat: 2
i.dat: 4
*/
