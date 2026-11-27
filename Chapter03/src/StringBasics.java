import java.util.Locale;
import java.util.Scanner;

// String basics: creation, order of concatenation, indexing, useful methods,
// immutability, Turkish letters and locale, StringBuilder.
// The two demos that show the Turkish locale (dotted İ, dotless ı) use Locale tr-TR explicitly.
public class StringBasics {

	static final Locale TR = Locale.forLanguageTag("tr-TR");

	// What Is a String?
	static void whatIsString() {
		String name = "Tarkan";
		String fullName = "Mustafa Sandal";
		String point = "(" + 3 + ", " + 5 + ")";
		System.out.println(name);                              // Tarkan
		System.out.println(fullName);                          // Mustafa Sandal
		System.out.println(point);                             // (3, 5)
	}

	// Creation and Concatenation
	static void creationAndConcatenation() {
		String s0 = "Giresun";            // string literal
		char[] letters = {'J', 'a', 'v', 'a'};
		String s1 = new String(letters);  // char[]
		String s2 = String.valueOf(42);   // from a number
		String s3 = "Giresun".concat(" Üni.");
		System.out.println(s0);                                // Giresun
		System.out.println(s1 + " " + s2 + " " + s3);          // Java 42 Giresun Üni.

		System.out.println("Total: " + 3 + 5);                 // Total: 35
		System.out.println("Total: " + (3 + 5));               // Total: 8
		System.out.println(3 + 5 + " apples");                 // 8 apples
		System.out.println('a' + 'b' + "c");                   // 195c
		System.out.println("" + 'a' + 'b');                    // ab
	}

	// Order of Concatenation: Code Tracing
	static void concatenationOrder() {
		int a = 4, b = 2;
		String s1 = "Result: " + a + b;
		String s2 = "Result: " + (a + b);
		String s3 = a + b + " pens";
		String s4 = 'x' + 'y' + "z";
		String s5 = "" + 'x' + 'y';
		System.out.println(s1 + " | " + s2);                   // Result: 42 | Result: 6
		System.out.println(s3 + " | " + s4 + " | " + s5);      // 6 pens | 241z | xy
	}

	// Indexing
	static void indexing() {
		String name = "Tarkan";
		System.out.println(name.length());                     // 6
		System.out.println(name.charAt(0));                    // T
		System.out.println(name.charAt(name.length() - 1));    // n
		char c = name.charAt(2);
		System.out.println(c + 1);                             // 115
		System.out.println((char) (c + 1));                    // s

		String s = "Java";
		try {
			System.out.println(s.charAt(4));
		} catch (StringIndexOutOfBoundsException e) {
			System.out.println(e);
			// java.lang.StringIndexOutOfBoundsException: Index 4 out of bounds for length 4
		}
	}

	// Walking Through the Characters: Step by Step (input: Giresun)
	static void walkingThroughCharacters(String input) {
		Scanner scanner = new Scanner(input);
		System.out.print("Enter a word: ");
		String word = scanner.nextLine();
		for (int i = 0; i < word.length(); i += 2) {
			char letter = word.charAt(i);
			System.out.println((i + 1) + ". letter: " + letter);
		}
		// Enter a word: 1. letter: G / 3. letter: r / 5. letter: s / 7. letter: n
		scanner.close();
	}

	// Methods: Step by Step
	static void methods() {
		String str = "Java Programming";
		int index = str.indexOf("Programming");
		int length = str.length();
		String lo = str.substring(5, 12);
		String last = str.substring(5);
		String lower = str.toLowerCase();
		String upper = str.toUpperCase();
		System.out.println(index + " " + length);              // 5 16
		System.out.println(lo + " | " + last);                 // Program | Programming
		System.out.println(lower + " | " + upper);             // java programming | JAVA PROGRAMMING
	}

