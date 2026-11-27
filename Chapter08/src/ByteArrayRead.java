import java.io.*;

// ByteArrayInputStream reads from a byte array in memory, ByteArrayOutputStream writes to memory.
public class ByteArrayRead {
	public static void main(String[] args) throws IOException {
		byte[] arr = {74, 97, 118, 97};            // "Java"
		ByteArrayInputStream bais = new ByteArrayInputStream(arr);
		int b;
		while ((b = bais.read()) != -1) {
			System.out.print(b + "=" + (char) b + " ");
		}
		System.out.println();                      // 74=J 97=a 118=v 97=a
		// Writing to memory: ByteArrayOutputStream
		ByteArrayOutputStream baos = new ByteArrayOutputStream();
		baos.write(arr);
		baos.write('!');
		byte[] result = baos.toByteArray();
		System.out.println(result.length + " bytes: " + baos);   // 5 bytes: Java!
	}
}

/* Expected output:
74=J 97=a 118=v 97=a 
5 bytes: Java!
*/
