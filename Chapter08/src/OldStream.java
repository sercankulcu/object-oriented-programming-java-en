import java.io.*;

// Do not use StringBufferInputStream: it returns only the low byte of each character.
// The right way: convert the text to bytes with an encoding and read it with ByteArrayInputStream.
// Text: s-cedilla and the euro sign (written as unicode escapes).
public class OldStream {
	@SuppressWarnings("deprecation")
	public static void main(String[] args) throws IOException {
		InputStream old = new StringBufferInputStream("ş€");
		int b;
		while ((b = old.read()) != -1) {
			System.out.print(b + " ");
		}
		System.out.println();                      // 95 172
		byte[] right = "ş€".getBytes("UTF-8");
		InputStream fresh = new ByteArrayInputStream(right);
		while ((b = fresh.read()) != -1) {
			System.out.print(b + " ");
		}
		System.out.println();                      // 197 159 226 130 172
	}
}

/* Expected output:
95 172 
197 159 226 130 172 
*/
