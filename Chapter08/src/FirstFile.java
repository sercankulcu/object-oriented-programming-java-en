import java.io.*;

// First file program: writing text with FileWriter, writing a single byte with FileOutputStream, and reading it back.
// The u-umlaut in "Merhaba, dunya!" takes 2 bytes in UTF-8, so the file is 16 bytes.
public class FirstFile {
	public static void main(String[] args) throws IOException {
		// Write to a text file
		FileWriter writer = new FileWriter("file.txt");
		writer.write("Merhaba, dünya!");
		writer.close();
		// Write one byte to a binary file
		FileOutputStream out = new FileOutputStream("data.dat");
		out.write(127);
		out.close();
		// Read from the binary file
		FileInputStream stream = new FileInputStream("data.dat");
		int b = stream.read();
		stream.close();
		System.out.println("Byte read: " + b);                      // Byte read: 127
		File text = new File("file.txt");
		System.out.println("file.txt: " + text.length() + " bytes");   // file.txt: 16 bytes

		// Delete the files that were created
		text.delete();
		new File("data.dat").delete();
	}
}

/* Expected output:
Byte read: 127
file.txt: 16 bytes
*/
