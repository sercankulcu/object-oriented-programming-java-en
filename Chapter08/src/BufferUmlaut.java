import java.nio.ByteBuffer;
import java.nio.charset.StandardCharsets;

// Buffers and Turkish characters: turning bytes into chars one by one garbles multi-byte letters,
// the right way is Charset.decode. The text is "Dunya" (with a u-umlaut, as a unicode escape).
public class BufferUmlaut {
	public static void main(String[] args) {
		ByteBuffer b = ByteBuffer.allocate(64);
		b.put("Dünya".getBytes(StandardCharsets.UTF_8));
		b.flip();
		while (b.hasRemaining())
			System.out.print((char) b.get());      // wrong
		System.out.println();                    // garbled: two odd characters instead of the u-umlaut
		b.rewind();
		System.out.println(StandardCharsets.UTF_8.decode(b));  // right: Dunya (with the u-umlaut)
	}
}

/* Expected output:
Dￃﾼnya
Dünya
*/
