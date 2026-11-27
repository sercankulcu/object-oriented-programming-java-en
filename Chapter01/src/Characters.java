import java.nio.charset.StandardCharsets;

// Encoding of text: UTF-8 byte count, emoji and char codes.
// Turkish letters and emoji are written with Unicode escapes in the source (the source is ASCII).
public class Characters {

	// UTF-8: "cikolata" (with c-cedilla) has 8 characters, 9 bytes
	static void utf8() {
		String word = "çikolata";  // "cikolata" with c-cedilla
		System.out.println(word.length());  // 8
		System.out.println(word.getBytes(
				StandardCharsets.UTF_8).length);  // 9
	}

	// Emoji: one face is two chars, one code point; the family emoji is 8 chars
	static void emoji() {
		String face = "😀";  // grinning face emoji
		System.out.println(face.length());  // 2
		System.out.println(
				face.codePointCount(0, face.length()));  // 1
		String family = "👨‍👩‍👧";  // family emoji (ZWJ sequence)
		System.out.println(family.length());  // 8
	}

	// String codes: trace
	static void stringCodes() {
		String word = "çikolata";
		for (int i = 0; i < word.length(); i++) {
			char ch = word.charAt(i);
			System.out.print((int) ch + " ");
		}
		System.out.println();  // 231 105 107 111 108 97 116 97
		System.out.println("Length: " + word.length());  // Length: 8
	}

	public static void main(String[] args) {
		utf8();
		emoji();
		stringCodes();
	}
}

/* Expected output:
8
9
2
1
8
231 105 107 111 108 97 116 97
Length: 8
*/
