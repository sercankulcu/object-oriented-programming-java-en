// char and int: characters are numeric codes; they widen to int in arithmetic.
public class CharAndInt {

	// char and int
	static void charAndInt() {
		char character = 'A';
		int code = character;             // 65
		System.out.println(code);                         // 65
		char next = (char) (code + 1);
		System.out.println(next);                         // B
		System.out.println('B' + 'C');                    // 133
		System.out.println("" + 'B' + 'C');               // BC
		System.out.println((char) (character + 32));      // a
		System.out.println((int) '\u015F');               // code of s-cedilla -> 351
	}

	// char and int: Code Tracing
	static void charAndIntTrace() {
		char c = 'd';
		int code = c;
		char upper = (char) (c - 32);
		int diff = 'z' - c;
		char next = c;
		next++;
		System.out.println(code + " " + upper + " " + diff + " " + next);  // 100 D 22 e
		System.out.println(c + 1);       // 101
		System.out.println("" + c + 1);  // d1
	}

	public static void main(String[] args) {
		charAndInt();
		charAndIntTrace();
	}
}

/* Expected output:
65
B
133
BC
a
351
100 D 22 e
101
d1
*/
