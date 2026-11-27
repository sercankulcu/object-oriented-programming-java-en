import java.io.*;

// Copying line by line: read with BufferedReader.readLine, write with PrintWriter.println.
public class LineCopy {
	public static void main(String[] args) throws IOException {
		// Setup: the source file
		try (FileWriter w = new FileWriter("file.txt")) {
			w.write("First line\nSecond line\nThird line\n");
		}

		File src = new File("file.txt");
		File dst = new File("file2.txt");
		FileReader fr = new FileReader(src);
		BufferedReader br = new BufferedReader(fr);
		FileWriter fw = new FileWriter(dst);
		BufferedWriter bw = new BufferedWriter(fw);
		PrintWriter pw = new PrintWriter(bw);
		String line;
		// read a line until the end of the file
		while ((line = br.readLine()) != null)
			pw.println(line);    // write the line
		pw.close();
		br.close();
		System.out.println("Copied: " + dst.getName());   // Copied: file2.txt

		src.delete();
		dst.delete();
	}
}

/* Expected output:
Copied: file2.txt
*/
