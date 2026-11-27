import java.io.*;
import java.nio.charset.StandardCharsets;

// Specifying the character encoding: a file written as UTF-8 and read as ISO-8859-1 garbles the Turkish letters.
// The text is written with unicode escapes so that the Turkish letters show up regardless of the editor.
public class EncodingRead {
	public static void main(String[] args) throws IOException {
		File file = new File("turkish.txt");
		try (BufferedWriter writer = new BufferedWriter(
				new FileWriter(file, StandardCharsets.UTF_8))) {    // Java 11+
			writer.write("Işık, şimşek, çiğ, öğrenci, Ünye");
		}
		try (BufferedReader right = new BufferedReader(
				new FileReader(file, StandardCharsets.UTF_8))) {
			System.out.println(right.readLine());    // the correct text with its Turkish letters: Isik, simsek, cig, ogrenci, Unye
		}
		try (BufferedReader wrong = new BufferedReader(
				new FileReader(file, StandardCharsets.ISO_8859_1))) {
			System.out.println(wrong.readLine());   // garbled text: each Turkish letter becomes two Latin-1 characters
		}
		file.delete();
	}
}

/* Expected output:
Işık, şimşek, çiğ, öğrenci, Ünye
IÅÄ±k, ÅimÅek, Ã§iÄ, Ã¶Ärenci, Ãnye
*/