	// Other Useful Methods
	static void otherMethods() {
		String s = "  Hello World  ";
		System.out.println("[" + s.trim() + "]");              // [Hello World]
		System.out.println("[" + s.replace('o', '0') + "]");   // [  Hell0 W0rld  ]
		String[] fruits = "apple,pear,plum".split(",");
		System.out.println(fruits.length);                     // 3
		System.out.println(fruits[1]);                         // pear
		System.out.println(String.join(" - ", fruits));        // apple - pear - plum
		System.out.println("ab".repeat(3));       // Java 11+     ababab
		System.out.println("".isEmpty());                      // true
		System.out.println("   ".isBlank());      // Java 11+     true
		char[] arr = "Java".toCharArray();
		System.out.println(arr.length + " " + arr[0]);         // 4 J
		System.out.println("Giresun".replace("sun", "SUN"));   // GireSUN
		System.out.println(String.valueOf(3.5) + 1);           // 3.51
		System.out.println(Integer.parseInt("42") + 1);        // 43
	}

	// Immutable: toUpperCase returns a new string
	static void immutable() {
		String s = "Giresun Üniversitesi";
		s.toUpperCase();      // the result is lost
		System.out.println(s);                                 // Giresun Üniversitesi
		s = s.toUpperCase(TR);  // the result is assigned to s
		System.out.println(s);                                 // GİRESUN ÜNİVERSİTESİ (with the Turkish dotted İ)
	}

	// Turkish Letters and Locale: the default locale is assumed to be tr-TR (here passed explicitly)
	static void turkishLetters() {
		String s = "Giresun Üniversitesi";
		System.out.println(s.toUpperCase(TR));                 // GİRESUN ÜNİVERSİTESİ (dotted İ)
		System.out.println(s.toUpperCase(Locale.ROOT));        // GIRESUN ÜNIVERSITESI (dotless I)
		System.out.println("TITLE".toLowerCase(TR));           // tıtle (with the dotless ı)
		System.out.println("TITLE".toLowerCase(TR).equals("title"));   // false
		System.out.println("TITLE".toLowerCase(Locale.ROOT));  // title
	}

	// StringBuilder
	static void stringBuilder() {
		String result = "";
		for (int i = 1; i <= 5; i++) {
			result += i + " ";   // a new String on every pass
		}
		System.out.println(result);                            // 1 2 3 4 5

		StringBuilder sb = new StringBuilder();
		for (int i = 1; i <= 5; i++) {
			sb.append(i).append(' ');   // the same object grows
		}
		String text = sb.toString();
		System.out.println(text);                              // 1 2 3 4 5

		StringBuilder rev = new StringBuilder("Giresun");
		rev.reverse();
		System.out.println(rev);                               // nuseriG
		StringBuilder k = new StringBuilder("Java");
		k.insert(0, ">> ").append('!');
		k.setCharAt(3, 'j');
		System.out.println(k + " " + k.length());              // >> java! 8
	}

	// StringBuilder: Code Tracing
	static void stringBuilderTrace() {
		StringBuilder sb = new StringBuilder("Java");
		sb.append(' ').append(8);
		sb.insert(0, ">> ");
		sb.setCharAt(3, 'j');
		sb.deleteCharAt(sb.length() - 1);
		sb.append("programming book");
		String s = sb.toString();
		System.out.println(s + " " + sb.length() + " " + sb.capacity());   // >> java programming book 24 42
	}

	public static void main(String[] args) {
		whatIsString();
		creationAndConcatenation();
		concatenationOrder();
		indexing();
		walkingThroughCharacters("Giresun");
		methods();
		otherMethods();
		immutable();
		turkishLetters();
		stringBuilder();
		stringBuilderTrace();
	}
}

/* Expected output:
Tarkan
Mustafa Sandal
(3, 5)
Giresun
Java 42 Giresun Üni.
Total: 35
Total: 8
8 apples
195c
ab
Result: 42 | Result: 6
6 pens | 241z | xy
6
T
n
115
s
java.lang.StringIndexOutOfBoundsException: Index 4 out of bounds for length 4
Enter a word: 1. letter: G
3. letter: r
5. letter: s
7. letter: n
5 16
Program | Programming
java programming | JAVA PROGRAMMING
[Hello World]
[  Hell0 W0rld  ]
3
pear
apple - pear - plum
ababab
true
true
4 J
GireSUN
3.51
43
Giresun Üniversitesi
GİRESUN ÜNİVERSİTESİ
GİRESUN ÜNİVERSİTESİ
GIRESUN ÜNIVERSITESI
tıtle
false
title
1 2 3 4 5 
1 2 3 4 5 
nuseriG
>> java! 8
>> java programming book 24 42
*/
